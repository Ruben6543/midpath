package com.management.notes.presentation.controller;


import com.management.notes.domain.entity.User;
import com.management.notes.domain.service.interfaces.UserService;
import com.management.notes.presentation.request.UserDto;
import com.management.notes.presentation.request.UserMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> create(@RequestBody UserDto dto) {
        User entity = UserMapper.toEntity(dto);
        User user = userService.create(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
