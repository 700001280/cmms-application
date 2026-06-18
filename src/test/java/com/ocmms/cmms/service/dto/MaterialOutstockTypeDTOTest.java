package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialOutstockTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialOutstockTypeDTO.class);
        MaterialOutstockTypeDTO materialOutstockTypeDTO1 = new MaterialOutstockTypeDTO();
        materialOutstockTypeDTO1.setId(1L);
        MaterialOutstockTypeDTO materialOutstockTypeDTO2 = new MaterialOutstockTypeDTO();
        assertThat(materialOutstockTypeDTO1).isNotEqualTo(materialOutstockTypeDTO2);
        materialOutstockTypeDTO2.setId(materialOutstockTypeDTO1.getId());
        assertThat(materialOutstockTypeDTO1).isEqualTo(materialOutstockTypeDTO2);
        materialOutstockTypeDTO2.setId(2L);
        assertThat(materialOutstockTypeDTO1).isNotEqualTo(materialOutstockTypeDTO2);
        materialOutstockTypeDTO1.setId(null);
        assertThat(materialOutstockTypeDTO1).isNotEqualTo(materialOutstockTypeDTO2);
    }
}
