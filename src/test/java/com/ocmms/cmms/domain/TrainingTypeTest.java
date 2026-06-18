package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.TrainingTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TrainingTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TrainingType.class);
        TrainingType trainingType1 = getTrainingTypeSample1();
        TrainingType trainingType2 = new TrainingType();
        assertThat(trainingType1).isNotEqualTo(trainingType2);

        trainingType2.setId(trainingType1.getId());
        assertThat(trainingType1).isEqualTo(trainingType2);

        trainingType2 = getTrainingTypeSample2();
        assertThat(trainingType1).isNotEqualTo(trainingType2);
    }
}
