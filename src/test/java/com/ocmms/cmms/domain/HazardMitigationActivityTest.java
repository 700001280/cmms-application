package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.HazardMitigationActivityTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HazardMitigationActivityTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HazardMitigationActivity.class);
        HazardMitigationActivity hazardMitigationActivity1 = getHazardMitigationActivitySample1();
        HazardMitigationActivity hazardMitigationActivity2 = new HazardMitigationActivity();
        assertThat(hazardMitigationActivity1).isNotEqualTo(hazardMitigationActivity2);

        hazardMitigationActivity2.setId(hazardMitigationActivity1.getId());
        assertThat(hazardMitigationActivity1).isEqualTo(hazardMitigationActivity2);

        hazardMitigationActivity2 = getHazardMitigationActivitySample2();
        assertThat(hazardMitigationActivity1).isNotEqualTo(hazardMitigationActivity2);
    }
}
