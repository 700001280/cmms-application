package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class OrganizationTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    public static Organization getOrganizationSample1() {
        return new Organization()
            .id(1L)
            .code("code1")
            .fax("fax1")
            .mail("mail1")
            .organizationName("organizationName1")
            .phone("phone1")
            .postalCode("postalCode1")
            .responsibility("responsibility1")
            .contact("contact1")
            .web("web1");
    }

    public static Organization getOrganizationSample2() {
        return new Organization()
            .id(2L)
            .code("code2")
            .fax("fax2")
            .mail("mail2")
            .organizationName("organizationName2")
            .phone("phone2")
            .postalCode("postalCode2")
            .responsibility("responsibility2")
            .contact("contact2")
            .web("web2");
    }

    public static Organization getOrganizationRandomSampleGenerator() {
        return new Organization()
            .id(longCount.incrementAndGet())
            .code(UUID.randomUUID().toString())
            .fax(UUID.randomUUID().toString())
            .mail(UUID.randomUUID().toString())
            .organizationName(UUID.randomUUID().toString())
            .phone(UUID.randomUUID().toString())
            .postalCode(UUID.randomUUID().toString())
            .responsibility(UUID.randomUUID().toString())
            .contact(UUID.randomUUID().toString())
            .web(UUID.randomUUID().toString());
    }
}
