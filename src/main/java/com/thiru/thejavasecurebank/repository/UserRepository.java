package com.thiru.thejavasecurebank.repository;

import com.thiru.thejavasecurebank.dto.BankResponse;
import com.thiru.thejavasecurebank.dto.UserRequest;
import com.thiru.thejavasecurebank.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Boolean existsByEmail(String email);
}
