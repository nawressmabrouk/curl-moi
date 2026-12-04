package org.example.curl.Dto.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStateResponse {

    private UUID id;

    private String stateKey;

    private String stateValue;

    private LocalDateTime updatedAt;

    private List<TerminalCommandResponse> terminalCommands;
}
