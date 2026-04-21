package com.example.TransportManagementSystemNurmukhamed.controller;

import com.example.TransportManagementSystemNurmukhamed.model.User;
import com.example.TransportManagementSystemNurmukhamed.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private UserService userService;

    private static final String ADMIN_PASSWORD = "admin123"; // В реальном приложении использовать более сложную аутентификацию

    @PostMapping("/login")
    public ResponseEntity<?> adminLogin(@RequestParam String password) {
        if (ADMIN_PASSWORD.equals(password)) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Вход в админ-панель успешен");
            response.put("token", "admin_" + System.currentTimeMillis());
            return ResponseEntity.ok(response);
        }

        Map<String, Object> error = new HashMap<>();
        error.put("error", "Неверный пароль");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @GetMapping("/users/all")
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userService.getAllUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("totalUsers", users.size());
        response.put("users", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/verified")
    public ResponseEntity<?> getVerifiedUsers() {
        List<User> users = userService.getAllVerifiedUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("verifiedUsers", users.size());
        response.put("users", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/unverified")
    public ResponseEntity<?> getUnverifiedUsers() {
        List<User> users = userService.getAllUnverifiedUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("unverifiedUsers", users.size());
        response.put("users", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/count")
    public ResponseEntity<?> getUsersCount() {
        List<User> allUsers = userService.getAllUsers();
        List<User> verifiedUsers = userService.getAllVerifiedUsers();
        List<User> unverifiedUsers = userService.getAllUnverifiedUsers();

        Map<String, Object> response = new HashMap<>();
        response.put("totalUsers", allUsers.size());
        response.put("verifiedUsers", verifiedUsers.size());
        response.put("unverifiedUsers", unverifiedUsers.size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getUserDetails(@PathVariable Long userId) {
        return userService.getUserById(userId)
                .map(user -> ResponseEntity.ok((Object) user))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Пользователь не найден")));
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody User updatedUser) {
        boolean updated = userService.updateUser(userId, updatedUser);
        if (updated) {
            return userService.getUserById(userId)
                    .map(user -> ResponseEntity.ok(Map.of("message", "Пользователь обновлен", "user", user)))
                    .orElse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body(Map.of("error", "Ошибка обновления")));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Пользователь не найден"));
    }

    @PostMapping("/users/{userId}/make-admin")
    public ResponseEntity<?> makeUserAdmin(@PathVariable Long userId) {
        boolean success = userService.makeUserAdmin(userId);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "Пользователь получил права администратора"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Пользователь не найден"));
    }

    @PostMapping("/users/{userId}/remove-admin")
    public ResponseEntity<?> removeUserAdmin(@PathVariable Long userId) {
        boolean success = userService.removeUserAdmin(userId);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "Права администратора отозваны"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Пользователь не найден"));
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        boolean deleted = userService.deleteUser(userId);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Пользователь удален"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Пользователь не найден"));
    }

    @GetMapping("/dashboard-stats")
    public ResponseEntity<?> getDashboardStats() {
        List<User> allUsers = userService.getAllUsers();
        List<User> admins = allUsers.stream().filter(u -> "ADMIN".equals(u.getRole())).toList();
        List<User> verifiedUsers = userService.getAllVerifiedUsers();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", allUsers.size());
        stats.put("totalAdmins", admins.size());
        stats.put("verifiedUsers", verifiedUsers.size());
        stats.put("unverifiedUsers", allUsers.size() - verifiedUsers.size());

        return ResponseEntity.ok(stats);
    }
}

