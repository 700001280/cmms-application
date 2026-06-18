package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.JobGradeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class JobGradeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(JobGrade.class);
        JobGrade jobGrade1 = getJobGradeSample1();
        JobGrade jobGrade2 = new JobGrade();
        assertThat(jobGrade1).isNotEqualTo(jobGrade2);

        jobGrade2.setId(jobGrade1.getId());
        assertThat(jobGrade1).isEqualTo(jobGrade2);

        jobGrade2 = getJobGradeSample2();
        assertThat(jobGrade1).isNotEqualTo(jobGrade2);
    }
}
