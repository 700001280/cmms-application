package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceIndexDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceIndexDTO.class);
        KeyPerformanceIndexDTO keyPerformanceIndexDTO1 = new KeyPerformanceIndexDTO();
        keyPerformanceIndexDTO1.setId(1L);
        KeyPerformanceIndexDTO keyPerformanceIndexDTO2 = new KeyPerformanceIndexDTO();
        assertThat(keyPerformanceIndexDTO1).isNotEqualTo(keyPerformanceIndexDTO2);
        keyPerformanceIndexDTO2.setId(keyPerformanceIndexDTO1.getId());
        assertThat(keyPerformanceIndexDTO1).isEqualTo(keyPerformanceIndexDTO2);
        keyPerformanceIndexDTO2.setId(2L);
        assertThat(keyPerformanceIndexDTO1).isNotEqualTo(keyPerformanceIndexDTO2);
        keyPerformanceIndexDTO1.setId(null);
        assertThat(keyPerformanceIndexDTO1).isNotEqualTo(keyPerformanceIndexDTO2);
    }
}
