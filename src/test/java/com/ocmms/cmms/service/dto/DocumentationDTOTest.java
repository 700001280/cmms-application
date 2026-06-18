package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentationDTO.class);
        DocumentationDTO documentationDTO1 = new DocumentationDTO();
        documentationDTO1.setId(1L);
        DocumentationDTO documentationDTO2 = new DocumentationDTO();
        assertThat(documentationDTO1).isNotEqualTo(documentationDTO2);
        documentationDTO2.setId(documentationDTO1.getId());
        assertThat(documentationDTO1).isEqualTo(documentationDTO2);
        documentationDTO2.setId(2L);
        assertThat(documentationDTO1).isNotEqualTo(documentationDTO2);
        documentationDTO1.setId(null);
        assertThat(documentationDTO1).isNotEqualTo(documentationDTO2);
    }
}
