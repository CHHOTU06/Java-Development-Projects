package com.movierays.main.services;

import com.movierays.main.entity.User;

/**********************************************************************************************
 Developer Name:-CHHOTU KUMAR
 Developer contact:-chhotu36118@gmail.com
 Created on:-15-07-2025 at 12:02 Tuesday
 Project Name:-09 Register and Login Page
 **********************************************************************************************/

public interface UserService {
    public boolean registerUser(User user);
    public User loginUser(String email,String password);
}
