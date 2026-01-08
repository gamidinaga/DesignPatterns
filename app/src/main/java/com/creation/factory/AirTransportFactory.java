package com.creation.factory;

public class AirTransportFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Airoplane();
    }
}
