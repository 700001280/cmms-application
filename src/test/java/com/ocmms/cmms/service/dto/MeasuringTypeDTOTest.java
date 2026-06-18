package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MeasuringTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MeasuringTypeDTO.class);
        MeasuringTypeDTO measuringTypeDTO1 = new MeasuringTypeDTO();
        measuringTypeDTO1.setId(1L);
        MeasuringTypeDTO measuringTypeDTO2 = new MeasuringTypeDTO();
        assertThat(measuringTypeDTO1).isNotEqualTo(measuringTypeDTO2);
        measuringTypeDTO2.setId(measuringTypeDTO1.getId());
        assertThat(measuringTypeDTO1).isEqualTo(measuringTypeDTO2);
        measuringTypeDTO2.setId(2L);
        assertThat(measuringTypeDTO1).isNotEqualTo(measuringTypeDTO2);
        measuringTypeDTO1.setId(null);
        assertThat(measuringTypeDTO1).isNotEqualTo(measuringTypeDTO2);
    }
}
