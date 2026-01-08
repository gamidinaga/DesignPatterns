package com.creation.abst;

public interface CloudServiceFactory {
    StorageService createStorageObj();
    ComputeService createComputeObj();
}
