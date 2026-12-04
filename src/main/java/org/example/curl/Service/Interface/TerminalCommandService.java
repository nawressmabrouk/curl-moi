package org.example.curl.Service.Interface;

import org.example.curl.Dto.Response.TerminalCommandResponse;
import org.example.curl.Dto.requestt.TerminalCommandRequest;

import java.util.List;
import java.util.UUID;

public interface TerminalCommandService {

    TerminalCommandResponse createCommand(
            TerminalCommandRequest request,
            UUID applicationId,
            UUID applicationStateId
    );

    List<TerminalCommandResponse> getAllCommands();

    List<TerminalCommandResponse> getCommandsByApplication(UUID applicationId);

    List<TerminalCommandResponse> getCommandsByState(UUID applicationStateId);

    List<TerminalCommandResponse> getActiveCommands();

    TerminalCommandResponse getCommandById(UUID id);

    TerminalCommandResponse updateCommand(UUID id, TerminalCommandRequest request);

    void deleteCommand(UUID id);
}