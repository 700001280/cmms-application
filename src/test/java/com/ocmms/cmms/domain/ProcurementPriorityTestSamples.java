package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ProcurementPriorityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ProcurementPriority getProcurementPrioritySample1() {
        return new ProcurementPriority().id(1L).description("description1").type("type1");
    }

    public static ProcurementPriority getProcurementPrioritySample2() {
        return new ProcurementPriority().id(2L).description("description2").type("type2");
    }

    public static ProcurementPriority getProcurementPriorityRandomSampleGenerator() {
        return new ProcurementPriority()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
