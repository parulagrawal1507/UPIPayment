package org.example.service;

import org.example.repository.UserRepository;
import org.example.model.User;
import org.example.enums.UserStatus;
import org.example.exception.UPIException;

public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User onboardUser(String name, String phoneNumber) {
        User existingUser = userRepository.findByPhone(phoneNumber);
        if (existingUser != null) {
            throw new UPIException("Phone number " + phoneNumber + " is already linked to another user account");
        }
        
        User user = new User(name, phoneNumber);
        userRepository.save(user);
        return user;
    }

    public User findByPhone(String phone) {
        return userRepository.findByPhone(phone);
    }
    
    public void activateUser(String phoneNumber) {
        User user = userRepository.findByPhone(phoneNumber);
        if (user == null) {
            throw new UPIException("User not found with phone number: " + phoneNumber);
        }
        user.setStatus(UserStatus.ACTIVATED);
    }
    
    public void deactivateUser(String phoneNumber) {
        User user = userRepository.findByPhone(phoneNumber);
        if (user == null) {
            throw new UPIException("User not found with phone number: " + phoneNumber);
        }
        user.setStatus(UserStatus.DEACTIVATED);
    }
} 