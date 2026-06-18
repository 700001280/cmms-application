package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MeasuringRecordDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MeasuringRecordDTO.class);
        MeasuringRecordDTO measuringRecordDTO1 = new MeasuringRecordDTO();
        measuringRecordDTO1.setId(1L);
        MeasuringRecordDTO measuringRecordDTO2 = new MeasuringRecordDTO();
        assertThat(measuringRecordDTO1).isNotEqualTo(measuringRecordDTO2);
        measuringRecordDTO2.setId(measuringRecordDTO1.getId());
        assertThat(measuringRecordDTO1).isEqualTo(measuringRecordDTO2);
        measuringRecordDTO2.setId(2L);
        assertThat(measuringRecordDTO1).isNotEqualTo(measuringRecordDTO2);
        measuringRecordDTO1.setId(null);
        assertThat(measuringRecordDTO1).isNotEqualTo(measuringRecordDTO2);
    }
}
