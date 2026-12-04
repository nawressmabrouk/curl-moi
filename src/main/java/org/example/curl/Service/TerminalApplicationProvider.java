package org.example.curl.Service;

import lombok.RequiredArgsConstructor;
import org.example.curl.Model.Application;
import org.example.curl.Model.TerminalCommand;
import org.example.curl.repository.ApplicationRepository;
import org.example.curl.repository.TerminalCommandRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Makes sure the application shown by the text pages (/, /about, /commands,
 * /applications) and its commands exist in the database. Runs at startup and
 * again before each text page, so the root always answers with text, even on
 * a fresh database or after the application was deleted through the API.
 */
@Service
@RequiredArgsConstructor
public class TerminalApplicationProvider implements CommandLineRunner {

    public static final String APP_NAME = "curl-moi ça";

    private static final String APP_DESCRIPTION =
            "Une application pensée pour le terminal : chaque page renvoie du texte\n"
            + "brut, lisible directement avec curl, sans navigateur.";

    private record DefaultCommand(String command, String path, String description) {}

    private static final List<DefaultCommand> DEFAULT_COMMANDS = List.of(
            new DefaultCommand("home", "/", "Page d'accueil"),
            new DefaultCommand("about", "/about", "Présentation de l'application"),
            new DefaultCommand("commands", "/commands", "Liste détaillée des commandes"),
            new DefaultCommand("applications", "/applications", "Informations sur l'application")
    );

    private final ApplicationRepository applicationRepository;
    private final TerminalCommandRepository terminalCommandRepository;

    @Override
    public void run(String... args) {
        get();
    }

    public synchronized Application get() {
        Application application = applicationRepository
                .findFirstByNameOrderByCreatedAtAsc(APP_NAME)
                .orElseGet(() -> applicationRepository.save(Application.builder()
                        .name(APP_NAME)
                        .description(APP_DESCRIPTION)
                        .createdAt(LocalDateTime.now())
                        .build()));

        Set<String> existingPaths = terminalCommandRepository
                .findByApplication_Id(application.getId())
                .stream()
                .map(TerminalCommand::getPath)
                .collect(Collectors.toSet());

        for (DefaultCommand defaultCommand : DEFAULT_COMMANDS) {
            if (!existingPaths.contains(defaultCommand.path())) {
                TerminalCommand command = new TerminalCommand();
                command.setCommand(defaultCommand.command());
                command.setPath(defaultCommand.path());
                command.setDescription(defaultCommand.description());
                command.setActive(true);
                command.setApplication(application);
                terminalCommandRepository.save(command);
            }
        }

        return application;
    }
}
