package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ReportMailConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ReportMailConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ReportMailConfiguration.class);
        ReportMailConfiguration reportMailConfiguration1 = getReportMailConfigurationSample1();
        ReportMailConfiguration reportMailConfiguration2 = new ReportMailConfiguration();
        assertThat(reportMailConfiguration1).isNotEqualTo(reportMailConfiguration2);

        reportMailConfiguration2.setId(reportMailConfiguration1.getId());
        assertThat(reportMailConfiguration1).isEqualTo(reportMailConfiguration2);

        reportMailConfiguration2 = getReportMailConfigurationSample2();
        assertThat(reportMailConfiguration1).isNotEqualTo(reportMailConfiguration2);
    }
}
