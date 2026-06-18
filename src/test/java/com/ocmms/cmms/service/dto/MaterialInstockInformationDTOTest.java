package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInstockInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInstockInformationDTO.class);
        MaterialInstockInformationDTO materialInstockInformationDTO1 = new MaterialInstockInformationDTO();
        materialInstockInformationDTO1.setId(1L);
        MaterialInstockInformationDTO materialInstockInformationDTO2 = new MaterialInstockInformationDTO();
        assertThat(materialInstockInformationDTO1).isNotEqualTo(materialInstockInformationDTO2);
        materialInstockInformationDTO2.setId(materialInstockInformationDTO1.getId());
        assertThat(materialInstockInformationDTO1).isEqualTo(materialInstockInformationDTO2);
        materialInstockInformationDTO2.setId(2L);
        assertThat(materialInstockInformationDTO1).isNotEqualTo(materialInstockInformationDTO2);
        materialInstockInformationDTO1.setId(null);
        assertThat(materialInstockInformationDTO1).isNotEqualTo(materialInstockInformationDTO2);
    }
}
