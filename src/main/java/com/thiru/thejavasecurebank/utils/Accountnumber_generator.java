package com.thiru.thejavasecurebank.utils;

import java.time.*;


public class Accountnumber_generator {

   public  final static String account_exists_code = "001";
   public final static  String account_exists_message= "this user has already have the account";

    public  final static String account_create_code = "002";
    public final static  String account_create_message= "this user can have account";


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
