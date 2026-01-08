package com.creation.abst;

public class GoogleCloudFactory implements CloudServiceFactory{
    @Override
    public StorageService createStorageObj() {
        return new GoogleStorageService();
    }

    @Override
    public ComputeService createComputeObj() {
        return new GoogleComputeService();
    }
}
