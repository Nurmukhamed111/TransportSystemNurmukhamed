package com.example.TransportManagementSystemNurmukhamed.service;

import com.example.TransportManagementSystemNurmukhamed.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class UserService {

    @Autowired
    private EmailService emailService;

    private final List<User> userList = new ArrayList<>();
    private long idCounter = 1;

    public User registerUser(User user) {
        // Проверка, не существует ли уже такого пользователя
        Optional<User> existingUser = userList.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(user.getEmail()))
                .findFirst();

        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }

        user.setId(idCounter++);
        user.setRole("USER");
        user.setIsVerified(false);
        user.setCreatedAt(LocalDateTime.now());

        // Генерируем код верификации
        String verificationCode = generateVerificationCode();
        user.setVerificationCode(verificationCode);
        user.setVerificationCodeExpiry(LocalDateTime.now().plusMinutes(15));

        userList.add(user);

        // Отправляем письмо с кодом
        emailService.sendVerificationCode(user.getEmail(), verificationCode, user.getFirstName());

        return user;
    }

    public boolean verifyUserEmail(Long userId, String verificationCode) {
        Optional<User> userOpt = userList.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();

        if (userOpt.isEmpty()) {
            return false;
        }

        User user = userOpt.get();

        // Проверяем код и время его действия
        if (!user.getVerificationCode().equals(verificationCode)) {
            return false;
        }

        if (LocalDateTime.now().isAfter(user.getVerificationCodeExpiry())) {
            return false;
        }

        user.setIsVerified(true);
        user.setVerificationCode(null);
        user.setVerificationCodeExpiry(null);

        // Отправляем приветственное письмо
        emailService.sendWelcomeEmail(user.getEmail(), user.getFirstName(), user.getLastName());

        return true;
    }

    public Optional<User> getUserById(Long id) {
        return userList.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public Optional<User> getUserByEmail(String email) {
        return userList.stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst();
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userList);
    }

    public List<User> getAllVerifiedUsers() {
        return userList.stream().filter(User::getIsVerified).toList();
    }

    public List<User> getAllUnverifiedUsers() {
        return userList.stream().filter(u -> !u.getIsVerified()).toList();
    }

    public boolean makeUserAdmin(Long userId) {
        Optional<User> userOpt = userList.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();

        if (userOpt.isEmpty()) {
            return false;
        }

        userOpt.get().setRole("ADMIN");
        return true;
    }

    public boolean removeUserAdmin(Long userId) {
        Optional<User> userOpt = userList.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();

        if (userOpt.isEmpty()) {
            return false;
        }

        userOpt.get().setRole("USER");
        return true;
    }

    public boolean deleteUser(Long userId) {
        return userList.removeIf(u -> u.getId().equals(userId));
    }

    public boolean updateUser(Long userId, User updatedUser) {
        Optional<User> userOpt = userList.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();

        if (userOpt.isEmpty()) {
            return false;
        }

        User user = userOpt.get();
        if (updatedUser.getFirstName() != null) user.setFirstName(updatedUser.getFirstName());
        if (updatedUser.getLastName() != null) user.setLastName(updatedUser.getLastName());
        if (updatedUser.getPhoneNumber() != null) user.setPhoneNumber(updatedUser.getPhoneNumber());

        return true;
    }

    public void resendVerificationCode(Long userId) {
        Optional<User> userOpt = userList.stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst();

        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("Пользователь не найден");
        }

        User user = userOpt.get();

        if (user.getIsVerified()) {
            throw new IllegalArgumentException("Пользователь уже верифицирован");
        }

        String newVerificationCode = generateVerificationCode();
        user.setVerificationCode(newVerificationCode);
        user.setVerificationCodeExpiry(LocalDateTime.now().plusMinutes(15));

        emailService.sendVerificationCode(user.getEmail(), newVerificationCode, user.getFirstName());
    }

    private String generateVerificationCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}

