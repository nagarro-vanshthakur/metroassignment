package com.metro.metrocore.model;

import com.metro.metrocore.enums.PassengerType;
import com.metro.metrocore.enums.Station;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
public class StationSummary {
    private Station station;
    private BigDecimal totalCollection;
    private BigDecimal totalDiscount;
    private Map<PassengerType,Integer> passengerCounts;
}
