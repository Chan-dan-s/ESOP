package com.jsp.esop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigInteger;
@Data
@AllArgsConstructor
public class GrantDto {
    private BigInteger altKey;
    private BigInteger empId;
    private Long grantNumber;
    private  double price;
    private Long frequency;
    private BigInteger planId;
}
