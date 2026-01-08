package org.main;

import com.creation.factory.RoadTransportFactory;
import com.creation.factory.Ship;
import com.creation.single.factory.method.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FactoryMethodTest {
    private TransportFactory road;
    private TransportFactory air;
    private TransportFactory sea;


    @BeforeEach
     void setup(){
       road=new RoadTransportFactory();
       air=new com.creation.factory.AirTransportFactory();
       sea=new com.creation.factory.SeaTransportFactory();
     }

     @AfterEach
     void cleanUp(){
         road=null;
         air=null;
         sea=null;
     }

    @Test
    @Order(1)
    @DisplayName("TruckInstanceCheck")
    void getTruckInstance(){
        com.creation.factory.Transport t= road.createTransport();
        assertTrue(t instanceof Truck, "Expected a Road instance");
    }
    @Test
    @Order(2)
    @DisplayName("ShipInstanceCheck")
     void getShipInstance(){
        com.creation.factory.Transport t=sea.createTransport();
        assertTrue(t instanceof Ship, "Expected a Ship instance");
     }

    @Test
    @Order(3)
    @DisplayName("ShipInstanceCheck")
     void getAirInstance(){
        com.creation.factory.Transport t=air.createTransport();
        assertTrue(t instanceof com.creation.factory.Airoplane, "Expected a Air instance");
     }
     @Test
     @Order(4)
     @DisplayName("Delivering by Truck")
     void getRoadDelivery(){
        com.creation.factory.Transport t=road.createTransport();
        assertEquals("Delivered by Truck", t.delivery());
     }
    @Test
    @Order(5)
    @DisplayName("Delivering by Ship")
    void getShipDelivery(){
        com.creation.factory.Transport t=sea.createTransport();
        assertEquals("Delivered by Ship", t.delivery());
    }
    @Test
    @Order(6)
    @DisplayName("Delivering by Air")
    void getAirDelivery(){
        com.creation.factory.Transport t=air.createTransport();
        assertEquals("Delivered by Airplane", t.delivery());
    }

        @Test
        @Order(7)
        @DisplayName("Check Polymorphism")
        void testPolymorphicBehavior() {
           com.creation.factory.Transport r=road.createTransport();
           com.creation.factory.Transport a=air.createTransport();
           com.creation.factory.Transport s=sea.createTransport();

            // All are treated as Transport (polymorphism)
            assertTrue(r instanceof com.creation.factory.Transport);
            assertTrue(a instanceof com.creation.factory.Transport);
            assertTrue(s instanceof com.creation.factory.Transport);
        }
    }

