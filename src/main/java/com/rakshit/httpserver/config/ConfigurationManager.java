package com.rakshit.httpserver.config;

public class ConfigurationManager {

    private static ConfigurationManager myConfigurationManager;

    private ConfigurationManager() {
    }

    public static ConfigurationManager getInstance(){
        if(myConfigurationManager == null)
            myConfigurationManager = new ConfigurationManager();

        return myConfigurationManager;
    }

    /* Used to load config file by path*/
    public void loadConfigurationFile(String filePath){

    }
}
