package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PreventiveMaintenancePlanTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PreventiveMaintenancePlanTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PreventiveMaintenancePlan.class);
        PreventiveMaintenancePlan preventiveMaintenancePlan1 = getPreventiveMaintenancePlanSample1();
        PreventiveMaintenancePlan preventiveMaintenancePlan2 = new PreventiveMaintenancePlan();
        assertThat(preventiveMaintenancePlan1).isNotEqualTo(preventiveMaintenancePlan2);

        preventiveMaintenancePlan2.setId(preventiveMaintenancePlan1.getId());
        assertThat(preventiveMaintenancePlan1).isEqualTo(preventiveMaintenancePlan2);

        preventiveMaintenancePlan2 = getPreventiveMaintenancePlanSample2();
        assertThat(preventiveMaintenancePlan1).isNotEqualTo(preventiveMaintenancePlan2);
    }
}
