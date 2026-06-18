package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EmployeeTypeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static EmployeeType getEmployeeTypeSample1() {
        return new EmployeeType().id(1L).code("code1").description("description1");
    }

    public static EmployeeType getEmployeeTypeSample2() {
        return new EmployeeType().id(2L).code("code2").description("description2");
    }

    public static EmployeeType getEmployeeTypeRandomSampleGenerator() {
        return new EmployeeType()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString());
    }
}
