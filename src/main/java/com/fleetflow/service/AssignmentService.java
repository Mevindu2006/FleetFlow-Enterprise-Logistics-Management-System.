package com.fleetflow.service;

import com.fleetflow.model.Assignment;
import com.fleetflow.repository.AssignmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;


    public Assignment saveAssignment(Assignment assignment){
        return assignmentRepository.saveAssignment(assignment);
    }

    public List<Assignment> retrieveAllAssignments(){
        return assignmentRepository.retrieveAllAssignments();
    }

    public Assignment getAssignment(Long id){
        return assignmentRepository.getAssignment(id);
    }

    public Assignment updateAssignment(Long id, Assignment assignment){
        return assignmentRepository.updateAssignment(id, assignment);
    }

    public boolean deleteAssignment(Long id){
        return assignmentRepository.deleteAssignment(id);
    }


}
