package stock_trading_engine.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import stock_trading_engine.dto.UserRequestDTO;
import stock_trading_engine.entity.User;
import stock_trading_engine.repository.UserRepository;

@Service
public class UserService {

    private static final Logger logger =
            LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    // CREATE USER
    public User createUser(UserRequestDTO dto) {

        logger.info("Creating user with email: {}", dto.getEmail());

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setBalance(dto.getBalance());
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    // GET ALL USERS
    public List<User> getAllUsers() {

        logger.info("Fetching all users");

        return userRepository.findAll();
    }
}