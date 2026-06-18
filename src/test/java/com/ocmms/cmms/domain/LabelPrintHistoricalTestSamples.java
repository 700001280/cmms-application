package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class LabelPrintHistoricalTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static LabelPrintHistorical getLabelPrintHistoricalSample1() {
        return new LabelPrintHistorical()
            .id(1L)
            .mrpController("mrpController1")
            .barcodeMessage("barcodeMessage1")
            .color("color1")
            .createdBy("createdBy1")
            .grade("grade1")
            .labelText("labelText1")
            .lastModifiedBy("lastModifiedBy1")
            .processOrder("processOrder1")
            .productBatch("productBatch1")
            .productMaterial("productMaterial1")
            .productMaterialDesc("productMaterialDesc1")
            .recipeGroup("recipeGroup1")
            .recipeGroupDesc("recipeGroupDesc1")
            .serialNumber(1)
            .sublotNumber("sublotNumber1");
    }

    public static LabelPrintHistorical getLabelPrintHistoricalSample2() {
        return new LabelPrintHistorical()
            .id(2L)
            .mrpController("mrpController2")
            .barcodeMessage("barcodeMessage2")
            .color("color2")
            .createdBy("createdBy2")
            .grade("grade2")
            .labelText("labelText2")
            .lastModifiedBy("lastModifiedBy2")
            .processOrder("processOrder2")
            .productBatch("productBatch2")
            .productMaterial("productMaterial2")
            .productMaterialDesc("productMaterialDesc2")
            .recipeGroup("recipeGroup2")
            .recipeGroupDesc("recipeGroupDesc2")
            .serialNumber(2)
            .sublotNumber("sublotNumber2");
    }

    public static LabelPrintHistorical getLabelPrintHistoricalRandomSampleGenerator() {
        return new LabelPrintHistorical()
            .id(longCount.incrementAndGet())
            .mrpController(UUID.randomUUID().toString())
            .barcodeMessage(UUID.randomUUID().toString())
            .color(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .grade(UUID.randomUUID().toString())
            .labelText(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString())
            .processOrder(UUID.randomUUID().toString())
            .productBatch(UUID.randomUUID().toString())
            .productMaterial(UUID.randomUUID().toString())
            .productMaterialDesc(UUID.randomUUID().toString())
            .recipeGroup(UUID.randomUUID().toString())
            .recipeGroupDesc(UUID.randomUUID().toString())
            .serialNumber(intCount.incrementAndGet())
            .sublotNumber(UUID.randomUUID().toString());
    }
}
