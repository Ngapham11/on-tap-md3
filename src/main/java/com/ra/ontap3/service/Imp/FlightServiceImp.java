package com.ra.ontap3.service.Imp;

import com.ra.ontap3.dto.FlightDto;
import com.ra.ontap3.model.Flight;
import com.ra.ontap3.repository.FlightRepository;
import com.ra.ontap3.service.FlightService;
import com.ra.ontap3.service.UploadFile;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FlightServiceImp implements FlightService {
    @Autowired
    private UploadFile uploadFile;
    @Autowired
    private FlightRepository flightRepository;
    @Override
    public List<Flight> getFlightsPagination(int page, int size, String searchFlightName, String searchStartingPoint, String searchDestination) {

        return flightRepository.getFlightsPagination(page, size, searchFlightName, searchStartingPoint, searchDestination);
    }

    @Override
    public boolean addFlight(FlightDto flightDto) {
        Flight flight = new Flight();
        flight.setId(flightDto.getId());
        flight.setFlightName(flightDto.getFlightName());
        flight.setStartingPoint(flightDto.getStartingPoint());
        flight.setDestination(flightDto.getDestination());
        flight.setDepartureDate(flightDto.getDepartureDate());
        flight.setTravelTime(flightDto.getTravelTime());
        flight.setTimeUnit(flightDto.getTimeUnit());
        flight.setStatus(flightDto.getStatus());
        if (flightDto.getImage() != null) {
            flight.setImage(uploadFile.uploadFile(flightDto.getImage()));
        }

        return flightRepository.addFlight(flight);
    }

    @Override
    public boolean updateFlight(FlightDto flightDto) {
        Flight flight = flightRepository.getFlightById(flightDto.getId());
        flight.setFlightName(flightDto.getFlightName());
        flight.setStartingPoint(flightDto.getStartingPoint());
        flight.setDestination(flightDto.getDestination());
        flight.setDepartureDate(flightDto.getDepartureDate());
        flight.setTravelTime(flightDto.getTravelTime());
        flight.setTimeUnit(flightDto.getTimeUnit());
        flight.setStatus(flightDto.getStatus());
        if (flightDto.getImage() != null&&!flightDto.getImage().isEmpty()) {
            flight.setImage(uploadFile.uploadFile(flightDto.getImage()));
        }else {
            flight.setImage(flight.getImage());
        }
        return flightRepository.updateFlight(flight);
    }

    @Override
    public boolean deleteFlight(int id) {
        return flightRepository.deleteFlight(id);
    }

    @Override
    public Flight getFlightById(int id) {
        return flightRepository.getFlightById(id);
    }

    @Override
    public int getFlightsCount(String searchFlightName, String searchStartingPoint, String searchDestination) {
        return flightRepository.getFlightsCount(searchFlightName, searchStartingPoint, searchDestination);
    }

    @Override
    public FlightDto findFlightDtoById(int id) {
        Flight flight = flightRepository.getFlightById(id);
        FlightDto flightDto = new FlightDto();
        BeanUtils.copyProperties(flight,flightDto);
        return flightDto;
    }
}
