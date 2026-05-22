package com.metro.metrocore.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;

@Getter
@Setter
@AllArgsConstructor
public class MetroCard {
    private String cardNumber;
    private BigDecimal balance;
    private Boolean isReturnJourney;

}
