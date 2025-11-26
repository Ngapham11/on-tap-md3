package com.ra.ontap3.repository;

import com.ra.ontap3.dto.FlightDto;
import com.ra.ontap3.model.Flight;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class FlightRepositoryImp implements FlightRepository{
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Flight> getFlightsPagination(int page, int size, String searchFlightName, String searchStartingPoint, String searchDestination) {
        String hql="from Flight f where f.flightName like :searchFlightName and f.startingPoint like :searchStartingPoint and f.destination like :searchDestination";
        List<Flight>flightList=entityManager.createQuery(hql, Flight.class)
                .setParameter("searchFlightName",'%'+searchFlightName+'%')
                .setParameter("searchStartingPoint",'%'+searchStartingPoint+'%')
                .setParameter("searchDestination",'%'+searchDestination+'%')
                .setFirstResult((page-1)*size).setMaxResults(size)
                .getResultList();
        return flightList;
    }
@Transactional
    @Override
    public boolean addFlight(Flight flight) {
        try {
            entityManager.persist(flight);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
@Transactional
    @Override
    public boolean updateFlight(Flight flight) {
        try {
            entityManager.merge(flight);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
@Transactional
    @Override
    public boolean deleteFlight(int id) {
        try {
            Flight flight=entityManager.find(Flight.class, id);
            entityManager.remove(flight);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Flight getFlightById(int id) {
        return entityManager.find(Flight.class,id);
    }

    @Override
    public int getFlightsCount(String searchFlightName, String searchStartingPoint, String searchDestination) {
     String hql="from Flight f where f.flightName like :searchFlightName and f.startingPoint like :searchStartingPoint and f.destination like :searchDestination";
     int count=   entityManager.createQuery(hql, Flight.class)
                .setParameter("searchFlightName",'%'+searchFlightName+'%')
                .setParameter("searchStartingPoint",'%'+searchStartingPoint+'%')
                .setParameter("searchDestination",'%'+searchDestination+'%').getResultList().size();
        return count;
    }
}
