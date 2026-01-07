package org.main;

import com.creation.patterns.SingletonPattern;
import org.junit.jupiter.api.*;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SingletonTest {

    // Branch A: constructor normal init
    // Branch C + E: first call enters synchronized block and creates instance
    @Test
    @Order(1)
    @DisplayName("First getInstance call should initialize singleton")
    void testFirstInitialization() {
        SingletonPattern instance = SingletonPattern.getInstance();
        assertNotNull(instance);
    }

    // Branch B: constructor throws exception when reflection tries to create new instance
    @Test
    @Order(2)
    @DisplayName("Reflection should not break singleton")
    void testReflectionNotAllowed() throws Exception {
        SingletonPattern obj1 = SingletonPattern.getInstance();

        Constructor<SingletonPattern> cons = SingletonPattern.class.getDeclaredConstructor();
        cons.setAccessible(true);

        InvocationTargetException ite = assertThrows(InvocationTargetException.class,
                cons::newInstance,
                "Reflection must not be allowed to create new instance");

        Throwable th = ite.getCause();
        assertInstanceOf(RuntimeException.class, th, "Cause must be RuntimeException");
        assertEquals("Reflection is not allowed", th.getMessage());

        SingletonPattern obj2 = SingletonPattern.getInstance();
        assertSame(obj1, obj2);
    }

    // Branch D: outer if false (skip synchronized block)
    @Test
    @Order(3)
    @DisplayName("Subsequent getInstance calls should skip synchronized block")
    void testAlreadyInitializedBranch() {
        SingletonPattern first = SingletonPattern.getInstance();
        SingletonPattern second = SingletonPattern.getInstance();
        assertSame(first, second);
    }

    // Branch F: inner if false (skip creation inside synchronized block)
    @Test
    @Order(4)
    @DisplayName("Concurrent threads should trigger inner false branch")
    void testConcurrentInnerFalseBranch() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);

        Callable<SingletonPattern> task = () -> {
            latch.await(); // force both threads to enter together
            return SingletonPattern.getInstance();
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);
        Future<SingletonPattern> f1 = executor.submit(task);
        Future<SingletonPattern> f2 = executor.submit(task);

        latch.countDown(); // release both threads

        SingletonPattern s1 = f1.get();
        SingletonPattern s2 = f2.get();

        assertSame(s1, s2);

        executor.shutdown();
    }

    @Test
    @Order(5)
    @DisplayName("Cloning should throw CloneNotSupportedException")
    void testCloneNotSupported() {
        SingletonPattern obj1 = SingletonPattern.getInstance();
        assertThrows(CloneNotSupportedException.class, obj1::clone);
    }

    @Test
    @Order(6)
    @DisplayName("Serialization should preserve singleton instance")
    void testSerialization() throws Exception {
        SingletonPattern obj1 = SingletonPattern.getInstance();

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Serialize.obj"));
        oos.writeObject(obj1);
        oos.close();

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Serialize.obj"));
        SingletonPattern obj2 = (SingletonPattern) ois.readObject();
        ois.close();

        assertSame(obj1, obj2);
    }
}