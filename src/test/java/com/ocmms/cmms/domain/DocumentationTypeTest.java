package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DocumentationTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentationTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentationType.class);
        DocumentationType documentationType1 = getDocumentationTypeSample1();
        DocumentationType documentationType2 = new DocumentationType();
        assertThat(documentationType1).isNotEqualTo(documentationType2);

        documentationType2.setId(documentationType1.getId());
        assertThat(documentationType1).isEqualTo(documentationType2);

        documentationType2 = getDocumentationTypeSample2();
        assertThat(documentationType1).isNotEqualTo(documentationType2);
    }
}
