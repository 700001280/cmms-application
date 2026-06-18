package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialOutstockTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MaterialOutstockType getMaterialOutstockTypeSample1() {
        return new MaterialOutstockType().id(1L).description("description1").type("type1");
    }

    public static MaterialOutstockType getMaterialOutstockTypeSample2() {
        return new MaterialOutstockType().id(2L).description("description2").type("type2");
    }

    public static MaterialOutstockType getMaterialOutstockTypeRandomSampleGenerator() {
        return new MaterialOutstockType()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
