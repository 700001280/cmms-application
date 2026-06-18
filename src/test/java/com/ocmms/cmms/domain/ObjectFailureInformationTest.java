package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ObjectFailureInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObjectFailureInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObjectFailureInformation.class);
        ObjectFailureInformation objectFailureInformation1 = getObjectFailureInformationSample1();
        ObjectFailureInformation objectFailureInformation2 = new ObjectFailureInformation();
        assertThat(objectFailureInformation1).isNotEqualTo(objectFailureInformation2);

        objectFailureInformation2.setId(objectFailureInformation1.getId());
        assertThat(objectFailureInformation1).isEqualTo(objectFailureInformation2);

        objectFailureInformation2 = getObjectFailureInformationSample2();
        assertThat(objectFailureInformation1).isNotEqualTo(objectFailureInformation2);
    }
}
