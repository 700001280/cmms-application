package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepreciationTimeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepreciationTimeDTO.class);
        DepreciationTimeDTO depreciationTimeDTO1 = new DepreciationTimeDTO();
        depreciationTimeDTO1.setId(1L);
        DepreciationTimeDTO depreciationTimeDTO2 = new DepreciationTimeDTO();
        assertThat(depreciationTimeDTO1).isNotEqualTo(depreciationTimeDTO2);
        depreciationTimeDTO2.setId(depreciationTimeDTO1.getId());
        assertThat(depreciationTimeDTO1).isEqualTo(depreciationTimeDTO2);
        depreciationTimeDTO2.setId(2L);
        assertThat(depreciationTimeDTO1).isNotEqualTo(depreciationTimeDTO2);
        depreciationTimeDTO1.setId(null);
        assertThat(depreciationTimeDTO1).isNotEqualTo(depreciationTimeDTO2);
    }
}
