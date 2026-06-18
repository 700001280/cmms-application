package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DepreciationTimeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepreciationTimeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepreciationTime.class);
        DepreciationTime depreciationTime1 = getDepreciationTimeSample1();
        DepreciationTime depreciationTime2 = new DepreciationTime();
        assertThat(depreciationTime1).isNotEqualTo(depreciationTime2);

        depreciationTime2.setId(depreciationTime1.getId());
        assertThat(depreciationTime1).isEqualTo(depreciationTime2);

        depreciationTime2 = getDepreciationTimeSample2();
        assertThat(depreciationTime1).isNotEqualTo(depreciationTime2);
    }
}
