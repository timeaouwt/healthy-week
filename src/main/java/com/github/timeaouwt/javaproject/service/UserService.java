//package com.github.timeaouwt.javaproject.service;
//
//import com.github.timeaouwt.javaproject.domain.User;
//import com.github.timeaouwt.javaproject.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class UserService {
//
//    private final UserRepository userRepository;
//
//    @Autowired
//    public UserService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    public Optional<User> getUserById(Long id) {
//        return userRepository.findById(id);
//    }
//
//    public User createUser(User user) {
//        return userRepository.save(user);
//    }
//
//    public Optional<User> updateUser(Long id, User userDetails) {
//        return userRepository.findById(id).map(user -> {
//            user.setUserName(userDetails.getUserName());
//            user.setEmail(userDetails.getEmail());
//            user.setPassword(userDetails.getPassword());
//            user.setRoles(userDetails.getRoles());
//            return userRepository.save(user);
//        });
//    }
//
//    public void deleteUser(Long id) {
//        userRepository.deleteById(id);
//    }
//
//    public User authenticate(String username, String password) {
//        Optional<User> user = userRepository.findByUserName(username);
//        if (user.isPresent() && user.get().getPassword().equals(password)) {  // In a real application, encrypt passwords!
//            return user.get();
//        }
//        return null;
//    }
//}
