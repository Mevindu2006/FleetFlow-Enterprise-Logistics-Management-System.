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

}
