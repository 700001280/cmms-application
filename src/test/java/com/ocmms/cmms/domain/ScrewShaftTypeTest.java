package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ScrewShaftTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ScrewShaftTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ScrewShaftType.class);
        ScrewShaftType screwShaftType1 = getScrewShaftTypeSample1();
        ScrewShaftType screwShaftType2 = new ScrewShaftType();
        assertThat(screwShaftType1).isNotEqualTo(screwShaftType2);

        screwShaftType2.setId(screwShaftType1.getId());
        assertThat(screwShaftType1).isEqualTo(screwShaftType2);

        screwShaftType2 = getScrewShaftTypeSample2();
        assertThat(screwShaftType1).isNotEqualTo(screwShaftType2);
    }
}
