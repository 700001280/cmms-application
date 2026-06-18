package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PermitSafetyCheckTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static PermitSafetyCheck getPermitSafetyCheckSample1() {
        return new PermitSafetyCheck().id(1L).description("description1").memo("memo1").result("result1").title("title1");
    }

    public static PermitSafetyCheck getPermitSafetyCheckSample2() {
        return new PermitSafetyCheck().id(2L).description("description2").memo("memo2").result("result2").title("title2");
    }

    public static PermitSafetyCheck getPermitSafetyCheckRandomSampleGenerator() {
        return new PermitSafetyCheck()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .result(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString());
    }
}
