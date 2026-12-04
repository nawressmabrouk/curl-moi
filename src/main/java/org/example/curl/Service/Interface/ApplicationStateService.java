package org.example.curl.Service.Interface;

import org.example.curl.Dto.Response.ApplicationStateResponse;
import org.example.curl.Dto.requestt.ApplicationStateRequest;
import org.example.curl.Model.ApplicationState;

import java.util.List;
import java.util.UUID;

public interface ApplicationStateService {

    // Ajouter un état
    ApplicationStateResponse createState(ApplicationStateRequest state , UUID applicationId);

    // Récupérer tous les états
    List<ApplicationStateResponse> getAllStates();

    // Récupérer un état par son ID
    ApplicationStateResponse getStateById(UUID id );

    // Récupérer un état par sa clé
    ApplicationStateResponse getStateByKey(String stateKey);

    // Modifier un état
    ApplicationStateResponse updateState(UUID id, ApplicationState state );

    // Supprimer un état
    void deleteState(UUID id);
}