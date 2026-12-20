package com.fleetflow.service;

import com.fleetflow.model.Assignment;
import com.fleetflow.model.Driver;
import com.fleetflow.model.Vehicle;
import com.fleetflow.repository.AssignmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final DriverService driverService;
    private final VehicleService vehicleService;

    public Assignment saveAssignment(Assignment assignment){

        Driver driver = driverService.getDriverById(assignment.getDriverId());
        Vehicle vehicle = vehicleService.getVehicleById(assignment.getVehicleId());

        if (driver == null || vehicle == null) {
            return null;
        }
            return assignmentRepository.saveAssignment(assignment);
    }

    public List<Assignment> retrieveAllAssignments(){
        return assignmentRepository.retrieveAllAssignments();
    }

    public Assignment getAssignment(Long id){
        return assignmentRepository.getAssignment(id);
    }

    public Assignment updateAssignment(Long id, Assignment assignment){
        Driver driver = driverService.getDriverById(assignment.getDriverId());
        Vehicle vehicle = vehicleService.getVehicleById(assignment.getVehicleId());

        if (driver == null || vehicle == null) {
            return null;
        }
        return assignmentRepository.updateAssignment(id, assignment);
    }

    public boolean deleteAssignment(Long id){
        return assignmentRepository.deleteAssignment(id);
    }


}
