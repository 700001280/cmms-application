package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MeasuringPointTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MeasuringPoint getMeasuringPointSample1() {
        return new MeasuringPoint().id(1L).description("description1").location("location1").tag("tag1");
    }

    public static MeasuringPoint getMeasuringPointSample2() {
        return new MeasuringPoint().id(2L).description("description2").location("location2").tag("tag2");
    }

    public static MeasuringPoint getMeasuringPointRandomSampleGenerator() {
        return new MeasuringPoint()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .tag(UUID.randomUUID().toString());
    }
}
