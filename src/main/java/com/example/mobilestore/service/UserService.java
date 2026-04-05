package com.example.mobilestore.service;

import com.example.mobilestore.model.User;
import com.example.mobilestore.repository.interfaces.IUserRepository;
import com.example.mobilestore.service.interfaces.IUserService;
import com.example.mobilestore.util.PasswordUtil;

public class UserService implements IUserService {

    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(String username, String email, String password,
                            String fullName, String address, String city) {
        if (userRepository.existsByUsername(username) || userRepository.existsByEmail(email)) {
            return false;
        }
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(PasswordUtil.hash(password));
        user.setFullName(fullName);
        user.setAddress(address);
        user.setCity(city);
        userRepository.save(user);
        return true;
    }

    @Override
    public User login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> PasswordUtil.verify(password, u.getPassword()))
                .orElse(null);
    }
}