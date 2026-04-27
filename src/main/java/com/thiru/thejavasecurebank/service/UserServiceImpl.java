package com.thiru.thejavasecurebank.service;

import com.thiru.thejavasecurebank.dto.*;
import com.thiru.thejavasecurebank.entity.User;
import com.thiru.thejavasecurebank.repository.UserRepository;
import com.thiru.thejavasecurebank.utils.Accountnumber_generator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;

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
        newuser.setEmail(userRequest.getEmail());
        newuser.setAccountNumber(Accountnumber_generator.accountno());
        newuser.setAccountBalance(BigDecimal.ZERO);
        newuser.setPhoneNumber(userRequest.getPhoneNumber());
        newuser.setAlternativePhoneNumber(userRequest.getAlternativePhoneNumber());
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

        try {
            userEmailDetails.sending_email(emailDetails);
        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }

        res.setResponsecode(Accountnumber_generator.account_create_code);
        res.setResponsemessage(Accountnumber_generator.account_create_message);

        accountInfo.setAccountBalance(savedUser.getAccountBalance());
        accountInfo.setAccountNumber(savedUser.getAccountNumber());
        accountInfo.setAccountName(savedUser.getFirstName());

        res.setAccountInfo(accountInfo);

        return res;


    }

    @Override
    public BankResponse balanceEnquiry(EnquiryRequest request) {

        boolean userExist = userRepository.existsByAccountNumber(request.getAccountNumber());

        BankResponse ans = new BankResponse();
        if(!userExist)
        {
            ans.setResponsecode(Accountnumber_generator.account_not_exist_code);

            ans.setResponsemessage(Accountnumber_generator.account_not_exist_message);
            ans.setAccountInfo(null);
            return ans;
        }

        User foundUser = userRepository.findByAccountNumber(request.getAccountNumber());

        AccountInfo accountInfo = new AccountInfo();

        ans.setResponsecode(Accountnumber_generator.account_exists_code);
        ans.setResponsemessage(Accountnumber_generator.account_exists_message);

        accountInfo.setAccountName(foundUser.getFirstName());
        accountInfo.setAccountBalance(foundUser.getAccountBalance());
        accountInfo.setAccountNumber(foundUser.getAccountNumber());

        ans.setAccountInfo(accountInfo);

        return ans;





    }

    @Override
    public String findByName(EnquiryRequest request) {

        boolean userFound = userRepository.existsByAccountNumber(request.getAccountNumber());
        BankResponse res = new BankResponse();

        if(!userFound)
        {
            return Accountnumber_generator.account_not_exist_message;
        }

        User founded = userRepository.findByAccountNumber(request.getAccountNumber());

        return founded.getFirstName() + " " +founded.getLastName();
    }

    @Override
    public BankResponse creditAccount(CreditToDebit credit) {

        boolean userExist = userRepository.existsByAccountNumber(credit.getAccountNumber());
        BankResponse res = new BankResponse();

        if(!userExist)
        {
            res.setResponsecode(Accountnumber_generator.account_not_exist_code);
            res.setResponsemessage(Accountnumber_generator.account_not_exist_message);
            res.setResponsecode(null);
            return res;
        }

        User creditUser = userRepository.findByAccountNumber(credit.getAccountNumber());

        creditUser.setAccountBalance(creditUser.getAccountBalance().add(credit.getAmount()));

        userRepository.save(creditUser);

        res.setResponsecode(Accountnumber_generator.account_amount_credited_success);
        res.setResponsemessage(Accountnumber_generator.account_amount_credited_message);

        AccountInfo accountInfo = new AccountInfo();

        accountInfo.setAccountNumber(credit.getAccountNumber());
        accountInfo.setAccountName(creditUser.getFirstName()+" "+creditUser.getLastName()+" "+creditUser.getOtherName());
        accountInfo.setAccountBalance(creditUser.getAccountBalance());

        res.setAccountInfo(accountInfo);

        return res;
    }

    @Override
    public BankResponse debitAccount(CreditToDebit debit) {

        boolean userExist = userRepository.existsByAccountNumber(debit.getAccountNumber());
        BankResponse res = new BankResponse();

        if(!userExist)
        {
            res.setResponsecode(Accountnumber_generator.account_not_exist_code);
            res.setResponsemessage(Accountnumber_generator.account_not_exist_message);
            res.setAccountInfo(null);
            return res;
        }

        User debitUser = userRepository.findByAccountNumber(debit.getAccountNumber());

        BigInteger accountBalance = debitUser.getAccountBalance().toBigInteger();
        BigInteger debitAmount = debit.getAmount().toBigInteger();

        if(accountBalance.intValue() < debitAmount.intValue())
        {
            res.setResponsecode(Accountnumber_generator.account_amount_debited_failure);
            res.setResponsemessage(Accountnumber_generator.account_amount_debited_failmessage);
            res.setAccountInfo(null);
            return res;
        }

        else {

            res.setResponsecode(Accountnumber_generator.account_amount_debited_success);
            res.setResponsemessage(Accountnumber_generator.account_amount_debited_message);
            debitUser.setAccountBalance(debitUser.getAccountBalance().subtract(debit.getAmount()));
            userRepository.save(debitUser);

            AccountInfo accountInfo = new AccountInfo();

            accountInfo.setAccountNumber(debit.getAccountNumber());
            accountInfo.setAccountBalance(debitUser.getAccountBalance());
            accountInfo.setAccountName(debitUser.getFirstName()+" "+debitUser.getLastName()+" "+debitUser.getOtherName());
            res.setAccountInfo(accountInfo);

            return res;


        }

    }

    @Override
    public BankResponse TransferDetails(TransferAccount transfer) {

        boolean destinationUserExist = userRepository.existsByAccountNumber(transfer.getDestinationAccountNumber());
        BankResponse res = new BankResponse();

        if(!destinationUserExist)
        {
            res.setResponsecode(Accountnumber_generator.account_not_exist_code);
            res.setResponsemessage(Accountnumber_generator.account_not_exist_message);
            res.setAccountInfo(null);
            return res;
        }

        User sourceUser = userRepository.findByAccountNumber(transfer.getSourceAccountNumber());
        BigInteger availableAmount = sourceUser.getAccountBalance().toBigInteger();
        BigInteger debitAmount = transfer.getAmount().toBigInteger();
        BigInteger amount = availableAmount.subtract(debitAmount);

        if(amount.intValue() < 0)
        {
           res.setResponsecode(Accountnumber_generator.account_amount_debited_failure);
           res.setResponsemessage(Accountnumber_generator.account_amount_debited_failmessage);
           res.setAccountInfo(null);
           return res;
        }
//        res.setResponsecode(Accountnumber_generator.account_amount_debited_success);
//        res.setResponsemessage(Accountnumber_generator.account_amount_debited_message);
        sourceUser.setAccountBalance(BigDecimal.valueOf(amount.intValue()));
        String sourceUserName = sourceUser.getFirstName()+" "+sourceUser.getLastName()+" "+sourceUser.getOtherName();
        userRepository.save(sourceUser);

        EmailDetails creditAlert = new EmailDetails();
        creditAlert.setRecipient(sourceUser.getEmail());
        creditAlert.setSubject("Transferring money");
        creditAlert.setMessageBody("the amount of " + transfer.getAmount() +" is credited successfully");

        userEmailDetails.sending_email(creditAlert);

        User destinationUser = userRepository.findByAccountNumber(transfer.getDestinationAccountNumber());
        destinationUser.setAccountBalance(destinationUser.getAccountBalance().add(transfer.getAmount()));
        userRepository.save(destinationUser);

        EmailDetails debitAlert = new EmailDetails();
        creditAlert.setRecipient(destinationUser.getEmail());
        creditAlert.setSubject("debited amount successfully");
        creditAlert.setMessageBody("the amount of " + transfer.getAmount() +" is debited successfully from "+sourceUserName);

        userEmailDetails.sending_email(debitAlert);


        res.setResponsemessage(Accountnumber_generator.account_amount_transferred_message);
        res.setResponsecode(Accountnumber_generator.account_amount_transferred_success);

        res.setAccountInfo(null);

        return res;
    }
}
