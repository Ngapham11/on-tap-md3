package com.ra.ontap3.service;

import com.ra.ontap3.dto.FlightDto;
import com.ra.ontap3.model.Flight;

import java.util.List;

public interface FlightService {
    List<Flight> getFlightsPagination(int page, int size, String searchFlightName,
                                      String searchStartingPoint, String searchDestination);
    boolean addFlight(FlightDto flightDto);
    boolean updateFlight(FlightDto flightDto);
    boolean deleteFlight(int id);
    Flight getFlightById(int id);
    int getFlightsCount(String searchFlightName,String searchStartingPoint,String searchDestination);
    FlightDto findFlightDtoById(int id);
}
