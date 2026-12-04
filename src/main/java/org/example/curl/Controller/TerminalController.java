
package org.example.curl.Controller;

import lombok.RequiredArgsConstructor;
import org.example.curl.Service.Interface.TerminalRenderService;
import org.example.curl.Service.TerminalApplicationProvider;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;

@RestController
@RequiredArgsConstructor
public class TerminalController {

    private final TerminalApplicationProvider terminalApplicationProvider;
    private final TerminalRenderService terminalRenderService;

    private ResponseEntity<String> render(String content) {
        return ResponseEntity.ok()
                .contentType(new MediaType(
                        "text", "plain", StandardCharsets.UTF_8))
                .body(content);
    }

    @GetMapping(value = "/", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> home() {
        return render(terminalRenderService.renderHome(
                terminalApplicationProvider.get()));
    }

    @GetMapping(value = "/about", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> about() {
        return render(terminalRenderService.renderAbout(
                terminalApplicationProvider.get()));
    }

    @GetMapping(value = "/commands", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> commands() {
        return render(terminalRenderService.renderCommands(
                terminalApplicationProvider.get()));
    }

    @GetMapping(value = "/applications", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> applications() {
        return render(terminalRenderService.renderApplications(
                terminalApplicationProvider.get()));
    }
}
