package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObjectFailureInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObjectFailureInformationDTO.class);
        ObjectFailureInformationDTO objectFailureInformationDTO1 = new ObjectFailureInformationDTO();
        objectFailureInformationDTO1.setId(1L);
        ObjectFailureInformationDTO objectFailureInformationDTO2 = new ObjectFailureInformationDTO();
        assertThat(objectFailureInformationDTO1).isNotEqualTo(objectFailureInformationDTO2);
        objectFailureInformationDTO2.setId(objectFailureInformationDTO1.getId());
        assertThat(objectFailureInformationDTO1).isEqualTo(objectFailureInformationDTO2);
        objectFailureInformationDTO2.setId(2L);
        assertThat(objectFailureInformationDTO1).isNotEqualTo(objectFailureInformationDTO2);
        objectFailureInformationDTO1.setId(null);
        assertThat(objectFailureInformationDTO1).isNotEqualTo(objectFailureInformationDTO2);
    }
}
