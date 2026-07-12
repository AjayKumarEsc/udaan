package org.wings.udaan.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.wings.udaan.dto.ProductRequest;
import org.wings.udaan.dto.UdaanResponse;
import org.wings.udaan.services.FeatureService;


@RequestMapping("/api/feature")
@RestController
public class FeatureController {

    private final FeatureService featureService;

    public FeatureController(FeatureService featureService) {
        this.featureService = featureService;
    }

    @PreAuthorize("hasAnyRole('BHADWA','BAAP','MODERATOR','SABKABAAP')")
    @GetMapping("/products")
    public ResponseEntity<?> getProduct (@RequestBody ProductRequest req) {
        System.out.println("hit product     @PreAuthorize(\"hasAnyRole('BHADWA','BAAP','MODERATOR','SABKABAAP')\")\n");
        UdaanResponse udaanResponse = new UdaanResponse();
        udaanResponse = featureService.getProduct(req);

        return new ResponseEntity<String> ("hit ho gya", HttpStatus.OK);
    }

    @PreAuthorize("hasRole('BAAP')")
    @PostMapping("/products")
    public ResponseEntity<UdaanResponse>  createProduct (@RequestBody ProductRequest req) {
        UdaanResponse udaanResponse = new UdaanResponse();
        udaanResponse = featureService.createProduct(req);

        return new ResponseEntity<UdaanResponse> (udaanResponse, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('MODERATOR')")
    @PutMapping("/products")
    public ResponseEntity<UdaanResponse>  modifyProduct (@RequestBody ProductRequest req) {
        UdaanResponse udaanResponse = new UdaanResponse();
        udaanResponse = featureService.modifyProduct(req);

        return new ResponseEntity<UdaanResponse> (udaanResponse, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('SABKABAAP')")
    @DeleteMapping("/products")
    public ResponseEntity<UdaanResponse>  deleteProduct (@RequestBody ProductRequest req) {
        UdaanResponse udaanResponse = new UdaanResponse();
        udaanResponse = featureService.deleteProduct(req);

        return new ResponseEntity<UdaanResponse> (udaanResponse, HttpStatus.OK);
    }
}
