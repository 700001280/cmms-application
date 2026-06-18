package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MeasuringTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MeasuringType getMeasuringTypeSample1() {
        return new MeasuringType().id(1L).code("code1").description("description1");
    }

    public static MeasuringType getMeasuringTypeSample2() {
        return new MeasuringType().id(2L).code("code2").description("description2");
    }

    public static MeasuringType getMeasuringTypeRandomSampleGenerator() {
        return new MeasuringType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
