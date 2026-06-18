package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class LotoLabelInformationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static LotoLabelInformation getLotoLabelInformationSample1() {
        return new LotoLabelInformation()
            .id(1L)
            .lastWorkProcess("lastWorkProcess1")
            .lastWorkProcessComment("lastWorkProcessComment1")
            .location("location1")
            .lotoTag("lotoTag1")
            .note("note1")
            .oldEquipmentDescription("oldEquipmentDescription1")
            .oldEquipmentTag("oldEquipmentTag1")
            .oldLotoTag("oldLotoTag1");
    }

    public static LotoLabelInformation getLotoLabelInformationSample2() {
        return new LotoLabelInformation()
            .id(2L)
            .lastWorkProcess("lastWorkProcess2")
            .lastWorkProcessComment("lastWorkProcessComment2")
            .location("location2")
            .lotoTag("lotoTag2")
            .note("note2")
            .oldEquipmentDescription("oldEquipmentDescription2")
            .oldEquipmentTag("oldEquipmentTag2")
            .oldLotoTag("oldLotoTag2");
    }

    public static LotoLabelInformation getLotoLabelInformationRandomSampleGenerator() {
        return new LotoLabelInformation()
            .id(longCount.incrementAndGet())
            .lastWorkProcess(UUID.randomUUID().toString())
            .lastWorkProcessComment(UUID.randomUUID().toString())
            .location(UUID.randomUUID().toString())
            .lotoTag(UUID.randomUUID().toString())
            .note(UUID.randomUUID().toString())
            .oldEquipmentDescription(UUID.randomUUID().toString())
            .oldEquipmentTag(UUID.randomUUID().toString())
            .oldLotoTag(UUID.randomUUID().toString());
    }
}
