package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ObjectDamageCauseTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static ObjectDamageCause getObjectDamageCauseSample1() {
        return new ObjectDamageCause()
            .id(1L)
            .causeCode("causeCode1")
            .causeCodeDescription("causeCodeDescription1")
            .codeGroup("codeGroup1")
            .codeGroupDescription("codeGroupDescription1")
            .explanation("explanation1");
    }

    public static ObjectDamageCause getObjectDamageCauseSample2() {
        return new ObjectDamageCause()
            .id(2L)
            .causeCode("causeCode2")
            .causeCodeDescription("causeCodeDescription2")
            .codeGroup("codeGroup2")
            .codeGroupDescription("codeGroupDescription2")
            .explanation("explanation2");
    }

    public static ObjectDamageCause getObjectDamageCauseRandomSampleGenerator() {
        return new ObjectDamageCause()
            .id(longCount.incrementAndGet())
            .causeCode(UUID.randomUUID().toString())
            .causeCodeDescription(UUID.randomUUID().toString())
            .codeGroup(UUID.randomUUID().toString())
            .codeGroupDescription(UUID.randomUUID().toString())
            .explanation(UUID.randomUUID().toString());
    }
}
