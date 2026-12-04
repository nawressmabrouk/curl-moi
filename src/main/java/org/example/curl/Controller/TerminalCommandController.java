package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.TerminalCommandResponse;
import org.example.curl.Dto.requestt.TerminalCommandRequest;
import org.example.curl.Service.Interface.TerminalCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/terminal-commands")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TerminalCommandController {

    private final TerminalCommandService terminalCommandService;

    // CREATE COMMAND
    @PostMapping("/{applicationId}")
    public ResponseEntity<TerminalCommandResponse> createCommand(
            @RequestBody TerminalCommandRequest request,
            @PathVariable UUID applicationId,
            @RequestParam(required = false) UUID applicationStateId) {

        TerminalCommandResponse response =
                terminalCommandService.createCommand(
                        request, applicationId, applicationStateId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL COMMANDS
    @GetMapping
    public ResponseEntity<List<TerminalCommandResponse>> getAllCommands() {
        return ResponseEntity.ok(
                terminalCommandService.getAllCommands());
    }

    // GET COMMANDS BY APPLICATION
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<TerminalCommandResponse>> getCommandsByApplication(
            @PathVariable UUID applicationId) {

        return ResponseEntity.ok(
                terminalCommandService.getCommandsByApplication(applicationId));
    }

    // GET COMMANDS BY APPLICATION STATE
    @GetMapping("/state/{applicationStateId}")
    public ResponseEntity<List<TerminalCommandResponse>> getCommandsByState(
            @PathVariable UUID applicationStateId) {

        return ResponseEntity.ok(
                terminalCommandService.getCommandsByState(applicationStateId));
    }

    // GET ACTIVE COMMANDS
    @GetMapping("/active")
    public ResponseEntity<List<TerminalCommandResponse>> getActiveCommands() {

        return ResponseEntity.ok(
                terminalCommandService.getActiveCommands());
    }

    // GET COMMAND BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TerminalCommandResponse> getCommandById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                terminalCommandService.getCommandById(id));
    }

    // UPDATE COMMAND
    @PutMapping("/{id}")
    public ResponseEntity<TerminalCommandResponse> updateCommand(
            @PathVariable UUID id,
            @RequestBody TerminalCommandRequest request) {

        return ResponseEntity.ok(
                terminalCommandService.updateCommand(id, request));
    }

    // DELETE COMMAND
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommand(
            @PathVariable UUID id) {

        terminalCommandService.deleteCommand(id);
        return ResponseEntity.noContent().build();
    }
}