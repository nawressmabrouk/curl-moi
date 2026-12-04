package org.example.curl.repository;

import org.example.curl.Model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ApplicationRepository extends JpaRepository<Application , UUID> {
    Optional<Application> findByName(String name);

    Optional<Application> findFirstByNameOrderByCreatedAtAsc(String name);

}
