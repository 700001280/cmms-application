package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcurementCategoryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcurementCategoryDTO.class);
        ProcurementCategoryDTO procurementCategoryDTO1 = new ProcurementCategoryDTO();
        procurementCategoryDTO1.setId(1L);
        ProcurementCategoryDTO procurementCategoryDTO2 = new ProcurementCategoryDTO();
        assertThat(procurementCategoryDTO1).isNotEqualTo(procurementCategoryDTO2);
        procurementCategoryDTO2.setId(procurementCategoryDTO1.getId());
        assertThat(procurementCategoryDTO1).isEqualTo(procurementCategoryDTO2);
        procurementCategoryDTO2.setId(2L);
        assertThat(procurementCategoryDTO1).isNotEqualTo(procurementCategoryDTO2);
        procurementCategoryDTO1.setId(null);
        assertThat(procurementCategoryDTO1).isNotEqualTo(procurementCategoryDTO2);
    }
}
