package org.example.curl.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class TerminalCommand {
@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
private String command ;
private String description ;
private String path ;
private boolean active ;
    @ManyToOne
    @JoinColumn(name = "application_state_id")
    @JsonIgnore
    private ApplicationState applicationState;

    @ManyToOne
    @JoinColumn(name = "application_id")
    @JsonIgnore
    private Application application ;


    @OneToMany(cascade = CascadeType.ALL , mappedBy = "terminalCommand")
    private List<TerminalInteraction> terminalInteractions ;



}
