//package com.github.timeaouwt.javaproject.controller;
//
//import com.github.timeaouwt.javaproject.domain.User;
//import com.github.timeaouwt.javaproject.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody User user) {
//        try {
//            User newUser = userService.createUser(user);
//            Map<String, Boolean> response = new HashMap<>();
//            response.put("success", newUser != null);
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Registration failed: " + e.getMessage());
//        }
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User user) {
//        User authenticatedUser = userService.authenticate(user.getUserName(), user.getPassword());
//        if (authenticatedUser != null) {
//            // In a real application, you should generate a JWT token here
//            String token = "generated-jwt-token";
//            return ResponseEntity.ok(new HashMap<String, String>() {{ put("token", token); }});
//        } else {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
//        }
//    }
//}
