
package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.ApplicationStateResponse;
import org.example.curl.Dto.requestt.ApplicationStateRequest;
import org.example.curl.Model.ApplicationState;
import org.example.curl.Service.Interface.ApplicationStateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/application-states")
@RequiredArgsConstructor
public class ApplicationStateController {

    private final ApplicationStateService applicationStateService;

    // CREATE STATE FOR AN APPLICATION
    @PostMapping("/application/{applicationId}")
    public ResponseEntity<ApplicationStateResponse> createState(
            @PathVariable UUID applicationId,
            @RequestBody ApplicationStateRequest state) {

        return new ResponseEntity<>(
                applicationStateService.createState(state, applicationId),
                HttpStatus.CREATED
        );
    }

    // GET ALL STATES
    @GetMapping
    public ResponseEntity<List<ApplicationStateResponse>> getAllStates() {

        return ResponseEntity.ok(
                applicationStateService.getAllStates()
        );
    }

    // GET STATE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApplicationStateResponse> getStateById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                applicationStateService.getStateById(id)
        );
    }

    // GET STATE BY KEY
    @GetMapping("/key/{stateKey}")
    public ResponseEntity<ApplicationStateResponse> getStateByKey(
            @PathVariable String stateKey) {

        return ResponseEntity.ok(
                applicationStateService.getStateByKey(stateKey)
        );
    }

    // UPDATE STATE
    @PutMapping("/{id}")
    public ResponseEntity<ApplicationStateResponse> updateState(
            @PathVariable UUID id,
            @RequestBody ApplicationState state) {

        return ResponseEntity.ok(
                applicationStateService.updateState(id, state)
        );
    }

    // DELETE STATE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteState(
            @PathVariable UUID id) {

        applicationStateService.deleteState(id);

        return ResponseEntity.noContent().build();
    }
}
