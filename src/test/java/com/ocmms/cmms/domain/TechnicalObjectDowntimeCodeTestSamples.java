package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TechnicalObjectDowntimeCodeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static TechnicalObjectDowntimeCode getTechnicalObjectDowntimeCodeSample1() {
        return new TechnicalObjectDowntimeCode()
            .id(1L)
            .category("category1")
            .code("code1")
            .description("description1")
            .localDescription("localDescription1")
            .memo("memo1")
            .station("station1")
            .type("type1");
    }

    public static TechnicalObjectDowntimeCode getTechnicalObjectDowntimeCodeSample2() {
        return new TechnicalObjectDowntimeCode()
            .id(2L)
            .category("category2")
            .code("code2")
            .description("description2")
            .localDescription("localDescription2")
            .memo("memo2")
            .station("station2")
            .type("type2");
    }

    public static TechnicalObjectDowntimeCode getTechnicalObjectDowntimeCodeRandomSampleGenerator() {
        return new TechnicalObjectDowntimeCode()
            .id(longCount.incrementAndGet())
            .category(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .localDescription(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .station(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
