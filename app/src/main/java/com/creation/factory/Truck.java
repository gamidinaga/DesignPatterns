package com.creation.factory;

public class Truck implements Transport {
    @Override
    public String delivery() {
        return "Delivered by Truck";
    }
}
