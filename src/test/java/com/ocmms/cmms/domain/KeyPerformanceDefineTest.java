package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.KeyPerformanceDefineTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceDefineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceDefine.class);
        KeyPerformanceDefine keyPerformanceDefine1 = getKeyPerformanceDefineSample1();
        KeyPerformanceDefine keyPerformanceDefine2 = new KeyPerformanceDefine();
        assertThat(keyPerformanceDefine1).isNotEqualTo(keyPerformanceDefine2);

        keyPerformanceDefine2.setId(keyPerformanceDefine1.getId());
        assertThat(keyPerformanceDefine1).isEqualTo(keyPerformanceDefine2);

        keyPerformanceDefine2 = getKeyPerformanceDefineSample2();
        assertThat(keyPerformanceDefine1).isNotEqualTo(keyPerformanceDefine2);
    }
}
