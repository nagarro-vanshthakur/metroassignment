package com.metro.metrocore.repository;

import com.metro.metrocore.model.MetroCard;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class MetroCardRepository {
    private final Map<String, MetroCard> metroCards = new HashMap<>();

    public void save(MetroCard metroCard){
        metroCards.put(metroCard.getCardNumber(),metroCard);
    }

    public MetroCard findByCardNumber(String cardNumber){
        if(!metroCards.containsKey(cardNumber)){
            return null;
        }
        return metroCards.get(cardNumber);
    }
}
