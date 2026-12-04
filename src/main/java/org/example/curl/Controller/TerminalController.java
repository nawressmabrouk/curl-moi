
package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Model.Application;
import org.example.curl.Service.Interface.TerminalRenderService;
import org.example.curl.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TerminalController {

    private final ApplicationRepository applicationRepository;
    private final TerminalRenderService terminalRenderService;

    @Value("${terminal.application-id}")
    private UUID applicationId;

    private ResponseEntity<String> render(String content) {
        return ResponseEntity.ok()
                .contentType(new MediaType(
                        "text", "plain", StandardCharsets.UTF_8))
                .body(content);
    }

    private ResponseEntity<String> notFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .contentType(MediaType.TEXT_PLAIN)
                .body("Application not found\n");
    }

    @GetMapping(value = "/", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> home() {

        return applicationRepository.findById(applicationId)
                .map(application ->
                        render(terminalRenderService.renderHome(application)))
                .orElseGet(this::notFound);
    }

    @GetMapping(value = "/about", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> about() {

        return applicationRepository.findById(applicationId)
                .map(application ->
                        render(terminalRenderService.renderAbout(application)))
                .orElseGet(this::notFound);
    }

    @GetMapping(value = "/commands", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> commands() {

        return applicationRepository.findById(applicationId)
                .map(application ->
                        render(terminalRenderService.renderCommands(application)))
                .orElseGet(this::notFound);
    }

    // NEW: APPLICATIONS
    @GetMapping(value = "/applications", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> applications() {

        return applicationRepository.findById(applicationId)
                .map(application ->
                        render(terminalRenderService.renderApplications(application)))
                .orElseGet(this::notFound);
    }
}
