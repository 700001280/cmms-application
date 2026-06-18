package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PreventiveMaintenanceDetailTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static PreventiveMaintenanceDetail getPreventiveMaintenanceDetailSample1() {
        return new PreventiveMaintenanceDetail()
            .id(1L)
            .description("description1")
            .method("method1")
            .runtimeCycle(1)
            .serialNumber(1)
            .singleCycle(1)
            .standard("standard1")
            .tool("tool1");
    }

    public static PreventiveMaintenanceDetail getPreventiveMaintenanceDetailSample2() {
        return new PreventiveMaintenanceDetail()
            .id(2L)
            .description("description2")
            .method("method2")
            .runtimeCycle(2)
            .serialNumber(2)
            .singleCycle(2)
            .standard("standard2")
            .tool("tool2");
    }

    public static PreventiveMaintenanceDetail getPreventiveMaintenanceDetailRandomSampleGenerator() {
        return new PreventiveMaintenanceDetail()
            .id(longCount.incrementAndGet())
            .description(UUID.randomUUID().toString())
            .method(UUID.randomUUID().toString())
            .runtimeCycle(intCount.incrementAndGet())
            .serialNumber(intCount.incrementAndGet())
            .singleCycle(intCount.incrementAndGet())
            .standard(UUID.randomUUID().toString())
            .tool(UUID.randomUUID().toString());
    }
}
