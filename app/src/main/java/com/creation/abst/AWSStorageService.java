package com.creation.abst;

public class AWSStorageService implements StorageService{
    @Override
    public String uplodFile() {
        return "File Uploaded in AWS Storage S3";
    }

    @Override
    public String deleteFile() {
        return "File Deleted from AWS Storage S3";
    }
}
