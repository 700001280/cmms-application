package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MailConfigurationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MailConfigurationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MailConfiguration.class);
        MailConfiguration mailConfiguration1 = getMailConfigurationSample1();
        MailConfiguration mailConfiguration2 = new MailConfiguration();
        assertThat(mailConfiguration1).isNotEqualTo(mailConfiguration2);

        mailConfiguration2.setId(mailConfiguration1.getId());
        assertThat(mailConfiguration1).isEqualTo(mailConfiguration2);

        mailConfiguration2 = getMailConfigurationSample2();
        assertThat(mailConfiguration1).isNotEqualTo(mailConfiguration2);
    }
}
