package com.creation.abst;

public class GoogleComputeService implements ComputeService{
    @Override
    public String startService() {
        return "Started Tomcat Instance in Google";
    }

    @Override
    public String stopService() {
        return "Stopped Tomcat Instance in Google";
    }
}
