package com.thiru.thejavasecurebank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditToDebit {
    private String accountNumber;
    private BigDecimal amount;
}
