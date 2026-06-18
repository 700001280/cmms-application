package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LabelTemplateInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LabelTemplateInformationDTO.class);
        LabelTemplateInformationDTO labelTemplateInformationDTO1 = new LabelTemplateInformationDTO();
        labelTemplateInformationDTO1.setId(1L);
        LabelTemplateInformationDTO labelTemplateInformationDTO2 = new LabelTemplateInformationDTO();
        assertThat(labelTemplateInformationDTO1).isNotEqualTo(labelTemplateInformationDTO2);
        labelTemplateInformationDTO2.setId(labelTemplateInformationDTO1.getId());
        assertThat(labelTemplateInformationDTO1).isEqualTo(labelTemplateInformationDTO2);
        labelTemplateInformationDTO2.setId(2L);
        assertThat(labelTemplateInformationDTO1).isNotEqualTo(labelTemplateInformationDTO2);
        labelTemplateInformationDTO1.setId(null);
        assertThat(labelTemplateInformationDTO1).isNotEqualTo(labelTemplateInformationDTO2);
    }
}
