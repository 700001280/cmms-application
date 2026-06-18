package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DocumentationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Documentation.class);
        Documentation documentation1 = getDocumentationSample1();
        Documentation documentation2 = new Documentation();
        assertThat(documentation1).isNotEqualTo(documentation2);

        documentation2.setId(documentation1.getId());
        assertThat(documentation1).isEqualTo(documentation2);

        documentation2 = getDocumentationSample2();
        assertThat(documentation1).isNotEqualTo(documentation2);
    }
}
