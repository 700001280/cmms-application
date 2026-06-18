package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.QualityClassificationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class QualityClassificationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(QualityClassification.class);
        QualityClassification qualityClassification1 = getQualityClassificationSample1();
        QualityClassification qualityClassification2 = new QualityClassification();
        assertThat(qualityClassification1).isNotEqualTo(qualityClassification2);

        qualityClassification2.setId(qualityClassification1.getId());
        assertThat(qualityClassification1).isEqualTo(qualityClassification2);

        qualityClassification2 = getQualityClassificationSample2();
        assertThat(qualityClassification1).isNotEqualTo(qualityClassification2);
    }
}
