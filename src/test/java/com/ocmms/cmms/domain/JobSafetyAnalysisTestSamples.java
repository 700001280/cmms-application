package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class JobSafetyAnalysisTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static JobSafetyAnalysis getJobSafetyAnalysisSample1() {
        return new JobSafetyAnalysis().id(1L).code("code1").memo("memo1").stepDescription("stepDescription1");
    }

    public static JobSafetyAnalysis getJobSafetyAnalysisSample2() {
        return new JobSafetyAnalysis().id(2L).code("code2").memo("memo2").stepDescription("stepDescription2");
    }

    public static JobSafetyAnalysis getJobSafetyAnalysisRandomSampleGenerator() {
        return new JobSafetyAnalysis()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .stepDescription(UUID.randomUUID().toString());
    }
}
