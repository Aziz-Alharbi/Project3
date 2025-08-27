package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.Model.User;
import com.example.project3.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/auth")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid User user) {
        authService.register(user);
        return ResponseEntity.status(200).body(new ApiResponse("User registered successfully !"));
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(authService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid User user) {
        authService.update(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("User updated successfully !"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        authService.delete(id);
        return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully !"));
    }
}
