package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ArchiveTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArchiveTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArchiveType.class);
        ArchiveType archiveType1 = getArchiveTypeSample1();
        ArchiveType archiveType2 = new ArchiveType();
        assertThat(archiveType1).isNotEqualTo(archiveType2);

        archiveType2.setId(archiveType1.getId());
        assertThat(archiveType1).isEqualTo(archiveType2);

        archiveType2 = getArchiveTypeSample2();
        assertThat(archiveType1).isNotEqualTo(archiveType2);
    }
}
