package org.example.curl.Dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class TerminalInteractionResponse {
    private UUID id;

    private String action;

    private String input;

    private String result;

    private LocalDateTime createdAt;
}
