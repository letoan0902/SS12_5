package org.example.ss12_5.components;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class MedicalApplicationConfig {
    private final String applicationTitle;
    private final String avatarBasePath;
    private final String hospitalName;
    private final String departmentName;
    private final String hotline;
    private final String serverPort;
    private final String contextPath;

    public MedicalApplicationConfig(
            @Value("${med.app.title}") String applicationTitle,
            @Value("${med.app.avatar-base-path}") String avatarBasePath,
            @Value("${hospital.name}") String hospitalName,
            @Value("${hospital.department}") String departmentName,
            @Value("${hospital.hotline}") String hotline,
            @Value("${server.port}") String serverPort,
            @Value("${server.servlet.context-path}") String contextPath
    ) {
        this.applicationTitle = applicationTitle;
        this.avatarBasePath = avatarBasePath;
        this.hospitalName = hospitalName;
        this.departmentName = departmentName;
        this.hotline = hotline;
        this.serverPort = serverPort;
        this.contextPath = contextPath;
    }

    public String getApplicationUrl() {
        return "http://localhost:" + serverPort + contextPath;
    }
}
