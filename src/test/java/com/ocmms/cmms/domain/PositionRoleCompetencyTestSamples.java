package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PositionRoleCompetencyTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static PositionRoleCompetency getPositionRoleCompetencySample1() {
        return new PositionRoleCompetency().id(1L).description("description1").topic("topic1");
    }

    public static PositionRoleCompetency getPositionRoleCompetencySample2() {
        return new PositionRoleCompetency().id(2L).description("description2").topic("topic2");
    }

    public static PositionRoleCompetency getPositionRoleCompetencyRandomSampleGenerator() {
        return new PositionRoleCompetency()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .topic(UUID.randomUUID().toString());
    }
}
