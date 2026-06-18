package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DevelopmentTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DevelopmentTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DevelopmentType.class);
        DevelopmentType developmentType1 = getDevelopmentTypeSample1();
        DevelopmentType developmentType2 = new DevelopmentType();
        assertThat(developmentType1).isNotEqualTo(developmentType2);

        developmentType2.setId(developmentType1.getId());
        assertThat(developmentType1).isEqualTo(developmentType2);

        developmentType2 = getDevelopmentTypeSample2();
        assertThat(developmentType1).isNotEqualTo(developmentType2);
    }
}
