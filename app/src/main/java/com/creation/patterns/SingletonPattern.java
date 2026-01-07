package com.creation.patterns;

// Singleton design pattern aim is to create only one object/instance in any case for class
// it will make sure against
// multithread race conditions
// Reflection throwing exception in private constructor
// cloning by overriding the clone method and throw exception
// Serialization by overriding readResolve() and return same created.
// we have eagar Initialize and lazy Initialize
import java.io.Serializable;

public class SingletonPattern implements Serializable, Cloneable {
      private static volatile SingletonPattern  singleObj;

       private SingletonPattern(){
           if (singleObj!= null){
               throw new RuntimeException("Reflection is not allowed");
           }
       }

       //Double-checking the instance variable null to avoid Multiple threads creating multiple objs.
       public static SingletonPattern getInstance(){
            if (singleObj==null){
                synchronized (SingletonPattern.class){
                    if(singleObj==null){
                        try {
                            // artificial delay for testing branch coverage
                            Thread.sleep(50);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        singleObj=new SingletonPattern();
                    }
                }
            }
            return singleObj;
       }

       //avoid through cloning
          @Override
          public Object clone() throws CloneNotSupportedException {
              throw new CloneNotSupportedException("Clone is not supported");
          }
       //avoid using Serialization
          protected Object readResolve(){
              return singleObj;
          }

}
