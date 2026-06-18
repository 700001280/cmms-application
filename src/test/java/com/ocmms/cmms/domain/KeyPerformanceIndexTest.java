package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.KeyPerformanceIndexTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceIndexTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceIndex.class);
        KeyPerformanceIndex keyPerformanceIndex1 = getKeyPerformanceIndexSample1();
        KeyPerformanceIndex keyPerformanceIndex2 = new KeyPerformanceIndex();
        assertThat(keyPerformanceIndex1).isNotEqualTo(keyPerformanceIndex2);

        keyPerformanceIndex2.setId(keyPerformanceIndex1.getId());
        assertThat(keyPerformanceIndex1).isEqualTo(keyPerformanceIndex2);

        keyPerformanceIndex2 = getKeyPerformanceIndexSample2();
        assertThat(keyPerformanceIndex1).isNotEqualTo(keyPerformanceIndex2);
    }
}
