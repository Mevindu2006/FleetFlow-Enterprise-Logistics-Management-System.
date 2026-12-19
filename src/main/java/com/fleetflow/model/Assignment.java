package com.fleetflow.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Assignment {

    private Long assignmentId;
    private Long driverId;
    private Long vehicleId;
    private LocalDate assignmentDate;
    private LocalDate returnDate;
    private String status;

}
