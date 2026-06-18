package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TechnicalObjectTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static TechnicalObjectType getTechnicalObjectTypeSample1() {
        return new TechnicalObjectType().id(1L).code("code1").description("description1");
    }

    public static TechnicalObjectType getTechnicalObjectTypeSample2() {
        return new TechnicalObjectType().id(2L).code("code2").description("description2");
    }

    public static TechnicalObjectType getTechnicalObjectTypeRandomSampleGenerator() {
        return new TechnicalObjectType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
