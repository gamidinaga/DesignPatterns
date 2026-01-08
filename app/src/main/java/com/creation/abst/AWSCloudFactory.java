package com.creation.abst;

public class AWSCloudFactory implements CloudServiceFactory{
    @Override
    public StorageService createStorageObj() {
        return new AWSStorageService();
    }

    @Override
    public ComputeService createComputeObj() {
        return new AWSComputeService();
    }
}
