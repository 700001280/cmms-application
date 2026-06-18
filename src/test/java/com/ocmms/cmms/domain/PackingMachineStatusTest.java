package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.PackingMachineStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PackingMachineStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PackingMachineStatus.class);
        PackingMachineStatus packingMachineStatus1 = getPackingMachineStatusSample1();
        PackingMachineStatus packingMachineStatus2 = new PackingMachineStatus();
        assertThat(packingMachineStatus1).isNotEqualTo(packingMachineStatus2);

        packingMachineStatus2.setId(packingMachineStatus1.getId());
        assertThat(packingMachineStatus1).isEqualTo(packingMachineStatus2);

        packingMachineStatus2 = getPackingMachineStatusSample2();
        assertThat(packingMachineStatus1).isNotEqualTo(packingMachineStatus2);
    }
}
