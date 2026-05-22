package com.metro.metrocore.service;

import com.metro.metrocore.enums.PassengerType;
import com.metro.metrocore.enums.Station;
import com.metro.metrocore.model.StationSummary;
import com.metro.metrocore.repository.StationSummaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SummaryService {

    private final StationSummaryRepository stationSummaryRepository;
    public void printSummary(){
        StationSummary centralStationSummary = stationSummaryRepository.findByStation(Station.CENTRAL);
        StationSummary airportStationSummary = stationSummaryRepository.findByStation(Station.AIRPORT);

        System.out.println();
        System.out.println("TOTAL_COLLECTION " + centralStationSummary.getStation() +" "+ centralStationSummary.getTotalCollection() + " " +centralStationSummary.getTotalDiscount());
        Map<PassengerType, Integer> centralPassengerCounts = centralStationSummary.getPassengerCounts();
        centralPassengerCounts.entrySet()
                .stream()
                .sorted((e1, e2) -> {
                    int countCompare = e2.getValue().compareTo(e1.getValue());
                    if(countCompare != 0){
                        return countCompare;
                    }
                    return e1.getKey().name().compareTo(e2.getKey().name());
                })
                .forEach(entry ->
                        System.out.println(
                                entry.getKey() + " " + entry.getValue()
                        ));

        System.out.println();
        System.out.println("TOTAL_COLLECTION " + airportStationSummary.getStation() +" "+ airportStationSummary.getTotalCollection() + " " + airportStationSummary.getTotalDiscount());
        Map<PassengerType, Integer> airportPassengerCounts = airportStationSummary.getPassengerCounts();
        airportPassengerCounts.entrySet()
                .stream()
                .sorted((e1, e2) -> {
                    int countCompare = e2.getValue().compareTo(e1.getValue());
                    if(countCompare != 0){
                        return countCompare;
                    }
                    return e1.getKey().name().compareTo(e2.getKey().name());
                })
                .forEach(entry ->
                        System.out.println(
                                entry.getKey() + " " + entry.getValue()
                        ));
        System.out.println();
    }
    public void updateSummary(Station station, PassengerType passengerType, BigDecimal totalAmountCollected,BigDecimal discount){
        StationSummary stationSummary=stationSummaryRepository.findByStation(station);

        stationSummary.setTotalCollection(stationSummary.getTotalCollection().add(totalAmountCollected));
        stationSummary.setTotalDiscount(stationSummary.getTotalDiscount().add(discount));

        Map<PassengerType, Integer> passengerCounts = stationSummary.getPassengerCounts();
        passengerCounts.put(passengerType , passengerCounts.getOrDefault(passengerType,0)+1);

        stationSummary.setPassengerCounts(passengerCounts);
        stationSummaryRepository.save(station,stationSummary);
    }
}
