package org.example.curl.Service;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.TerminalCommandResponse;
import org.example.curl.Dto.requestt.TerminalCommandRequest;
import org.example.curl.Model.Application;
import org.example.curl.Model.ApplicationState;
import org.example.curl.Model.TerminalCommand;
import org.example.curl.Service.Interface.TerminalCommandService;
import org.example.curl.mapper.TerminalCommandMapper;
import org.example.curl.repository.ApplicationRepository;
import org.example.curl.repository.ApplicationStateRepository;
import org.example.curl.repository.TerminalCommandRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TerminalCommandServiceImpl implements TerminalCommandService {
    private final TerminalCommandRepository terminalCommandRepository;
    private final ApplicationRepository applicationRepository;
    private final ApplicationStateRepository applicationStateRepository;
    private final TerminalCommandMapper terminalCommandMapper;

    @Override
    public TerminalCommandResponse createCommand(TerminalCommandRequest request, UUID applicationId, UUID applicationStateId) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        TerminalCommand terminalCommand = new TerminalCommand();

        terminalCommand.setCommand(request.getCommand());
        terminalCommand.setDescription(request.getDescription());
        terminalCommand.setPath(request.getPath());
        terminalCommand.setActive(request.isActive());
        terminalCommand.setApplication(application);

        if (applicationStateId != null) {

            ApplicationState applicationState =
                    applicationStateRepository.findById(applicationStateId)
                            .orElseThrow(() ->
                                    new RuntimeException("Application state not found"));

            // Verify that the state belongs to this application
            if (!applicationState.getApplication().getId().equals(applicationId)) {
                throw new RuntimeException(
                        "Application state does not belong to this application");
            }

            terminalCommand.setApplicationState(applicationState);
        }

        TerminalCommand savedCommand =
                terminalCommandRepository.save(terminalCommand);

        return terminalCommandMapper.fromTerminalCommand(savedCommand);
    }

    @Override
    public List<TerminalCommandResponse> getAllCommands() {
        return terminalCommandRepository.findAll()
                .stream()
                .map(terminalCommandMapper::fromTerminalCommand)
                .toList();
    }

    @Override
    public List<TerminalCommandResponse> getCommandsByApplication(UUID applicationId) {
        return terminalCommandRepository.findByApplication_Id(applicationId)
                .stream()
                .map(terminalCommandMapper::fromTerminalCommand)
                .toList();
    }

    @Override
    public List<TerminalCommandResponse> getCommandsByState(UUID applicationStateId) {

        return terminalCommandRepository.findByApplicationState_Id(applicationStateId)
                .stream()
                .map(terminalCommandMapper::fromTerminalCommand)
                .toList();
    }

    @Override
    public List<TerminalCommandResponse> getActiveCommands() {

        return terminalCommandRepository.findByActiveTrue()
                .stream()
                .map(terminalCommandMapper::fromTerminalCommand)
                .toList();
    }

    @Override
    public TerminalCommandResponse getCommandById(UUID id) {

        TerminalCommand terminalCommand = terminalCommandRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Terminal command not found with id: " + id));

        return terminalCommandMapper.fromTerminalCommand(terminalCommand);
    }

    @Override
    public TerminalCommandResponse updateCommand(UUID id, TerminalCommandRequest request) {
        return null;
    }

    @Override
    public void deleteCommand(UUID id) {
        TerminalCommand terminalCommand = terminalCommandRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Terminal command not found with id: " + id));

        terminalCommandRepository.delete(terminalCommand);


    }
}


