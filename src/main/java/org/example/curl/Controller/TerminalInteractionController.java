
package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Model.TerminalInteraction;
import org.example.curl.Service.Interface.TerminalInteractionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/terminal-interactions")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TerminalInteractionController {

    private final TerminalInteractionService terminalInteractionService;

    // CREATE INTERACTION
    @PostMapping("/{applicationId}/{terminalCommandId}")
    public ResponseEntity<TerminalInteraction> createInteraction(
            @PathVariable UUID applicationId,
            @PathVariable UUID terminalCommandId,
            @RequestParam String action,
            @RequestParam(required = false) String input,
            @RequestParam(required = false) String result) {

        TerminalInteraction interaction =
                terminalInteractionService.createInteraction(
                        applicationId,
                        terminalCommandId,
                        action,
                        input,
                        result
                );

        return new ResponseEntity<>(interaction, HttpStatus.CREATED);
    }

    // GET ALL INTERACTIONS
    @GetMapping
    public ResponseEntity<List<TerminalInteraction>> getAllInteractions() {
        return ResponseEntity.ok(
                terminalInteractionService.getAllInteractions()
        );
    }

    // GET INTERACTIONS BY APPLICATION
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<TerminalInteraction>> getInteractionsByApplication(
            @PathVariable UUID applicationId) {

        return ResponseEntity.ok(
                terminalInteractionService.getInteractionsByApplication(applicationId)
        );
    }

    // GET INTERACTIONS BY COMMAND
    @GetMapping("/command/{terminalCommandId}")
    public ResponseEntity<List<TerminalInteraction>> getInteractionsByCommand(
            @PathVariable UUID terminalCommandId) {

        return ResponseEntity.ok(
                terminalInteractionService.getInteractionsByCommand(terminalCommandId)
        );
    }

    // GET INTERACTION BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TerminalInteraction> getInteractionById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                terminalInteractionService.getInteractionById(id)
        );
    }

    // DELETE INTERACTION
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInteraction(
            @PathVariable UUID id) {

        terminalInteractionService.deleteInteraction(id);

        return ResponseEntity.noContent().build();
    }
}
