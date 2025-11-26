package com.ra.ontap3.repository;

import com.ra.ontap3.dto.FlightDto;
import com.ra.ontap3.model.Flight;

import java.util.List;

public interface FlightRepository {
    List<Flight> getFlightsPagination(int page, int size,String searchFlightName,
                                      String searchStartingPoint, String searchDestination);
    boolean addFlight(Flight flight);
    boolean updateFlight(Flight flight);
    boolean deleteFlight(int id);
    Flight getFlightById(int id);
    int getFlightsCount(String searchFlightName,String searchStartingPoint,String searchDestination);
}
