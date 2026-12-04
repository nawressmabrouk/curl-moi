package org.example.curl.Service;

import lombok.RequiredArgsConstructor;
import org.example.curl.Dto.Response.ApplicationResponse;
import org.example.curl.Dto.requestt.ApplicationRequest;
import org.example.curl.Model.Application;
import org.example.curl.Service.Interface.ApplicationService;
import org.example.curl.mapper.ApplicationMappeer;
import org.example.curl.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final ApplicationMappeer applicationMappeer ;

    @Override
    public ApplicationResponse createApplication(ApplicationRequest application) {
        Application newApplication = Application.builder()
                .name(application.getName())
                .description(application.getDescription())
                .createdAt(LocalDateTime.now())
                .build();

        Application savedApplication =
                applicationRepository.save(newApplication);
        return applicationMappeer.fromApplication(savedApplication) ;
    }

    @Override
    public List<ApplicationResponse> getAllApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(applicationMappeer ::fromApplication)
                .toList();
    }

    @Override
    public ApplicationResponse getApplicationById(UUID id) {

        Application application = applicationRepository.findById(id).orElseThrow(() -> new RuntimeException("Application not found with id: ")) ;

        return applicationMappeer.fromApplication(application);


    }

    @Override
    public ApplicationResponse getApplicationByName(String name) {
        Application application = applicationRepository.findByName(name)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with name: " + name));

        return applicationMappeer.fromApplication(application);
    }

    @Override
    public ApplicationResponse updateApplication(UUID id, ApplicationRequest application) {
        return null;
    }

    @Override
    public void deleteApplication(UUID id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with id: " + id));

        applicationRepository.delete(application);
    }
}
