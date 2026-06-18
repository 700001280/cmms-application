package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentationLibraryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static DocumentationLibrary getDocumentationLibrarySample1() {
        return new DocumentationLibrary()
            .id(1L)
            .author("author1")
            .code("code1")
            .copyQuantity(1)
            .edition("edition1")
            .filename("filename1")
            .filepath("filepath1")
            .filetype("filetype1")
            .isbn("isbn1")
            .length(1L)
            .location("location1")
            .md5code("md5code1")
            .originalFileName("originalFileName1")
            .publisher("publisher1")
            .shaValue("shaValue1")
            .subSeriesNumber("subSeriesNumber1")
            .subSeriesTitle("subSeriesTitle1")
            .subTitle("subTitle1")
            .title("title1")
            .url("url1");
    }

    public static DocumentationLibrary getDocumentationLibrarySample2() {
        return new DocumentationLibrary()
            .id(2L)
            .author("author2")
            .code("code2")
            .copyQuantity(2)
            .edition("edition2")
            .filename("filename2")
            .filepath("filepath2")
            .filetype("filetype2")
            .isbn("isbn2")
            .length(2L)
            .location("location2")
            .md5code("md5code2")
            .originalFileName("originalFileName2")
            .publisher("publisher2")
            .shaValue("shaValue2")
            .subSeriesNumber("subSeriesNumber2")
            .subSeriesTitle("subSeriesTitle2")
            .subTitle("subTitle2")
            .title("title2")
            .url("url2");
    }

    public static DocumentationLibrary getDocumentationLibraryRandomSampleGenerator() {
        return new DocumentationLibrary()
            .id(longCount.incrementAndGet())
            .author(UUID.randomUUID().toString())
            .code(UUID.randomUUID().toString())
            .copyQuantity(intCount.incrementAndGet())
            .edition(UUID.randomUUID().toString())
            .filename(UUID.randomUUID().toString())
            .filepath(UUID.randomUUID().toString())
            .filetype(UUID.randomUUID().toString())
            .isbn(UUID.randomUUID().toString())
            .length(longCount.incrementAndGet())
            .location(UUID.randomUUID().toString())
            .md5code(UUID.randomUUID().toString())
            .originalFileName(UUID.randomUUID().toString())
            .publisher(UUID.randomUUID().toString())
            .shaValue(UUID.randomUUID().toString())
            .subSeriesNumber(UUID.randomUUID().toString())
            .subSeriesTitle(UUID.randomUUID().toString())
            .subTitle(UUID.randomUUID().toString())
            .title(UUID.randomUUID().toString())
            .url(UUID.randomUUID().toString());
    }
}
