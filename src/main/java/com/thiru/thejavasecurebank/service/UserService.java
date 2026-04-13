package com.thiru.thejavasecurebank.service;

import com.thiru.thejavasecurebank.dto.BankResponse;
import com.thiru.thejavasecurebank.dto.UserRequest;
import org.springframework.stereotype.Service;


public interface UserService {
    BankResponse createAccount (UserRequest userRequest);
}
