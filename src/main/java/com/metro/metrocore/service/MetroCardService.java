package com.metro.metrocore.service;

import com.metro.metrocore.model.MetroCard;
import com.metro.metrocore.repository.MetroCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MetroCardService {
    private final MetroCardRepository metroCardRepository;
    public void createMetroCard(String cardNumber, BigDecimal balance){
        MetroCard metroCard=new MetroCard(cardNumber,balance,false);
        metroCardRepository.save(metroCard);
    }
    public MetroCard getMetroCard(String cardNumber){
        MetroCard metroCard=metroCardRepository.findByCardNumber(cardNumber);
        if(metroCard==null){
            System.out.println();
            System.out.println("MetroCard not found.");
            System.out.println();
            return null;
        }
        return metroCard;
    }
    public void recharge(MetroCard metroCard,BigDecimal amount){
        if(metroCardRepository.findByCardNumber(metroCard.getCardNumber())==null){
            System.out.println();
            System.out.println("MetroCard not found.");
            System.out.println();
            return;
        }
        metroCard.setBalance(metroCard.getBalance().add(amount));
        metroCardRepository.save(metroCard);
    }
    public void deductFare(MetroCard metroCard,BigDecimal fare){
        if(metroCardRepository.findByCardNumber(metroCard.getCardNumber())==null){
            System.out.println();
            System.out.println("MetroCard not found.");
            System.out.println();
            return;
        }
        metroCard.setBalance(metroCard.getBalance().subtract(fare));
        metroCardRepository.save(metroCard);
    }
}
