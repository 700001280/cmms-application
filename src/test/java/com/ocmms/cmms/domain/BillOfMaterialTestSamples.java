package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class BillOfMaterialTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static BillOfMaterial getBillOfMaterialSample1() {
        return new BillOfMaterial()
            .id(1L)
            .constTypeMaterial("constTypeMaterial1")
            .description("description1")
            .dimension("dimension1")
            .drawingNumber("drawingNumber1")
            .localDescription("localDescription1")
            .modelNumber("modelNumber1")
            .partNumber("partNumber1")
            .serialNumber("serialNumber1")
            .tag("tag1");
    }

    public static BillOfMaterial getBillOfMaterialSample2() {
        return new BillOfMaterial()
            .id(2L)
            .constTypeMaterial("constTypeMaterial2")
            .description("description2")
            .dimension("dimension2")
            .drawingNumber("drawingNumber2")
            .localDescription("localDescription2")
            .modelNumber("modelNumber2")
            .partNumber("partNumber2")
            .serialNumber("serialNumber2")
            .tag("tag2");
    }

    public static BillOfMaterial getBillOfMaterialRandomSampleGenerator() {
        return new BillOfMaterial()
            .id(longCount.incrementAndGet())
            .constTypeMaterial(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .dimension(UUID.randomUUID().toString())
            .drawingNumber(UUID.randomUUID().toString())
            .localDescription(UUID.randomUUID().toString())
            .modelNumber(UUID.randomUUID().toString())
            .partNumber(UUID.randomUUID().toString())
            .serialNumber(UUID.randomUUID().toString())
            .tag(UUID.randomUUID().toString());
    }
}
