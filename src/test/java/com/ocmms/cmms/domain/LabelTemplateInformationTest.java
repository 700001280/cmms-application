package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.LabelTemplateInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LabelTemplateInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(LabelTemplateInformation.class);
        LabelTemplateInformation labelTemplateInformation1 = getLabelTemplateInformationSample1();
        LabelTemplateInformation labelTemplateInformation2 = new LabelTemplateInformation();
        assertThat(labelTemplateInformation1).isNotEqualTo(labelTemplateInformation2);

        labelTemplateInformation2.setId(labelTemplateInformation1.getId());
        assertThat(labelTemplateInformation1).isEqualTo(labelTemplateInformation2);

        labelTemplateInformation2 = getLabelTemplateInformationSample2();
        assertThat(labelTemplateInformation1).isNotEqualTo(labelTemplateInformation2);
    }
}
