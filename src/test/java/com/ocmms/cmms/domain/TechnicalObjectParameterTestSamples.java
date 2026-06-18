package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TechnicalObjectParameterTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static TechnicalObjectParameter getTechnicalObjectParameterSample1() {
        return new TechnicalObjectParameter().id(1L).parameterName("parameterName1").parameterValue("parameterValue1");
    }

    public static TechnicalObjectParameter getTechnicalObjectParameterSample2() {
        return new TechnicalObjectParameter().id(2L).parameterName("parameterName2").parameterValue("parameterValue2");
    }

    public static TechnicalObjectParameter getTechnicalObjectParameterRandomSampleGenerator() {
        return new TechnicalObjectParameter()
            .id(longCount.incrementAndGet())
            .parameterName(UUID.randomUUID().toString())
            .parameterValue(UUID.randomUUID().toString());
    }
}
