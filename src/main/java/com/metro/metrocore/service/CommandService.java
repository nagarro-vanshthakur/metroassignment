package com.metro.metrocore.service;

import com.metro.metrocore.enums.PassengerType;
import com.metro.metrocore.enums.Station;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandService {

    private final MetroCardService metroCardService;
    private final CheckInService checkInService;
    private final SummaryService summaryService;

    public void processCommand(String command) {
        List<String> parts = Arrays.asList(command.trim().split("\\s+"));
        try {
            if (parts.get(0).equalsIgnoreCase("BALANCE") && parts.size() == 3) {
                String cardNumber = parts.get(1);
                BigDecimal balance = new BigDecimal(parts.get(2));
                metroCardService.createMetroCard(cardNumber, balance);
                System.out.println("MetroCard " + cardNumber + " created successfully with balance " + balance + ".");
            }
            else if (parts.get(0).equalsIgnoreCase("CHECK_IN") && parts.size() == 4) {
                String cardNumber = parts.get(1);
                PassengerType passengerType = PassengerType.valueOf(parts.get(2).toUpperCase());
                Station station = Station.valueOf(parts.get(3).toUpperCase());
                boolean checkedIn = checkInService.checkIn(cardNumber, passengerType, station);
                if (checkedIn) {
                    System.out.println("Check-in successful for MetroCard " + cardNumber + " at " + station + " for passenger type " + passengerType + ".");
                }
            }
            else if (parts.get(0).equalsIgnoreCase("PRINT_SUMMARY") && parts.size() == 1) {
                summaryService.printSummary();
                System.out.println("Station summary generated successfully.");
            }
            else {
                printInvalidCommandMessage();
            }
        }
        catch (Exception e) {
            printInvalidCommandMessage();
        }
    }

    private void printInvalidCommandMessage() {
        System.out.println();
        System.out.println("Invalid command.");
        System.out.println("Please enter one of the following commands:");
        System.out.println("BALANCE <METROCARD_NUMBER> <BALANCE_IN_THE_METROCARD>");
        System.out.println("CHECK_IN <METROCARD_NUMBER> <PASSENGER_TYPE> <FROM_STATION>");
        System.out.println("PRINT_SUMMARY");
        System.out.println();
    }
}