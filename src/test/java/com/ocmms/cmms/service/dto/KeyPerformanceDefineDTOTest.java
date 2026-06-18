package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceDefineDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceDefineDTO.class);
        KeyPerformanceDefineDTO keyPerformanceDefineDTO1 = new KeyPerformanceDefineDTO();
        keyPerformanceDefineDTO1.setId(1L);
        KeyPerformanceDefineDTO keyPerformanceDefineDTO2 = new KeyPerformanceDefineDTO();
        assertThat(keyPerformanceDefineDTO1).isNotEqualTo(keyPerformanceDefineDTO2);
        keyPerformanceDefineDTO2.setId(keyPerformanceDefineDTO1.getId());
        assertThat(keyPerformanceDefineDTO1).isEqualTo(keyPerformanceDefineDTO2);
        keyPerformanceDefineDTO2.setId(2L);
        assertThat(keyPerformanceDefineDTO1).isNotEqualTo(keyPerformanceDefineDTO2);
        keyPerformanceDefineDTO1.setId(null);
        assertThat(keyPerformanceDefineDTO1).isNotEqualTo(keyPerformanceDefineDTO2);
    }
}
