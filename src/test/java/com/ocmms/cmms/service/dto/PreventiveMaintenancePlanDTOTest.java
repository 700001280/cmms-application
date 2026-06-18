package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PreventiveMaintenancePlanDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PreventiveMaintenancePlanDTO.class);
        PreventiveMaintenancePlanDTO preventiveMaintenancePlanDTO1 = new PreventiveMaintenancePlanDTO();
        preventiveMaintenancePlanDTO1.setId(1L);
        PreventiveMaintenancePlanDTO preventiveMaintenancePlanDTO2 = new PreventiveMaintenancePlanDTO();
        assertThat(preventiveMaintenancePlanDTO1).isNotEqualTo(preventiveMaintenancePlanDTO2);
        preventiveMaintenancePlanDTO2.setId(preventiveMaintenancePlanDTO1.getId());
        assertThat(preventiveMaintenancePlanDTO1).isEqualTo(preventiveMaintenancePlanDTO2);
        preventiveMaintenancePlanDTO2.setId(2L);
        assertThat(preventiveMaintenancePlanDTO1).isNotEqualTo(preventiveMaintenancePlanDTO2);
        preventiveMaintenancePlanDTO1.setId(null);
        assertThat(preventiveMaintenancePlanDTO1).isNotEqualTo(preventiveMaintenancePlanDTO2);
    }
}
