package com.fleetflow.repository;

import com.fleetflow.model.Assignment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AssignmentRepository {

    private final Long countId = 1l;

    private final List<Assignment> assignments = new ArrayList<>();

    public Assignment saveAssignment(Assignment assignment){
        assignment.setAssignmentId(countId);
        assignments.add(assignment);
        return assignment;
    }

    public List<Assignment> retrieveAllAssignments(){
        return assignments;
    }

}
