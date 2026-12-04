
package org.example.curl.Dto.requestt;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TerminalInteractionRequest {

    private String action;
    private String input;
}
