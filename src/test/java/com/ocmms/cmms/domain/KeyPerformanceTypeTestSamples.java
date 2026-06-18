package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class KeyPerformanceTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static KeyPerformanceType getKeyPerformanceTypeSample1() {
        return new KeyPerformanceType().id(1L).code("code1").description("description1").memo("memo1");
    }

    public static KeyPerformanceType getKeyPerformanceTypeSample2() {
        return new KeyPerformanceType().id(2L).code("code2").description("description2").memo("memo2");
    }

    public static KeyPerformanceType getKeyPerformanceTypeRandomSampleGenerator() {
        return new KeyPerformanceType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}
