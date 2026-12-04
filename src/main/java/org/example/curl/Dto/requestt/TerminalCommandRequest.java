package org.example.curl.Dto.requestt;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TerminalCommandRequest {
    private String command ;
    private String description ;
    private String path ;
    private boolean active ;
}
