package com.creation.abst;

public class AzureComputeService implements ComputeService{
    @Override
    public String startService() {
        return "Started Tomcat Instance in Azure";
    }

    @Override
    public String stopService() {
        return "Stopped Tomcat Instance in Azure";
    }
}
