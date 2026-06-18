package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FixedAssetTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static FixedAsset getFixedAssetSample1() {
        return new FixedAsset()
            .id(1L)
            .assetCode("assetCode1")
            .description("description1")
            .localDescription("localDescription1")
            .memo("memo1")
            .projectNumber("projectNumber1");
    }

    public static FixedAsset getFixedAssetSample2() {
        return new FixedAsset()
            .id(2L)
            .assetCode("assetCode2")
            .description("description2")
            .localDescription("localDescription2")
            .memo("memo2")
            .projectNumber("projectNumber2");
    }

    public static FixedAsset getFixedAssetRandomSampleGenerator() {
        return new FixedAsset()
            .id(longCount.incrementAndGet())
            .assetCode(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .localDescription(UUID.randomUUID().toString())
            .memo(UUID.randomUUID().toString())
            .projectNumber(UUID.randomUUID().toString());
    }
}
