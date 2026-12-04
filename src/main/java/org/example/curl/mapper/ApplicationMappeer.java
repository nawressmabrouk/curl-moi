package org.example.curl.mapper;

import org.example.curl.Dto.Response.ApplicationResponse;
import org.example.curl.Model.Application;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class ApplicationMappeer {
public ApplicationResponse fromApplication (Application application){
    ApplicationResponse response = new ApplicationResponse();
    response.setId(application.getId());
    response.setName(application.getName());
    response.setDescription(application.getDescription());
    response.setCreatedAt(application.getCreatedAt());
   return  response ;

}

}
