package com.service;

import com.model.MyUserDetails;
import com.model.Users;
import com.repository.MyUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService{
    @Autowired
    private MyUserRepository myUserRepository;
    @Override
    public UserDetails loadUserByUsername(String username)throws UsernameNotFoundException{
        Users user=myUserRepository.findByUsername(username);
        if(user==null){
            throw new UsernameNotFoundException("user not found");
        }
        return new MyUserDetails(user);
    }
    
}
