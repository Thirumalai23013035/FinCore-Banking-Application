package com.thiru.thejavasecurebank.service;

import com.thiru.thejavasecurebank.dto.*;
import org.springframework.stereotype.Service;


public interface UserService {
    BankResponse createAccount (UserRequest userRequest);
    BankResponse balanceEnquiry(EnquiryRequest request);

    String findByName(EnquiryRequest request);

    BankResponse creditAccount(CreditToDebit credit);

    BankResponse debitAccount(CreditToDebit debit);

    BankResponse TransferDetails(TransferAccount transfer);
}
