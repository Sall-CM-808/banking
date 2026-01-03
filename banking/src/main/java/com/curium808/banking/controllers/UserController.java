package com.curium808.banking.controllers;

import com.curium808.banking.dto.UserDto;
import com.curium808.banking.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/")
    public ResponseEntity<Integer> save(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(service.save(userDto));
    }

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{user-id}")
    public ResponseEntity<UserDto> findById(@PathVariable("user-id") Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }


    @PatchMapping("/validate/{user-id}")
    public ResponseEntity<Integer> validateAccount(@PathVariable("user-id") Integer id) {
        return ResponseEntity.ok(service.validateAccount(id));
    }

    @PatchMapping("/invalidate/{user-id}")
    public ResponseEntity<Integer> invalidateAccount(@PathVariable("user-id") Integer id) {
        return ResponseEntity.ok(service.invalidateAccount(id));
    }

    @DeleteMapping("/{user-id}")
    public ResponseEntity<Integer> deleteById(@PathVariable("user-id") Integer id) {
        service.delete(id);
        return ResponseEntity.accepted().build();
    }


}
