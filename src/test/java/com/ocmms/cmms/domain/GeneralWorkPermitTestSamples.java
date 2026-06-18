package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class GeneralWorkPermitTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static GeneralWorkPermit getGeneralWorkPermitSample1() {
        return new GeneralWorkPermit().id(1L).code("code1").description("description1").memo("memo1");
    }

    public static GeneralWorkPermit getGeneralWorkPermitSample2() {
        return new GeneralWorkPermit().id(2L).code("code2").description("description2").memo("memo2");
    }

    public static GeneralWorkPermit getGeneralWorkPermitRandomSampleGenerator() {
        return new GeneralWorkPermit()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}
