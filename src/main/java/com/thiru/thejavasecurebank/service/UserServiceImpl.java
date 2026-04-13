package com.thiru.thejavasecurebank.service;

import com.thiru.thejavasecurebank.dto.AccountInfo;
import com.thiru.thejavasecurebank.dto.BankResponse;
import com.thiru.thejavasecurebank.dto.EmailDetails;
import com.thiru.thejavasecurebank.dto.UserRequest;
import com.thiru.thejavasecurebank.entity.User;
import com.thiru.thejavasecurebank.repository.UserRepository;
import com.thiru.thejavasecurebank.utils.Accountnumber_generator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserServiceImpl implements UserService {
    //create account
    //check if user has already account

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserEmailDetails userEmailDetails;

    @Override
    public BankResponse createAccount(UserRequest userRequest) {



        if(userRepository.existsByEmail(userRequest.getEmail()))
        {
            BankResponse response = new BankResponse();

            response.setResponsecode(Accountnumber_generator.account_exists_code);
            response.setResponsemessage(Accountnumber_generator.account_exists_message);
            response.setAccountInfo(null);

            return response;
        }

        User newuser = new User();

        newuser.setFirstName(userRequest.getFirstName());
        newuser.setLastName(userRequest.getLastName());
        newuser.setOtherName(userRequest.getOtherName());
        newuser.setGender(userRequest.getGender());
        newuser.setAddress(userRequest.getAddress());
        newuser.setStateOrigin(userRequest.getStateOrigin());
        newuser.setAccountNumber(Accountnumber_generator.accountno());
        newuser.setAccountBalance(BigDecimal.ZERO);
        newuser.setPhoneNumber(userRequest.getPhoneNumber());
        newuser.setAlternative_phoneNumber(userRequest.getAlternative_phoneNumber());
        newuser.setStatus("Active");

        User savedUser = userRepository.save(newuser);

        BankResponse res = new BankResponse();

        AccountInfo accountInfo = new AccountInfo();

        EmailDetails emailDetails = new EmailDetails();

        emailDetails.setRecipient(savedUser.getEmail());
        emailDetails.setSubject("REGARDING TO ACCOUNT CREATION");
        emailDetails.setMessageBody(
                "Hi " + savedUser.getFirstName() +
                        ", Your account is created. Acc No: " + savedUser.getAccountNumber()
        );

        userEmailDetails.sending_email(emailDetails);

        res.setResponsecode(Accountnumber_generator.account_create_code);
        res.setResponsemessage(Accountnumber_generator.account_create_message);

        accountInfo.setAccountbalance(savedUser.getAccountBalance());
        accountInfo.setAccountnumber(savedUser.getAccountNumber());
        accountInfo.setAccountname(savedUser.getFirstName());

        res.setAccountInfo(accountInfo);

        return res;


    }
}
