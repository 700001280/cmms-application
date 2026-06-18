package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DevelopmentTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DevelopmentTypeDTO.class);
        DevelopmentTypeDTO developmentTypeDTO1 = new DevelopmentTypeDTO();
        developmentTypeDTO1.setId(1L);
        DevelopmentTypeDTO developmentTypeDTO2 = new DevelopmentTypeDTO();
        assertThat(developmentTypeDTO1).isNotEqualTo(developmentTypeDTO2);
        developmentTypeDTO2.setId(developmentTypeDTO1.getId());
        assertThat(developmentTypeDTO1).isEqualTo(developmentTypeDTO2);
        developmentTypeDTO2.setId(2L);
        assertThat(developmentTypeDTO1).isNotEqualTo(developmentTypeDTO2);
        developmentTypeDTO1.setId(null);
        assertThat(developmentTypeDTO1).isNotEqualTo(developmentTypeDTO2);
    }
}
