package com.thiru.thejavasecurebank.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor

@NoArgsConstructor

public class UserRequest {

    private String firstName;

    private String lastName;

    private String otherName;

    private String gender;

    private String address;

    private String stateofOrigin;

    private String email;

    private String phoneNumber;

    private String Alternative_phoneNumber;

    private String status;
}
