package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.ApplicationResponse;
import org.example.curl.Dto.requestt.ApplicationRequest;
import org.example.curl.Service.Interface.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;

    // CREATE APPLICATION
    @PostMapping
    public ResponseEntity<ApplicationResponse> createApplication(
            @RequestBody ApplicationRequest application) {

        return new ResponseEntity<>(
                applicationService.createApplication(application),
                HttpStatus.CREATED
        );
    }

    // GET ALL APPLICATIONS
    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getAllApplications() {

        return ResponseEntity.ok(
                applicationService.getAllApplications()
        );
    }

    // GET APPLICATION BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                applicationService.getApplicationById(id)
        );
    }

    // GET APPLICATION BY NAME
    @GetMapping("/name/{name}")
    public ResponseEntity<ApplicationResponse> getApplicationByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                applicationService.getApplicationByName(name)
        );
    }

    // UPDATE APPLICATION
    @PutMapping("/{id}")
    public ResponseEntity<ApplicationResponse> updateApplication(
            @PathVariable UUID id,
            @RequestBody ApplicationRequest application) {

        return ResponseEntity.ok(
                applicationService.updateApplication(id, application)
        );
    }

    // DELETE APPLICATION
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(
            @PathVariable UUID id) {

        applicationService.deleteApplication(id);

        return ResponseEntity.noContent().build();
    }
}
