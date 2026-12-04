package org.example.curl.Dto.requestt;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.curl.Model.Application;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStateRequest {
    private String stateKey ;
    private String stateValue ;
    private LocalDateTime updatedAt ;
    private Application application ;
}
