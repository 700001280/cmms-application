package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class KeyPerformanceTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(KeyPerformanceTypeDTO.class);
        KeyPerformanceTypeDTO keyPerformanceTypeDTO1 = new KeyPerformanceTypeDTO();
        keyPerformanceTypeDTO1.setId(1L);
        KeyPerformanceTypeDTO keyPerformanceTypeDTO2 = new KeyPerformanceTypeDTO();
        assertThat(keyPerformanceTypeDTO1).isNotEqualTo(keyPerformanceTypeDTO2);
        keyPerformanceTypeDTO2.setId(keyPerformanceTypeDTO1.getId());
        assertThat(keyPerformanceTypeDTO1).isEqualTo(keyPerformanceTypeDTO2);
        keyPerformanceTypeDTO2.setId(2L);
        assertThat(keyPerformanceTypeDTO1).isNotEqualTo(keyPerformanceTypeDTO2);
        keyPerformanceTypeDTO1.setId(null);
        assertThat(keyPerformanceTypeDTO1).isNotEqualTo(keyPerformanceTypeDTO2);
    }
}
