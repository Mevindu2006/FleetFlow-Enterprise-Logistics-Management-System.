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
