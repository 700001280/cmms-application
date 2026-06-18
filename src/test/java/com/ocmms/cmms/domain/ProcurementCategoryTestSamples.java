package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcurementCategoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ProcurementCategory getProcurementCategorySample1() {
        return new ProcurementCategory().id(1L).code("code1").description("description1");
    }

    public static ProcurementCategory getProcurementCategorySample2() {
        return new ProcurementCategory().id(2L).code("code2").description("description2");
    }

    public static ProcurementCategory getProcurementCategoryRandomSampleGenerator() {
        return new ProcurementCategory()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
