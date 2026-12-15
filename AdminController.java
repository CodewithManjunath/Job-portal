package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.service.AdminService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Endpoints for Administrators to manage users (activate/deactivate) and moderate jobs.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<Page<User>> getUsers(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(adminService.getManagedUsers(page, size));
    }

    @PutMapping("/users/{id}/active")
    public ResponseEntity<Map<String, Object>> toggleUserActive(@PathVariable Long id,
                                                                @RequestBody Map<String, Boolean> body) {
        Boolean active = body.get("active");
        if (active == null) {
            active = true;
        }
        User updated = adminService.setUserActiveStatus(id, active);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User " + updated.getName() + " is now " + (updated.isActive() ? "ACTIVE" : "DEACTIVATED"));
        response.put("user", updated);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(adminService.getAllJobs());
    }

    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<Map<String, String>> deleteJob(@PathVariable Long id) {
        adminService.deleteJob(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Job and all associated applications deleted successfully");
        return ResponseEntity.ok(response);
    }
}
