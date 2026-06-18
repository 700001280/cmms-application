package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArchiveTypeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArchiveTypeDTO.class);
        ArchiveTypeDTO archiveTypeDTO1 = new ArchiveTypeDTO();
        archiveTypeDTO1.setId(1L);
        ArchiveTypeDTO archiveTypeDTO2 = new ArchiveTypeDTO();
        assertThat(archiveTypeDTO1).isNotEqualTo(archiveTypeDTO2);
        archiveTypeDTO2.setId(archiveTypeDTO1.getId());
        assertThat(archiveTypeDTO1).isEqualTo(archiveTypeDTO2);
        archiveTypeDTO2.setId(2L);
        assertThat(archiveTypeDTO1).isNotEqualTo(archiveTypeDTO2);
        archiveTypeDTO1.setId(null);
        assertThat(archiveTypeDTO1).isNotEqualTo(archiveTypeDTO2);
    }
}
