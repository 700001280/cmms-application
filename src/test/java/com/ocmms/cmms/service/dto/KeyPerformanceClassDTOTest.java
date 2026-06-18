package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceClassDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceClassDTO.class);
        KeyPerformanceClassDTO keyPerformanceClassDTO1 = new KeyPerformanceClassDTO();
        keyPerformanceClassDTO1.setId(1L);
        KeyPerformanceClassDTO keyPerformanceClassDTO2 = new KeyPerformanceClassDTO();
        assertThat(keyPerformanceClassDTO1).isNotEqualTo(keyPerformanceClassDTO2);
        keyPerformanceClassDTO2.setId(keyPerformanceClassDTO1.getId());
        assertThat(keyPerformanceClassDTO1).isEqualTo(keyPerformanceClassDTO2);
        keyPerformanceClassDTO2.setId(2L);
        assertThat(keyPerformanceClassDTO1).isNotEqualTo(keyPerformanceClassDTO2);
        keyPerformanceClassDTO1.setId(null);
        assertThat(keyPerformanceClassDTO1).isNotEqualTo(keyPerformanceClassDTO2);
    }
}
