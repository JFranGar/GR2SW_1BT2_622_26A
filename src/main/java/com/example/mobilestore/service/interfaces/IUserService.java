package com.example.mobilestore.service.interfaces;

import com.example.mobilestore.model.User;

public interface IUserService {
    boolean register(String username, String email, String password, String fullName, String address, String city);
    User login(String username, String password);
}