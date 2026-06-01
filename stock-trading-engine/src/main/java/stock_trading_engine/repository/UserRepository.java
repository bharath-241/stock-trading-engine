package stock_trading_engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import stock_trading_engine.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}