package com.creation.factory;

public class Ship implements Transport {
    @Override
    public String delivery() {
        return "Delivered by Ship";
    }
}
