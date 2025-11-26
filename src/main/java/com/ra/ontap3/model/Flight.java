package com.ra.ontap3.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "flight")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "flight_name")
    private String flightName;
    @Column(name = "starting_point")
    private String startingPoint ;
    private String destination;
    @Column(name = "departure_date")
    private LocalDate departureDate;
    @Column(name = "travel_time")
    private int travelTime;
    @Column(name = "time_unit")
    private String timeUnit;
    private String image;
@Enumerated(EnumType.STRING)
    private Status status;
}
