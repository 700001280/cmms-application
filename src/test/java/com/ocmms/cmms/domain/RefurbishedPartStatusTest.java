package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.RefurbishedPartStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RefurbishedPartStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RefurbishedPartStatus.class);
        RefurbishedPartStatus refurbishedPartStatus1 = getRefurbishedPartStatusSample1();
        RefurbishedPartStatus refurbishedPartStatus2 = new RefurbishedPartStatus();
        assertThat(refurbishedPartStatus1).isNotEqualTo(refurbishedPartStatus2);

        refurbishedPartStatus2.setId(refurbishedPartStatus1.getId());
        assertThat(refurbishedPartStatus1).isEqualTo(refurbishedPartStatus2);

        refurbishedPartStatus2 = getRefurbishedPartStatusSample2();
        assertThat(refurbishedPartStatus1).isNotEqualTo(refurbishedPartStatus2);
    }
}
