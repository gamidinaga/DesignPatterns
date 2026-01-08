package com.creation.abst;

public class AzureCloudFactory implements CloudServiceFactory{
    @Override
    public StorageService createStorageObj() {
        return new AWSStorageService();
    }

    @Override
    public ComputeService createComputeObj() {
        return new AWSComputeService();
    }
}
