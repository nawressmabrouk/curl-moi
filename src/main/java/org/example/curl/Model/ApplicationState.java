package org.example.curl.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
public class ApplicationState {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
    private String stateKey ;
    private String stateValue ;
    private LocalDateTime updatedAt ;
    @OneToMany(cascade = CascadeType.ALL , mappedBy = "applicationState")
    List<TerminalCommand> terminalCommands ;
    @ManyToOne
    @JoinColumn(name = "application_id")
    @JsonIgnore
    private Application application ;

}
