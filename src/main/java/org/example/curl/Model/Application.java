    package org.example.curl.Model;

    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Builder;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.time.LocalDateTime;
    import java.util.List;
    import java.util.UUID;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Entity
    @Builder
    public class Application {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id ;
        private String name ;
        private String description ;
        private LocalDateTime createdAt ;
        @OneToMany(cascade = CascadeType.ALL , mappedBy = "application")

        private List<TerminalCommand> terminalCommands ;
        @OneToMany(cascade = CascadeType.ALL , mappedBy = "application")
        private List<ApplicationState> applicationStates ;
        @OneToMany(cascade = CascadeType.ALL , mappedBy = "application")
        private  List<TerminalInteraction> terminalInteractions ;

    }
