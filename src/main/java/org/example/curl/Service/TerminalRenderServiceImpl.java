
package org.example.curl.Service;

import lombok.RequiredArgsConstructor;
import org.example.curl.Model.Application;
import org.example.curl.Model.TerminalCommand;
import org.example.curl.Service.Interface.TerminalRenderService;
import org.example.curl.repository.TerminalCommandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TerminalRenderServiceImpl implements TerminalRenderService {

    private final TerminalCommandRepository terminalCommandRepository;

    private static final int WIDTH = 80;

    private String line() {
        return "=".repeat(WIDTH) + "\n";
    }

    private String center(String text) {
        if (text == null) {
            text = "";
        }

        if (text.length() > WIDTH) {
            text = text.substring(0, WIDTH);
        }

        int left = (WIDTH - text.length()) / 2;
        return " ".repeat(left) + text + "\n";
    }

    @Override
    public String renderHome(Application application) {

        StringBuilder output = new StringBuilder();

        output.append(line());
        output.append(center(application.getName()));
        output.append(line());

        output.append("\n");
        output.append("Bienvenue sur ")
                .append(application.getName())
                .append(" !\n\n");

        output.append(application.getDescription())
                .append("\n\n");

        output.append("COMMANDES DISPONIBLES\n");
        output.append(line());

        List<TerminalCommand> commands =
                terminalCommandRepository.findByApplication_IdOrderByPathAsc(application.getId());

        for (TerminalCommand command : commands) {
            if (command.isActive()) {
                output.append(String.format(
                        "  %-18s %-55s%n",
                        command.getPath(),
                        command.getDescription()
                ));
            }
        }

        output.append("\n");
        output.append(line());

        return output.toString();
    }

    @Override
    public String renderAbout(Application application) {

        StringBuilder output = new StringBuilder();

        output.append(line());
        output.append(center("ABOUT"));
        output.append(line());

        output.append("\n");
        output.append("APPLICATION : ")
                .append(application.getName())
                .append("\n\n");

        output.append(application.getDescription())
                .append("\n\n");

        output.append(line());

        return output.toString();
    }

    @Override
    public String renderCommands(Application application) {

        StringBuilder output = new StringBuilder();

        output.append(line());
        output.append(center("AVAILABLE COMMANDS"));
        output.append(line());

        List<TerminalCommand> commands =
                terminalCommandRepository.findByApplication_IdOrderByPathAsc(application.getId());

        for (TerminalCommand command : commands) {

            if (command.isActive()) {
                output.append("\n");
                output.append("Command : ")
                        .append(command.getCommand())
                        .append("\n");

                output.append("Path    : ")
                        .append(command.getPath())
                        .append("\n");

                output.append("Description : ")
                        .append(command.getDescription())
                        .append("\n");
            }
        }

        output.append("\n");
        output.append(line());

        return output.toString();
    }

    @Override
    public String renderApplications(Application application) {

        StringBuilder output = new StringBuilder();

        output.append(line());
        output.append(center("APPLICATION INFORMATION"));
        output.append(line());

        output.append("\n");

        output.append("APPLICATION NAME : ")
                .append(application.getName())
                .append("\n\n");

        output.append("DESCRIPTION : \n");

        output.append(application.getDescription())
                .append("\n\n");

        output.append("APPLICATION ID : ")
                .append(application.getId())
                .append("\n\n");

        output.append("STATUS : ACTIVE\n\n");

        output.append(line());

        output.append("\n");
        output.append("Available actions:\n");
        output.append("  /about       - Application information\n");
        output.append("  /commands    - Display available commands\n");
        output.append("  /applications - Display applications information\n");

        output.append("\n");
        output.append(line());

        return output.toString();
    }
}
