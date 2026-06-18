package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepreciationTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepreciationTypeDTO.class);
        DepreciationTypeDTO depreciationTypeDTO1 = new DepreciationTypeDTO();
        depreciationTypeDTO1.setId(1L);
        DepreciationTypeDTO depreciationTypeDTO2 = new DepreciationTypeDTO();
        assertThat(depreciationTypeDTO1).isNotEqualTo(depreciationTypeDTO2);
        depreciationTypeDTO2.setId(depreciationTypeDTO1.getId());
        assertThat(depreciationTypeDTO1).isEqualTo(depreciationTypeDTO2);
        depreciationTypeDTO2.setId(2L);
        assertThat(depreciationTypeDTO1).isNotEqualTo(depreciationTypeDTO2);
        depreciationTypeDTO1.setId(null);
        assertThat(depreciationTypeDTO1).isNotEqualTo(depreciationTypeDTO2);
    }
}
