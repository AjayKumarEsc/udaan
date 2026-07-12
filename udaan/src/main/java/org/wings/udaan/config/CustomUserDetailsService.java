package org.wings.udaan.config;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.wings.udaan.entity.Role;
import org.wings.udaan.entity.Users;
import org.wings.udaan.repository.UserRepo;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService  implements UserDetailsService {

    private final UserRepo userrepo;

    public CustomUserDetailsService(UserRepo userrepo) {
        this.userrepo = userrepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Users user = userrepo.findByEmail(username).get(0);

       List<SimpleGrantedAuthority>  authorities = new ArrayList<>();

       System.out.println("Role configuration started----------------"+user.getRoles());
       for(Role role: user.getRoles()){
            System.out.println("Incoming :"+role.name());
           SimpleGrantedAuthority authority = new SimpleGrantedAuthority(role.name());
           System.out.println("authority"+authority.toString());
           authorities.add(authority);
       }
        System.out.println("authorities:"+authorities.toString());

        User userdetails = new User(user.getEmail(),
                user.getPassword(),authorities);
        System.out.println("userdetails:"+userdetails);
        return userdetails;
    }
}
