package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CalculationMethodTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static CalculationMethod getCalculationMethodSample1() {
        return new CalculationMethod().id(1L).code("code1").description("description1").memo("memo1");
    }

    public static CalculationMethod getCalculationMethodSample2() {
        return new CalculationMethod().id(2L).code("code2").description("description2").memo("memo2");
    }

    public static CalculationMethod getCalculationMethodRandomSampleGenerator() {
        return new CalculationMethod()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}
