package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentationLibraryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentationLibraryDTO.class);
        DocumentationLibraryDTO documentationLibraryDTO1 = new DocumentationLibraryDTO();
        documentationLibraryDTO1.setId(1L);
        DocumentationLibraryDTO documentationLibraryDTO2 = new DocumentationLibraryDTO();
        assertThat(documentationLibraryDTO1).isNotEqualTo(documentationLibraryDTO2);
        documentationLibraryDTO2.setId(documentationLibraryDTO1.getId());
        assertThat(documentationLibraryDTO1).isEqualTo(documentationLibraryDTO2);
        documentationLibraryDTO2.setId(2L);
        assertThat(documentationLibraryDTO1).isNotEqualTo(documentationLibraryDTO2);
        documentationLibraryDTO1.setId(null);
        assertThat(documentationLibraryDTO1).isNotEqualTo(documentationLibraryDTO2);
    }
}
