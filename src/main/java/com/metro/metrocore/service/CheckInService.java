package com.metro.metrocore.service;

import com.metro.metrocore.enums.PassengerType;
import com.metro.metrocore.enums.Station;
import com.metro.metrocore.model.MetroCard;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CheckInService {
    private final MetroCardService metroCardService;
    private final FareService fareService;
    private final SummaryService summaryService;
    public boolean checkIn(String cardNumber, PassengerType passengerType, Station station){
        MetroCard metroCard=metroCardService.getMetroCard(cardNumber);
        if(metroCard==null){
            return false;
        }
        BigDecimal toDeduct=fareService.getFare(metroCard,passengerType);
        BigDecimal discount=fareService.getDiscount(metroCard,passengerType);
        BigDecimal serviceFee=BigDecimal.ZERO;
        if(toDeduct.compareTo(metroCard.getBalance()) > 0){
            BigDecimal rechargeAmount = toDeduct.subtract(metroCard.getBalance());
            serviceFee = fareService.getServiceFee(rechargeAmount);
            metroCardService.recharge(metroCard,rechargeAmount);
        }
        metroCardService.deductFare(metroCard,toDeduct);
        BigDecimal totalAmountCollected= toDeduct.add(serviceFee);

        summaryService.updateSummary(station,passengerType,totalAmountCollected,discount);

        if(metroCard.getIsReturnJourney() == false){
            metroCard.setIsReturnJourney(true);
        }else{
            metroCard.setIsReturnJourney(false);
        }
        return true;
    }
}
