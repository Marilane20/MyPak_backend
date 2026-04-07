package com.example.myPak.service;

import com.example.myPak.entities.Status;
import com.example.myPak.entities.User;
import com.example.myPak.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

     private final UserRepository userRepository;
     private final BCryptPasswordEncoder passwordEncoder;

     public UserService(UserRepository userRepository , BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
     }

     public User saveUser(User user) {

         if(userRepository.findByEmail(user.getEmail()).isPresent()){
             throw new RuntimeException("cet Email existe deja !!!");
         }
         user.setPassword(passwordEncoder.encode(user.getPassword()));
         user.setStatus(Status.PENDING);
         return userRepository.save(user);

     }

     public User findById(long id) {
         return userRepository.findById(id).orElseThrow(() -> new RuntimeException("utilisateur non trouve"));
     }

     public User activateUser(Long id) {
         User user = findById(id);
         user.setStatus(Status.APPROVED);
         return userRepository.save(user);
     }

     public List<User> getAllUsers() {
        return userRepository.findAll();
     }
}
