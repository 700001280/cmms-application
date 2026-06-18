package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LotoConfigurationInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LotoConfigurationInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LotoConfigurationInformation.class);
        LotoConfigurationInformation lotoConfigurationInformation1 = getLotoConfigurationInformationSample1();
        LotoConfigurationInformation lotoConfigurationInformation2 = new LotoConfigurationInformation();
        assertThat(lotoConfigurationInformation1).isNotEqualTo(lotoConfigurationInformation2);

        lotoConfigurationInformation2.setId(lotoConfigurationInformation1.getId());
        assertThat(lotoConfigurationInformation1).isEqualTo(lotoConfigurationInformation2);

        lotoConfigurationInformation2 = getLotoConfigurationInformationSample2();
        assertThat(lotoConfigurationInformation1).isNotEqualTo(lotoConfigurationInformation2);
    }
}
