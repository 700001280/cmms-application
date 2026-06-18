package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.TrainingCourseTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TrainingCourseTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TrainingCourse.class);
        TrainingCourse trainingCourse1 = getTrainingCourseSample1();
        TrainingCourse trainingCourse2 = new TrainingCourse();
        assertThat(trainingCourse1).isNotEqualTo(trainingCourse2);

        trainingCourse2.setId(trainingCourse1.getId());
        assertThat(trainingCourse1).isEqualTo(trainingCourse2);

        trainingCourse2 = getTrainingCourseSample2();
        assertThat(trainingCourse1).isNotEqualTo(trainingCourse2);
    }
}
