
package com.worksphere.dto;

public class AppInfoResponse {

    private String application;
    private String version;
    private String environment;

    public AppInfoResponse(
            String application,
            String version,
            String environment
    ) {
        this.application = application;
        this.version = version;
        this.environment = environment;
    }

    public String getApplication() {
        return application;
    }

    public String getVersion() {
        return version;
    }

    public String getEnvironment() {
        return environment;
    }
}