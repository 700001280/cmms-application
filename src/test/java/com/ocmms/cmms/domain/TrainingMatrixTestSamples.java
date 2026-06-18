package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TrainingMatrixTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static TrainingMatrix getTrainingMatrixSample1() {
        return new TrainingMatrix().id(1L).description("description1");
    }

    public static TrainingMatrix getTrainingMatrixSample2() {
        return new TrainingMatrix().id(2L).description("description2");
    }

    public static TrainingMatrix getTrainingMatrixRandomSampleGenerator() {
        return new TrainingMatrix().id(longCount.incrementAndGet()).description(UUID.randomUUID().toString());
    }
}
