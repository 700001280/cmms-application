package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.SubsystemConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SubsystemConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(SubsystemConfiguration.class);
        SubsystemConfiguration subsystemConfiguration1 = getSubsystemConfigurationSample1();
        SubsystemConfiguration subsystemConfiguration2 = new SubsystemConfiguration();
        assertThat(subsystemConfiguration1).isNotEqualTo(subsystemConfiguration2);

        subsystemConfiguration2.setId(subsystemConfiguration1.getId());
        assertThat(subsystemConfiguration1).isEqualTo(subsystemConfiguration2);

        subsystemConfiguration2 = getSubsystemConfigurationSample2();
        assertThat(subsystemConfiguration1).isNotEqualTo(subsystemConfiguration2);
    }
}
