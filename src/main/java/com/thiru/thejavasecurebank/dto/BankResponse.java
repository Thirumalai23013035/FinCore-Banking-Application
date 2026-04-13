package com.thiru.thejavasecurebank.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data

@AllArgsConstructor

public class BankResponse {

    private String responsecode;
    private String responsemessage;
    private AccountInfo accountInfo;

}
