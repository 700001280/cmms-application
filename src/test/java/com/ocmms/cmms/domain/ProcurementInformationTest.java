package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ProcurementInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProcurementInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProcurementInformation.class);
        ProcurementInformation procurementInformation1 = getProcurementInformationSample1();
        ProcurementInformation procurementInformation2 = new ProcurementInformation();
        assertThat(procurementInformation1).isNotEqualTo(procurementInformation2);

        procurementInformation2.setId(procurementInformation1.getId());
        assertThat(procurementInformation1).isEqualTo(procurementInformation2);

        procurementInformation2 = getProcurementInformationSample2();
        assertThat(procurementInformation1).isNotEqualTo(procurementInformation2);
    }
}
