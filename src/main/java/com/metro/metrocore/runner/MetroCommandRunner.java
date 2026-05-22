package com.metro.metrocore.runner;

import com.metro.metrocore.service.CommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@RequiredArgsConstructor
@Component
public class MetroCommandRunner implements CommandLineRunner {
    private final CommandService commandService;

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner=new Scanner(System.in);
        System.out.println("=== Metro Management System ===");
        System.out.println("Please enter one of the following commands:");
        System.out.println("BALANCE <METROCARD_NUMBER> <BALANCE_IN_THE_METROCARD>");
        System.out.println("CHECK_IN <METROCARD_NUMBER> <PASSENGER_TYPE> <FROM_STATION>");
        System.out.println("PRINT_SUMMARY");
        System.out.println("Type EXIT to stop");
        while(true){
            String command=scanner.nextLine();
            if(command.equalsIgnoreCase(("EXIT"))){
                System.out.println("Application Stopped");
                break;
            }
            if(!command.isBlank()){
                commandService.processCommand(command);
            }
        }
        scanner.close();
    }

}
