package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.JobConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class JobConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(JobConfiguration.class);
        JobConfiguration jobConfiguration1 = getJobConfigurationSample1();
        JobConfiguration jobConfiguration2 = new JobConfiguration();
        assertThat(jobConfiguration1).isNotEqualTo(jobConfiguration2);

        jobConfiguration2.setId(jobConfiguration1.getId());
        assertThat(jobConfiguration1).isEqualTo(jobConfiguration2);

        jobConfiguration2 = getJobConfigurationSample2();
        assertThat(jobConfiguration1).isNotEqualTo(jobConfiguration2);
    }
}
