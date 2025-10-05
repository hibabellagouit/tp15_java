package com.example.annotations;

public class AppConfig {

    @ConfigValue(key = "app.name")
    private String appName;

    @ConfigValue(key = "app.version")
    private String appVersion;

    public void afficherConfig() {
        System.out.println("Nom: " + appName + ", Version: " + appVersion);
    }
}
