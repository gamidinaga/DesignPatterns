package com.creation.abst;

public class AzureStorageService implements StorageService{
    @Override
    public String uplodFile() {
        return "File Uploaded in Azure";
    }

    @Override
    public String deleteFile() {
        return "File Deleted from Azure";
    }
}
