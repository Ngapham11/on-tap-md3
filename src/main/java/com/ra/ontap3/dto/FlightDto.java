package com.ra.ontap3.dto;


import com.ra.ontap3.model.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FlightDto {
  @NotNull
    private int id;
    @NotBlank(message = "Không được để trống")
    private String flightName;
    @NotBlank(message = "Không được để trống")
    private String startingPoint;
    @NotBlank(message = "Không được để trống")
    private String destination;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;
    @NotNull(message = "Không được để trống")
    private int travelTime;
    @NotBlank(message = "Không được để trống")
    private String timeUnit;
    private MultipartFile image;
    @Enumerated(EnumType.STRING)
    private Status status;
}
