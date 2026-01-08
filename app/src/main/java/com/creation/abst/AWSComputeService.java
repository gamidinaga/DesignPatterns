package com.creation.abst;

public class AWSComputeService implements ComputeService{
    @Override
    public String startService() {
        return "Started Tomcat Instance in AWS";
    }

    @Override
    public String stopService() {
        return "Stopped Tomcat Instance in AWS";
    }
}
