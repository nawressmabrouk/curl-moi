package org.example.curl.Service.Interface;

import org.example.curl.Dto.Response.ApplicationResponse;
import org.example.curl.Dto.requestt.ApplicationRequest;
import org.example.curl.Model.Application;

import java.util.List;
import java.util.UUID;

public interface ApplicationService {


    ApplicationResponse createApplication(ApplicationRequest application);


    List<ApplicationResponse> getAllApplications();


    ApplicationResponse getApplicationById(UUID id);


    ApplicationResponse getApplicationByName(String name);


    ApplicationResponse updateApplication(UUID id, ApplicationRequest application);


    void deleteApplication(UUID id);
}
