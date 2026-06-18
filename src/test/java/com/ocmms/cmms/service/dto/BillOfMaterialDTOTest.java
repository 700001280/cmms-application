package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BillOfMaterialDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(BillOfMaterialDTO.class);
        BillOfMaterialDTO billOfMaterialDTO1 = new BillOfMaterialDTO();
        billOfMaterialDTO1.setId(1L);
        BillOfMaterialDTO billOfMaterialDTO2 = new BillOfMaterialDTO();
        assertThat(billOfMaterialDTO1).isNotEqualTo(billOfMaterialDTO2);
        billOfMaterialDTO2.setId(billOfMaterialDTO1.getId());
        assertThat(billOfMaterialDTO1).isEqualTo(billOfMaterialDTO2);
        billOfMaterialDTO2.setId(2L);
        assertThat(billOfMaterialDTO1).isNotEqualTo(billOfMaterialDTO2);
        billOfMaterialDTO1.setId(null);
        assertThat(billOfMaterialDTO1).isNotEqualTo(billOfMaterialDTO2);
    }
}
