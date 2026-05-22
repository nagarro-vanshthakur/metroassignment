package com.metro.metrocore.repository;

import com.metro.metrocore.enums.Station;
import com.metro.metrocore.model.StationSummary;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Repository
public class StationSummaryRepository {
    private final Map<Station, StationSummary> stationSummaries = new HashMap<>();

    public StationSummaryRepository() {
        stationSummaries.put(Station.CENTRAL, new StationSummary(Station.CENTRAL, BigDecimal.ZERO, BigDecimal.ZERO, new HashMap<>()));
        stationSummaries.put(Station.AIRPORT, new StationSummary(Station.AIRPORT, BigDecimal.ZERO, BigDecimal.ZERO, new HashMap<>()));
    }

    public StationSummary findByStation(Station station) {
        return stationSummaries.get(station);
    }
    public void save(Station station, StationSummary stationSummary){
        stationSummaries.put(station,stationSummary);
    }
}
