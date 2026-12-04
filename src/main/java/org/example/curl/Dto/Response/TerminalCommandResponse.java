package org.example.curl.Dto.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TerminalCommandResponse {

    private UUID id;

    private String command;

    private String description;

    private String path;

    private boolean active;

    private List<TerminalInteractionResponse> terminalInteractions;
}
