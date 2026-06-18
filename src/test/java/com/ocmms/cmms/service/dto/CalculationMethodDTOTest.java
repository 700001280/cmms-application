package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CalculationMethodDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CalculationMethodDTO.class);
        CalculationMethodDTO calculationMethodDTO1 = new CalculationMethodDTO();
        calculationMethodDTO1.setId(1L);
        CalculationMethodDTO calculationMethodDTO2 = new CalculationMethodDTO();
        assertThat(calculationMethodDTO1).isNotEqualTo(calculationMethodDTO2);
        calculationMethodDTO2.setId(calculationMethodDTO1.getId());
        assertThat(calculationMethodDTO1).isEqualTo(calculationMethodDTO2);
        calculationMethodDTO2.setId(2L);
        assertThat(calculationMethodDTO1).isNotEqualTo(calculationMethodDTO2);
        calculationMethodDTO1.setId(null);
        assertThat(calculationMethodDTO1).isNotEqualTo(calculationMethodDTO2);
    }
}
