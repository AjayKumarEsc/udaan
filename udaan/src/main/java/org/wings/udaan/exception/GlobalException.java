package org.wings.udaan.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.wings.udaan.dto.UdaanResponse;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalException {

    @Autowired
    private HttpServletRequest request;

    // Spring ke saare URL mappings ko load karne ke liye inject kiya
    @Autowired
    private RequestMappingHandlerMapping requestMappingHandlerMapping;

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<UdaanResponse> handleAccessDenied(AccessDeniedException ex) {

        // 1. Request karne wale user ka current role nikalo
        String currentUserRoles = "ANONYMOUS";
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            currentUserRoles = SecurityContextHolder.getContext().getAuthentication()
                    .getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(", "));`
        }
        String method = request.getMethod();
        System.out.println("http request mapping type  ----------" +method);
        // 2. DYNAMICALLY url aur method ke hisab se method dhoondo aur annotation uthao
        String requiredRole = "UNKNOWN_ROLE";
        try {
            // Saari URL mappings ki list uthao
            Map<RequestMappingInfo, HandlerMethod> handlerMethods = requestMappingHandlerMapping.getHandlerMethods();

            for (Map.Entry<RequestMappingInfo, HandlerMethod> entry : handlerMethods.entrySet()) {
                RequestMappingInfo mappingInfo = entry.getKey();
                HandlerMethod handlerMethod = entry.getValue();

                // Check karo ki kya current request ka URL aur HTTP Method is mapping se match karta hai
                if (mappingInfo.getMatchingCondition(request) != null) {
                    PreAuthorize preAuthorize = handlerMethod.getMethodAnnotation(PreAuthorize.class);
                    if (preAuthorize != null) {
                        requiredRole = preAuthorize.value()
                                .replace("hasRole(", "")
                                .replace("hasAnyRole(", "")
                                .replace(")", "")
                                .replace("'", "");
                        break; // Mil gaya required role, ab loop tod do
                    }
                }
            }
        } catch (Exception e) {
            requiredRole = "ERROR_FETCHING_ROLE";
        }

        UdaanResponse udaanResponse = new UdaanResponse();

        // 100% dynamic aur safe message
        String fullMessage = String.format(
                "Kya be bhadwe!!! Tera role [%s] hai, aur tu [%s] waali API access karne ki koshish kar raha hai???? Baap ko access karega??\n http mapping type [%s]",
                currentUserRoles,
                requiredRole,method
        );

        udaanResponse.setMessage(fullMessage);
        return new ResponseEntity<>(udaanResponse, HttpStatus.valueOf(403));
    }
}