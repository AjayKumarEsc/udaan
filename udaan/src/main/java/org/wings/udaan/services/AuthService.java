package org.wings.udaan.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.wings.udaan.dto.LoginReq;
import org.wings.udaan.dto.RegReq;
import org.wings.udaan.dto.UdaanResponse;
import org.wings.udaan.entity.Role;
import org.wings.udaan.entity.Users;
import org.wings.udaan.repository.UserRepo;
import org.wings.udaan.util.JWtUtil;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JWtUtil jWtUtil;

    public AuthService(UserRepo userRepo, PasswordEncoder passwordEncoder, JWtUtil jWtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jWtUtil = jWtUtil;
    }

    public UdaanResponse register(RegReq req, Role role) {

        if(null != req.getEmail() && null != req.getName() && null != req.getPassword()) {
            List<Users> user = userRepo.findByEmail(req.getEmail());
            System.out.println(user);
            if (null != user && user.size()!=0) {
                return new UdaanResponse("User Already Exists with this email!!",null, Instant.now());
            }
            Users newuser = new Users();
            newuser.setEmail(req.getEmail());
            newuser.setName(req.getName());
            Set<Role> roles = new HashSet<>();
            roles.add(role);
            newuser.setRoles(roles);

            newuser.setPassword(passwordEncoder.encode(req.getPassword()));

            Users saved = userRepo.save(newuser);
            return new UdaanResponse("Registration done",saved, Instant.now());

        }
        return new UdaanResponse("Please fill all the data!!",null, Instant.now());
    }

    public UdaanResponse login(LoginReq req) {

        if (null != req.getEmail() && null != req.getPassword()) {
            List<Users> user = userRepo.findByEmail(req.getEmail());
            if(null != user) {
                Users found = user.getFirst();
                if(passwordEncoder.matches(req.getPassword(),found.getPassword())) {
                    return new UdaanResponse("Login Successfully!!",jWtUtil.generateToken(found.getEmail()) , Instant.now());
                } else {
                    return new UdaanResponse("Password is wrong!!", null, Instant.now());

                }
            }
        }
        return new UdaanResponse("Please fill all the data!!",null, Instant.now());

    }
}
