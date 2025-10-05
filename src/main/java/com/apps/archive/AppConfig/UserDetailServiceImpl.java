package com.apps.archive.AppConfig;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.apps.archive.model.Userapp;
import com.apps.archive.repository.UserRepository;
@Service
public class UserDetailServiceImpl implements UserDetailsService {
    @Autowired
    UserRepository userrepo;
@Autowired
HttpSession session ;
    

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Userapp user = userrepo.findByEmail(email);
        if(user!=null){
           
           session.setAttribute("usern", user.getNom());
            return new CustomUserDetails(user);
        }
        throw new UsernameNotFoundException("User not found ");
    }
    
}
