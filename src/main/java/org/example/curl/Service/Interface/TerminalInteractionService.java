package org.example.curl.Service.Interface;

import org.example.curl.Model.TerminalInteraction;

import java.util.List;
import java.util.UUID;

public interface TerminalInteractionService {

    TerminalInteraction createInteraction(
            UUID applicationId,
            UUID terminalCommandId,
            String action,
            String input,
            String result
    );

    List<TerminalInteraction> getAllInteractions();

    List<TerminalInteraction> getInteractionsByApplication(UUID applicationId);

    List<TerminalInteraction> getInteractionsByCommand(UUID terminalCommandId);

    TerminalInteraction getInteractionById(UUID id);

    void deleteInteraction(UUID id);
}
