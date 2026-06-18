package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class KeyPerformanceDefineDetailTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static KeyPerformanceDefineDetail getKeyPerformanceDefineDetailSample1() {
        return new KeyPerformanceDefineDetail().id(1L).performance("performance1").rate("rate1").score(1);
    }

    public static KeyPerformanceDefineDetail getKeyPerformanceDefineDetailSample2() {
        return new KeyPerformanceDefineDetail().id(2L).performance("performance2").rate("rate2").score(2);
    }

    public static KeyPerformanceDefineDetail getKeyPerformanceDefineDetailRandomSampleGenerator() {
        return new KeyPerformanceDefineDetail()
            .id(longCount.incrementAndGet())
            .performance(UUID.randomUUID().toString())
            .rate(UUID.randomUUID().toString())
            .score(intCount.incrementAndGet());
    }
}
