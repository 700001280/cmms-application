package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TechnicalObjectDowntimeCodeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TechnicalObjectDowntimeCodeDTO.class);
        TechnicalObjectDowntimeCodeDTO technicalObjectDowntimeCodeDTO1 = new TechnicalObjectDowntimeCodeDTO();
        technicalObjectDowntimeCodeDTO1.setId(1L);
        TechnicalObjectDowntimeCodeDTO technicalObjectDowntimeCodeDTO2 = new TechnicalObjectDowntimeCodeDTO();
        assertThat(technicalObjectDowntimeCodeDTO1).isNotEqualTo(technicalObjectDowntimeCodeDTO2);
        technicalObjectDowntimeCodeDTO2.setId(technicalObjectDowntimeCodeDTO1.getId());
        assertThat(technicalObjectDowntimeCodeDTO1).isEqualTo(technicalObjectDowntimeCodeDTO2);
        technicalObjectDowntimeCodeDTO2.setId(2L);
        assertThat(technicalObjectDowntimeCodeDTO1).isNotEqualTo(technicalObjectDowntimeCodeDTO2);
        technicalObjectDowntimeCodeDTO1.setId(null);
        assertThat(technicalObjectDowntimeCodeDTO1).isNotEqualTo(technicalObjectDowntimeCodeDTO2);
    }
}
