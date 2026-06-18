package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ShiftPlanTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ShiftPlan getShiftPlanSample1() {
        return new ShiftPlan().id(1L).code("code1").description("description1");
    }

    public static ShiftPlan getShiftPlanSample2() {
        return new ShiftPlan().id(2L).code("code2").description("description2");
    }

    public static ShiftPlan getShiftPlanRandomSampleGenerator() {
        return new ShiftPlan().id(longCount.incrementAndGet()).code(UUID.randomUUID().toString()).description(UUID.randomUUID().toString());
    }
}
