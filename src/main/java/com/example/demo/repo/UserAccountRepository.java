package com.example.demo.repo;

import java.util.Optional;

import com.example.demo.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepository extends JpaRepository<UserAccount,Long>{
	Optional<UserAccount> findByUserName(String userName);
}
