package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MeasuringRecordTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MeasuringRecordTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MeasuringRecord.class);
        MeasuringRecord measuringRecord1 = getMeasuringRecordSample1();
        MeasuringRecord measuringRecord2 = new MeasuringRecord();
        assertThat(measuringRecord1).isNotEqualTo(measuringRecord2);

        measuringRecord2.setId(measuringRecord1.getId());
        assertThat(measuringRecord1).isEqualTo(measuringRecord2);

        measuringRecord2 = getMeasuringRecordSample2();
        assertThat(measuringRecord1).isNotEqualTo(measuringRecord2);
    }
}
