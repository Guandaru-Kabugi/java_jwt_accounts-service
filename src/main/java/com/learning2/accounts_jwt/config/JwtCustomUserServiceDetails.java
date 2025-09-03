package com.learning2.accounts_jwt.config;

import com.learning2.accounts_jwt.repository.JwtUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JwtCustomUserServiceDetails implements UserDetailsService {
    private  JwtUserRepository jwtUserRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return jwtUserRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User with the username given not found: " + username));
    }
}
