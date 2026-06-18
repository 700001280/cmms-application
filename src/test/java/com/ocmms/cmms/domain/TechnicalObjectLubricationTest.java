package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.TechnicalObjectLubricationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TechnicalObjectLubricationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TechnicalObjectLubrication.class);
        TechnicalObjectLubrication technicalObjectLubrication1 = getTechnicalObjectLubricationSample1();
        TechnicalObjectLubrication technicalObjectLubrication2 = new TechnicalObjectLubrication();
        assertThat(technicalObjectLubrication1).isNotEqualTo(technicalObjectLubrication2);

        technicalObjectLubrication2.setId(technicalObjectLubrication1.getId());
        assertThat(technicalObjectLubrication1).isEqualTo(technicalObjectLubrication2);

        technicalObjectLubrication2 = getTechnicalObjectLubricationSample2();
        assertThat(technicalObjectLubrication1).isNotEqualTo(technicalObjectLubrication2);
    }
}
