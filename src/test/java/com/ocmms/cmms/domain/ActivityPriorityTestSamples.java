package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ActivityPriorityTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ActivityPriority getActivityPrioritySample1() {
        return new ActivityPriority().id(1L).complete("complete1").description("description1").priority("priority1").schedule("schedule1");
    }

    public static ActivityPriority getActivityPrioritySample2() {
        return new ActivityPriority().id(2L).complete("complete2").description("description2").priority("priority2").schedule("schedule2");
    }

    public static ActivityPriority getActivityPriorityRandomSampleGenerator() {
        return new ActivityPriority()
            .id(longCount.incrementAndGet())
            .complete(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .priority(UUID.randomUUID().toString())
            .schedule(UUID.randomUUID().toString());
    }
}
