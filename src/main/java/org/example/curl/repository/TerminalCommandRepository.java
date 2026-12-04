package org.example.curl.repository;

import org.example.curl.Model.TerminalCommand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TerminalCommandRepository extends JpaRepository<TerminalCommand , UUID> {
List<TerminalCommand>findByApplication_Id(UUID applicationId);

List<TerminalCommand> findByApplication_IdOrderByPathAsc(UUID applicationId);

List<TerminalCommand> findByApplicationState_Id(UUID applicationStateId);

    List<TerminalCommand> findByActiveTrue();
}
