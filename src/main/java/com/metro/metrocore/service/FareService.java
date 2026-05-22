package com.metro.metrocore.service;

import com.metro.metrocore.enums.PassengerType;
import com.metro.metrocore.model.MetroCard;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class FareService {

    public BigDecimal getFare(MetroCard metroCard, PassengerType passengerType){
        if(passengerType.equals(PassengerType.ADULT)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(100);
            }else{
                return new BigDecimal(200);
            }
        }else if(passengerType.equals(PassengerType.SENIOR_CITIZEN)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(50);
            }else{
                return new BigDecimal(100);
            }
        }else if(passengerType.equals(PassengerType.KID)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(25);
            }else{
                return new BigDecimal(50);
            }
        }else {
            throw new RuntimeException("INVALID PASSENGER TYPE");
        }
    }
    public BigDecimal getDiscount(MetroCard metroCard,PassengerType passengerType){
        if(passengerType.equals(PassengerType.ADULT)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(100);
            }
        }else if(passengerType.equals(PassengerType.SENIOR_CITIZEN)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(50);
            }
        }else if(passengerType.equals(PassengerType.KID)){
            if(metroCard.getIsReturnJourney()){
                return new BigDecimal(25);
            }
        }
        return BigDecimal.ZERO;
    }
    public BigDecimal getServiceFee(BigDecimal amount){
        return amount.multiply(new BigDecimal("0.02"));
    }
}
