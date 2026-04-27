package com.thiru.thejavasecurebank.controller;

import com.thiru.thejavasecurebank.dto.*;
import com.thiru.thejavasecurebank.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public BankResponse createAccount(@RequestBody UserRequest userRequest)
    {
        return userService.createAccount(userRequest);
    }

    @GetMapping("/balance")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest request)
    {
        return userService.balanceEnquiry(request);
    }

    @GetMapping("/name")
    public String findByName(@RequestBody EnquiryRequest request)
    {
        return userService.findByName(request);
    }

    @PostMapping("/credit")
    public BankResponse creditToDebit(@RequestBody CreditToDebit credit)
    {
        return userService.creditAccount(credit);
    }

    @PostMapping("/debit")
    public BankResponse DebitAccount(@RequestBody CreditToDebit debit)
    {
        return userService.debitAccount(debit);
    }

    @PostMapping("/transfer")
    public BankResponse DebitAccount(@RequestBody TransferAccount transfer)
    {
        return userService.TransferDetails(transfer);
    }
}
