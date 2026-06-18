package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class KeyPerformanceClassTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static KeyPerformanceClass getKeyPerformanceClassSample1() {
        return new KeyPerformanceClass().id(1L).code("code1").description("description1").memo("memo1");
    }

    public static KeyPerformanceClass getKeyPerformanceClassSample2() {
        return new KeyPerformanceClass().id(2L).code("code2").description("description2").memo("memo2");
    }

    public static KeyPerformanceClass getKeyPerformanceClassRandomSampleGenerator() {
        return new KeyPerformanceClass()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}
