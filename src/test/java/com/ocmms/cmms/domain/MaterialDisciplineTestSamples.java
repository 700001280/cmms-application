package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MaterialDisciplineTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static MaterialDiscipline getMaterialDisciplineSample1() {
        return new MaterialDiscipline().id(1L).description("description1").discipline("discipline1");
    }

    public static MaterialDiscipline getMaterialDisciplineSample2() {
        return new MaterialDiscipline().id(2L).description("description2").discipline("discipline2");
    }

    public static MaterialDiscipline getMaterialDisciplineRandomSampleGenerator() {
        return new MaterialDiscipline()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .discipline(UUID.randomUUID().toString());
    }
}
