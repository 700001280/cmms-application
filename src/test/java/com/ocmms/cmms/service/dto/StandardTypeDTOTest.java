package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class StandardTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(StandardTypeDTO.class);
        StandardTypeDTO standardTypeDTO1 = new StandardTypeDTO();
        standardTypeDTO1.setId(1L);
        StandardTypeDTO standardTypeDTO2 = new StandardTypeDTO();
        assertThat(standardTypeDTO1).isNotEqualTo(standardTypeDTO2);
        standardTypeDTO2.setId(standardTypeDTO1.getId());
        assertThat(standardTypeDTO1).isEqualTo(standardTypeDTO2);
        standardTypeDTO2.setId(2L);
        assertThat(standardTypeDTO1).isNotEqualTo(standardTypeDTO2);
        standardTypeDTO1.setId(null);
        assertThat(standardTypeDTO1).isNotEqualTo(standardTypeDTO2);
    }
}
