package com.example.backend;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private String email;
    private String businessName;
    private String businessAddress;
    private String mobileNumber;
    private String businessType;
}
