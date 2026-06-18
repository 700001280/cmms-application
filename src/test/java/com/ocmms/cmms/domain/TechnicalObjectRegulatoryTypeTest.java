package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.TechnicalObjectRegulatoryTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TechnicalObjectRegulatoryTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TechnicalObjectRegulatoryType.class);
        TechnicalObjectRegulatoryType technicalObjectRegulatoryType1 = getTechnicalObjectRegulatoryTypeSample1();
        TechnicalObjectRegulatoryType technicalObjectRegulatoryType2 = new TechnicalObjectRegulatoryType();
        assertThat(technicalObjectRegulatoryType1).isNotEqualTo(technicalObjectRegulatoryType2);

        technicalObjectRegulatoryType2.setId(technicalObjectRegulatoryType1.getId());
        assertThat(technicalObjectRegulatoryType1).isEqualTo(technicalObjectRegulatoryType2);

        technicalObjectRegulatoryType2 = getTechnicalObjectRegulatoryTypeSample2();
        assertThat(technicalObjectRegulatoryType1).isNotEqualTo(technicalObjectRegulatoryType2);
    }
}
