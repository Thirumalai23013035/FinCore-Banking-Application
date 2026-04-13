package com.thiru.thejavasecurebank.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@Data

@NoArgsConstructor
public class AccountInfo {

    private String accountNumber;
    private String accountName;
    private BigDecimal accountBalance;


}
