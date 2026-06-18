package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ObjectFailurePartCodeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ObjectFailurePartCode getObjectFailurePartCodeSample1() {
        return new ObjectFailurePartCode()
            .id(1L)
            .codegroup("codegroup1")
            .codeGroupDescription("codeGroupDescription1")
            .partCode("partCode1")
            .partCodeDescription("partCodeDescription1");
    }

    public static ObjectFailurePartCode getObjectFailurePartCodeSample2() {
        return new ObjectFailurePartCode()
            .id(2L)
            .codegroup("codegroup2")
            .codeGroupDescription("codeGroupDescription2")
            .partCode("partCode2")
            .partCodeDescription("partCodeDescription2");
    }

    public static ObjectFailurePartCode getObjectFailurePartCodeRandomSampleGenerator() {
        return new ObjectFailurePartCode()
            .id(longCount.incrementAndGet())
            .codegroup(UUID.randomUUID().toString())
            .codeGroupDescription(UUID.randomUUID().toString())
            .partCode(UUID.randomUUID().toString())
            .partCodeDescription(UUID.randomUUID().toString());
    }
}
