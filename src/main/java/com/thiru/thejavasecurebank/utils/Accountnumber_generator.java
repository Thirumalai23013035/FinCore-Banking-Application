package com.thiru.thejavasecurebank.utils;

import java.time.*;


public class Accountnumber_generator {

   public  final static String account_exists_code = "001";
   public final static  String account_exists_message= "this user has already have the account";

    public  final static String account_create_code = "002";
    public final static  String account_create_message= "Account created successfully";

    public final static String account_not_exist_code = "003";
    public final static String account_not_exist_message="User not Existed in the Bank";

    public final static String account_amount_credited_success ="004";
    public final static String account_amount_credited_message ="Amount Credited Successfully";

    public final static String  account_amount_debited_success ="005";
    public final static String account_amount_debited_message ="Amount debited Successfully";

    public final static String  account_amount_debited_failure ="006";
    public final static String account_amount_debited_failmessage ="Insufficient balance so can't debit the amount";

    public final static String  account_amount_transferred_success ="007";
    public final static String account_amount_transferred_message ="Amount successfully transferred to the another account";



    public static String accountno()
    {
        int year = Year.now().getValue();

        int random = 100000+ (int) (Math.random() * (900000));

        String year1 = String.valueOf(year);
        String random1 = String.valueOf(random);

        StringBuilder accountid = new StringBuilder();



        return accountid.append(year1).append(random1).toString();


    }
}
