package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DepreciationTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static DepreciationType getDepreciationTypeSample1() {
        return new DepreciationType().id(1L).code("code1").description("description1");
    }

    public static DepreciationType getDepreciationTypeSample2() {
        return new DepreciationType().id(2L).code("code2").description("description2");
    }

    public static DepreciationType getDepreciationTypeRandomSampleGenerator() {
        return new DepreciationType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
