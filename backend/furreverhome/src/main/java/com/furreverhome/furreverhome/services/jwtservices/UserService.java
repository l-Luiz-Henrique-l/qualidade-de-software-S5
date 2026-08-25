package com.furreverhome.furreverhome.services.jwtservices;

import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService {
    UserDetailsService userDetailsService();
}
