package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ActivityCategoryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ActivityCategory getActivityCategorySample1() {
        return new ActivityCategory().id(1L).code("code1").description("description1");
    }

    public static ActivityCategory getActivityCategorySample2() {
        return new ActivityCategory().id(2L).code("code2").description("description2");
    }

    public static ActivityCategory getActivityCategoryRandomSampleGenerator() {
        return new ActivityCategory()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
