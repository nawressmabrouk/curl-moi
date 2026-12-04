package org.example.curl.Service;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.ApplicationResponse;
import org.example.curl.Dto.Response.ApplicationStateResponse;
import org.example.curl.Dto.requestt.ApplicationRequest;
import org.example.curl.Dto.requestt.ApplicationStateRequest;
import org.example.curl.Model.Application;
import org.example.curl.Model.ApplicationState;
import org.example.curl.Service.Interface.ApplicationService;
import org.example.curl.Service.Interface.ApplicationStateService;
import org.example.curl.mapper.ApplicationStateMapper;
import org.example.curl.repository.ApplicationRepository;
import org.example.curl.repository.ApplicationStateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class ApplicationStateServiceServiceImpl implements ApplicationStateService {
private final ApplicationStateRepository applicationStateRepository ;
private final ApplicationStateMapper applicationStateMapper ;
private final ApplicationRepository applicationRepository ;
    @Override
    public ApplicationStateResponse createState(ApplicationStateRequest state , UUID applicationId ) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        ApplicationState applicationState = new ApplicationState();

        applicationState.setStateKey(state.getStateKey());
        applicationState.setStateValue(state.getStateValue());
        applicationState.setUpdatedAt(LocalDateTime.now());


        applicationState.setApplication(application);

        ApplicationState savedState = applicationStateRepository.save(applicationState);

        return applicationStateMapper.fromApplicationState(savedState);
    }

    @Override
    public List<ApplicationStateResponse> getAllStates() {
        return applicationStateRepository.findAll()
                .stream()
                .map(applicationStateMapper::fromApplicationState)
                .toList();
    }

    @Override
    public ApplicationStateResponse getStateById(UUID id) {
        ApplicationState applicationState = applicationStateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application state not found with id: " + id));

        return applicationStateMapper.fromApplicationState(applicationState);
    }

    @Override
    public ApplicationStateResponse getStateByKey(String stateKey) {
        ApplicationState applicationState = applicationStateRepository.findByStateKey(stateKey) ;



        return applicationStateMapper.fromApplicationState(applicationState);
    }

    @Override
    public ApplicationStateResponse updateState(UUID id, ApplicationState state) {
        return null;
    }

    @Override
    public void deleteState(UUID id) {
        ApplicationState applicationState = applicationStateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application state not found with id: " + id));

        applicationStateRepository.delete(applicationState);
    }
}
