package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ScheduleJobTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ScheduleJobType getScheduleJobTypeSample1() {
        return new ScheduleJobType().id(1L).description("description1").type("type1");
    }

    public static ScheduleJobType getScheduleJobTypeSample2() {
        return new ScheduleJobType().id(2L).description("description2").type("type2");
    }

    public static ScheduleJobType getScheduleJobTypeRandomSampleGenerator() {
        return new ScheduleJobType()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString());
    }
}
