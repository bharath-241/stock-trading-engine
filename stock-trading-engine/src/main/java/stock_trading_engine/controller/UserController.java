package stock_trading_engine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import stock_trading_engine.dto.UserRequestDTO;
import stock_trading_engine.entity.User;
import stock_trading_engine.service.UserService;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE USER API
    @PostMapping
    public User createUser(@Valid @RequestBody UserRequestDTO dto) {
        return userService.createUser(dto);
    }

    // GET ALL USERS API
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}