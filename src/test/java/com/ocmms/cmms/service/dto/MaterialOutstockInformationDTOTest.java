package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialOutstockInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialOutstockInformationDTO.class);
        MaterialOutstockInformationDTO materialOutstockInformationDTO1 = new MaterialOutstockInformationDTO();
        materialOutstockInformationDTO1.setId(1L);
        MaterialOutstockInformationDTO materialOutstockInformationDTO2 = new MaterialOutstockInformationDTO();
        assertThat(materialOutstockInformationDTO1).isNotEqualTo(materialOutstockInformationDTO2);
        materialOutstockInformationDTO2.setId(materialOutstockInformationDTO1.getId());
        assertThat(materialOutstockInformationDTO1).isEqualTo(materialOutstockInformationDTO2);
        materialOutstockInformationDTO2.setId(2L);
        assertThat(materialOutstockInformationDTO1).isNotEqualTo(materialOutstockInformationDTO2);
        materialOutstockInformationDTO1.setId(null);
        assertThat(materialOutstockInformationDTO1).isNotEqualTo(materialOutstockInformationDTO2);
    }
}
