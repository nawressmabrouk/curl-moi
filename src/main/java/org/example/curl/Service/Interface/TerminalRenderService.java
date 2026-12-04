package org.example.curl.Service.Interface;

import org.example.curl.Model.Application;

public interface TerminalRenderService {
    String renderHome(Application application);

    String renderAbout(Application application);

    String renderCommands(Application application);
    String renderApplications(Application application);
}
