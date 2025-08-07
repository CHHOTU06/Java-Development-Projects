package com.movierays.main.services;

import com.movierays.main.entity.User;
import com.movierays.main.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**********************************************************************************************
 Developer Name:-CHHOTU KUMAR
 Developer contact:-chhotu36118@gmail.com
 Created on:-15-07-2025 at 12:06 Tuesday
 Project Name:-09 Register and Login Page
 **********************************************************************************************/
@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    @Override
    public boolean registerUser(User user) {
        try {
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User loginUser(String email, String password) {
        User validUser=userRepository.findByEmail(email);
        if(validUser !=null && validUser.getPassword().equals(password)){
            return validUser;
        }
        return null;
    }
}
