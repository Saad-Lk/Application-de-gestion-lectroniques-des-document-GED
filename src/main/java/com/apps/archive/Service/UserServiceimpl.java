package com.apps.archive.Service;

import com.apps.archive.model.Userapp;
import com.apps.archive.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceimpl  implements UserService  /*UserDetailsService*/{
    @Autowired
    UserRepository userRepo;
    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;
    @Override
    public Userapp createUser(Userapp user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        return userRepo.save(user);
    }

    @Override
    public boolean checkemail(String email) {
        return userRepo.existsByEmail(email);
    }

   /*  @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
      
        return (UserDetails) userRepo.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User Not found"));
    }*/

}
