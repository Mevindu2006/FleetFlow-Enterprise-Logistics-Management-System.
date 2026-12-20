package com.fleetflow.repository;

import com.fleetflow.model.Assignment;
import com.fleetflow.model.Driver;
import com.fleetflow.model.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AssignmentRepository {

    private Long countId = 6l;

    private final DriverRepository driverRepository;

    public AssignmentRepository(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
        assignments.add(new Assignment(1L, 1L, 1L, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 25), "ACTIVE"));
        assignments.add(new Assignment(2L, 2L, 2L, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 24), "ACTIVE"));
        assignments.add(new Assignment(3L, 3L, 3L, LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 19), "COMPLETED"));
        assignments.add(new Assignment(4L, 4L, 4L, LocalDate.of(2026, 12, 17), LocalDate.of(2026, 12, 19), "COMPLETED"));
        assignments.add(new Assignment(5L, 5L, 5L, LocalDate.of(2026, 12, 19), LocalDate.of(2026, 12, 23), "ACTIVE"));
    }

    private final List<Assignment> assignments = new ArrayList<>();

    public Assignment saveAssignment(Assignment assignment){
        assignment.setAssignmentId(countId++);
        assignments.add(assignment);
        return assignment;
    }

    public List<Assignment> retrieveAllAssignments(){
        return assignments;
    }

    public Assignment getAssignment(Long id){
        for(Assignment assignment : assignments){
            if(assignment.getAssignmentId().equals(id)){
                return assignment;
            }
        }
        return null;
    }

    public Assignment updateAssignment(Long id, Assignment assignment){
        for(int i = 0; assignments.size() > i; i++){
            if(assignments.get(i).getAssignmentId().equals(id)){
                assignment.setAssignmentId(id);
                assignments.set(i, assignment);
                return assignment;
            }
        }
        return null;
    }

    public boolean deleteAssignment(Long id){
        for(Assignment assignment : assignments){
            if(assignment.getAssignmentId().equals(id)){
                assignments.remove(assignment);
                return true;
            }
        }
        return false;
    }

}
