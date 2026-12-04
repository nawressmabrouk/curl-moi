package org.example.curl.mapper;

import org.example.curl.Dto.Response.ApplicationStateResponse;
import org.example.curl.Model.ApplicationState;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class ApplicationStateMapper {

    public ApplicationStateResponse fromApplicationState(ApplicationState state) {
        ApplicationStateResponse response = new ApplicationStateResponse();
        response.setId(state.getId());
        response.setStateKey(state.getStateKey());
        response.setStateValue(state.getStateValue());
        response.setUpdatedAt(state.getUpdatedAt());

        return response;
    }

}
