package com.zubair.employeetimesheet.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Leave;
import com.zubair.employeetimesheet.service.LeaveService;

@RestController
@RequestMapping("/leaves")
public class LeaveController {


@Autowired
private LeaveService leaveService;


@PostMapping
public ResponseEntity<Leave> saveLeave(
        @Valid @RequestBody Leave leave) {

    return ResponseEntity.ok(
            leaveService.saveLeave(leave));
}

@GetMapping
public ResponseEntity<List<Leave>> getAllLeaves() {

    return ResponseEntity.ok(
            leaveService.getAllLeaves());
}

@GetMapping("/{id}")
public ResponseEntity<Leave> getLeaveById(
        @PathVariable Long id) {

    return ResponseEntity.ok(
            leaveService.getLeaveById(id));
}

@PutMapping("/{id}")
public ResponseEntity<Leave> updateLeave(
        @PathVariable Long id,
        @Valid @RequestBody Leave leave) {

    return ResponseEntity.ok(
            leaveService.updateLeave(id, leave));
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteLeave(
        @PathVariable Long id) {

    leaveService.deleteLeave(id);

    return ResponseEntity.ok(
            "Leave Deleted Successfully");
}

@GetMapping("/count")
public ResponseEntity<Long> getLeaveCount() {

    return ResponseEntity.ok(
            leaveService.getLeaveCount());
}

@GetMapping("/pending-count")
public ResponseEntity<Long> getPendingLeaveCount() {

    return ResponseEntity.ok(
            leaveService.getPendingLeaveCount());
}

@GetMapping("/employee/{employeeId}")
public ResponseEntity<List<Leave>>
getLeavesByEmployee(
        @PathVariable Long employeeId) {

    return ResponseEntity.ok(
            leaveService.getLeavesByEmployee(employeeId));
}


@GetMapping("/pending")
public ResponseEntity<List<Leave>>
getPendingLeaves() {

    return ResponseEntity.ok(
            leaveService.getPendingLeaves());
}

@PutMapping("/approve/{id}")
public ResponseEntity<String> approveLeave(
        @PathVariable Long id) {

    return ResponseEntity.ok(
            leaveService.approveLeave(id));
}

@PutMapping("/reject/{id}")
public ResponseEntity<String> rejectLeave(
        @PathVariable Long id) {

    return ResponseEntity.ok(
            leaveService.rejectLeave(id));
}

@GetMapping("/my")
public ResponseEntity<List<Leave>> getMyLeaves() {

    return ResponseEntity.ok(
            leaveService.getMyLeaves());
}

@GetMapping("/team")
public ResponseEntity<List<Leave>> getTeamLeaves() {

    return ResponseEntity.ok(
            leaveService.getTeamLeaves());
}

@GetMapping("/manager")
public List<Leave> getManagerLeaves() {

    return leaveService.getManagerLeaves();
}


}
