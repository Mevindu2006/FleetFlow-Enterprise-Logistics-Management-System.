package com.fleetflow.controller;

import com.fleetflow.model.Assignment;
import com.fleetflow.service.AssignmentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping()
    public Assignment saveAssignment(@RequestBody Assignment assignment){
        return assignmentService.saveAssignment(assignment);
    }

    @GetMapping()
    public List<Assignment> retrieveAllAssignments(){
        return assignmentService.retrieveAllAssignments();
    }

    @GetMapping("/{id}")
    public Assignment getAssignment(@PathVariable Long id){
        return assignmentService.getAssignment(id);
    }

    @PutMapping("/{id}")
    public Assignment updateAssignment(@PathVariable Long id, @RequestBody Assignment assignment){
        return assignmentService.updateAssignment(id, assignment);
    }

    @DeleteMapping("/{id}")
    public boolean deleteAssignment(@PathVariable Long id){
        return assignmentService.deleteAssignment(id);
    }

}
