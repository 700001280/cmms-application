package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BookClassificationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(BookClassificationDTO.class);
        BookClassificationDTO bookClassificationDTO1 = new BookClassificationDTO();
        bookClassificationDTO1.setId(1L);
        BookClassificationDTO bookClassificationDTO2 = new BookClassificationDTO();
        assertThat(bookClassificationDTO1).isNotEqualTo(bookClassificationDTO2);
        bookClassificationDTO2.setId(bookClassificationDTO1.getId());
        assertThat(bookClassificationDTO1).isEqualTo(bookClassificationDTO2);
        bookClassificationDTO2.setId(2L);
        assertThat(bookClassificationDTO1).isNotEqualTo(bookClassificationDTO2);
        bookClassificationDTO1.setId(null);
        assertThat(bookClassificationDTO1).isNotEqualTo(bookClassificationDTO2);
    }
}
