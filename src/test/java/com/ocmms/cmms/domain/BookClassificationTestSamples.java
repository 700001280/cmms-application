package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class BookClassificationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static BookClassification getBookClassificationSample1() {
        return new BookClassification().id(1L).code("code1").description("description1");
    }

    public static BookClassification getBookClassificationSample2() {
        return new BookClassification().id(2L).code("code2").description("description2");
    }

    public static BookClassification getBookClassificationRandomSampleGenerator() {
        return new BookClassification()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
