package org.example.curl.mapper;

import org.example.curl.Dto.Response.TerminalInteractionResponse;
import org.example.curl.Model.TerminalInteraction;
import org.springframework.stereotype.Component;

@Component
public class TerminalInteractionMapper {
    public TerminalInteractionResponse fromTerminalInteraction(TerminalInteraction interaction) {
        TerminalInteractionResponse response = new TerminalInteractionResponse();
        response.setId(interaction.getId());
        response.setAction(interaction.getAction());
        response.setInput(interaction.getInput());
        response.setResult(interaction.getResult());
        response.setCreatedAt(interaction.getCreatedAt());
        return response;
    }
}
