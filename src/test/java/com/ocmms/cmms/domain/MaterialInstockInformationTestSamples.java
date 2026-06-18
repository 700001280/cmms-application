package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialInstockInformationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MaterialInstockInformation getMaterialInstockInformationSample1() {
        return new MaterialInstockInformation().id(1L).goodReceiveNumber("goodReceiveNumber1").memo("memo1");
    }

    public static MaterialInstockInformation getMaterialInstockInformationSample2() {
        return new MaterialInstockInformation().id(2L).goodReceiveNumber("goodReceiveNumber2").memo("memo2");
    }

    public static MaterialInstockInformation getMaterialInstockInformationRandomSampleGenerator() {
        return new MaterialInstockInformation()
            .id(longCount.incrementAndGet())
            .goodReceiveNumber(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString());
    }
}
