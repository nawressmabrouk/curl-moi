package org.example.curl.mapper;

import org.example.curl.Dto.Response.TerminalCommandResponse;
import org.example.curl.Model.TerminalCommand;
import org.springframework.stereotype.Component;

@Component
public class TerminalCommandMapper {
    public TerminalCommandResponse fromTerminalCommand(TerminalCommand terminalCommand){

        TerminalCommandResponse terminalCommandResponse = new TerminalCommandResponse() ;
        terminalCommandResponse.setId(terminalCommand.getId());
        terminalCommandResponse.setCommand(terminalCommand.getCommand());
        terminalCommandResponse.setActive(terminalCommand.isActive());
        terminalCommandResponse.setDescription(terminalCommand.getDescription());
        terminalCommandResponse.setPath(terminalCommand.getPath());
        return  terminalCommandResponse ;




    }

}
