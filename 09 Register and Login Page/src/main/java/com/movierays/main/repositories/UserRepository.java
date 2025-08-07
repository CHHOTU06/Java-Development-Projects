package com.movierays.main.repositories;

import com.movierays.main.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**********************************************************************************************
 Developer Name:-CHHOTU KUMAR
 Developer contact:-chhotu36118@gmail.com
 Created on:-15-07-2025 at 12:00 Tuesday
 Project Name:-09 Register and Login Page
 **********************************************************************************************/

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByEmail(String email);

}
