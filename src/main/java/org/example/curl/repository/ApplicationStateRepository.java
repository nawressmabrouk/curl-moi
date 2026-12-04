package org.example.curl.repository;

import org.example.curl.Model.ApplicationState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApplicationStateRepository extends JpaRepository<ApplicationState , UUID> {
ApplicationState findByStateKey(String stateKey) ;

}
