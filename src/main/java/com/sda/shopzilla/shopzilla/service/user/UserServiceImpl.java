package com.sda.shopzilla.shopzilla.service.user;

import com.sda.shopzilla.shopzilla.entities.User;
import com.sda.shopzilla.shopzilla.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl( final UserRepository clientRepository){
        this.userRepository = clientRepository;
    }

    @Override
    public List<User> getFeaturedUsers(){
        return userRepository.findAll();
    }
}
