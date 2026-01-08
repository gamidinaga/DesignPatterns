package com.creation.abst;

public class GoogleStorageService implements StorageService{
    @Override
    public String uplodFile() {
        return "File Uploaded in Google";
    }

    @Override
    public String deleteFile() {
        return "File Deleted from Google";
    }
}
