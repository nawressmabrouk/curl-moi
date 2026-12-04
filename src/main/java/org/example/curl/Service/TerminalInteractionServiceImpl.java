package org.example.curl.Service;


import lombok.RequiredArgsConstructor;
import org.example.curl.Model.Application;
import org.example.curl.Model.TerminalCommand;
import org.example.curl.Model.TerminalInteraction;
import org.example.curl.Service.Interface.TerminalInteractionService;
import org.example.curl.repository.ApplicationRepository;
import org.example.curl.repository.TerminalCommandRepository;
import org.example.curl.repository.TerminalInteractionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
@Service

@RequiredArgsConstructor
public class TerminalInteractionServiceImpl implements TerminalInteractionService {
    private final TerminalInteractionRepository terminalInteractionRepository;
    private final ApplicationRepository applicationRepository;
    private final TerminalCommandRepository terminalCommandRepository;
    @Override
    public TerminalInteraction createInteraction(UUID applicationId, UUID terminalCommandId, String action, String input, String result) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        TerminalCommand terminalCommand = terminalCommandRepository.findById(terminalCommandId)
                .orElseThrow(() ->
                        new RuntimeException("Terminal command not found"));

        // Verify that the command belongs to this application
        if (!terminalCommand.getApplication().getId().equals(applicationId)) {
            throw new RuntimeException(
                    "Terminal command does not belong to this application");
        }

        TerminalInteraction interaction = new TerminalInteraction();

        interaction.setAction(action);
        interaction.setInput(input);
        interaction.setResult(result);
        interaction.setApplication(application);
        interaction.setTerminalCommand(terminalCommand);

        return terminalInteractionRepository.save(interaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TerminalInteraction> getAllInteractions() {
        return terminalInteractionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TerminalInteraction> getInteractionsByApplication(UUID applicationId) {
        return terminalInteractionRepository.findByApplication_Id(applicationId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TerminalInteraction> getInteractionsByCommand(UUID terminalCommandId) {
        return terminalInteractionRepository.findByTerminalCommand_Id(terminalCommandId);
    }

    @Override
    @Transactional(readOnly = true)
    public TerminalInteraction getInteractionById(UUID id) {
        return terminalInteractionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Terminal interaction not found with id: " + id));
    }

    @Override
    public void deleteInteraction(UUID id) {
        TerminalInteraction interaction = terminalInteractionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Terminal interaction not found with id: " + id));

        terminalInteractionRepository.delete(interaction);
    }

}
