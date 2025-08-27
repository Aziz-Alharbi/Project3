package com.example.project3.Service;

import com.example.project3.Model.User;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public void register(User user){
        // default role CUSTOMER if none provided
        if (user.getRole() == null) {
            user.setRole("CUSTOMER");
        }

        String hash = new BCryptPasswordEncoder().encode(user.getPassword());
        user.setPassword(hash);

        userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public void update(Integer id, User user){
        User user1 = userRepository.getById(id);

        if (user.getRole() != null) {
            user1.setRole(user.getRole());
        }

        if (user.getPassword() != null) {
            String hash = new BCryptPasswordEncoder().encode(user.getPassword());
            user1.setPassword(hash);
        }

        userRepository.save(user1);
    }

    public void delete(Integer id){
        User user1 = userRepository.getById(id);
        userRepository.delete(user1);
    }
}
