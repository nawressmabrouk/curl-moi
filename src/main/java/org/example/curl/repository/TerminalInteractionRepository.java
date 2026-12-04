package org.example.curl.repository;

import org.example.curl.Model.TerminalInteraction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TerminalInteractionRepository extends JpaRepository<TerminalInteraction , UUID> {

    List<TerminalInteraction> findByApplication_Id(UUID applicationId);

    List<TerminalInteraction> findByTerminalCommand_Id(UUID terminalCommandId);
}
