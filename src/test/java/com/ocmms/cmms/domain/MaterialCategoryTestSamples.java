package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialCategoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MaterialCategory getMaterialCategorySample1() {
        return new MaterialCategory().id(1L).description("description1").type("type1");
    }

    public static MaterialCategory getMaterialCategorySample2() {
        return new MaterialCategory().id(2L).description("description2").type("type2");
    }

    public static MaterialCategory getMaterialCategoryRandomSampleGenerator() {
        return new MaterialCategory()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
