package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FunctionalLocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FunctionalLocation.class);
        FunctionalLocation functionalLocation1 = getFunctionalLocationSample1();
        FunctionalLocation functionalLocation2 = new FunctionalLocation();
        assertThat(functionalLocation1).isNotEqualTo(functionalLocation2);

        functionalLocation2.setId(functionalLocation1.getId());
        assertThat(functionalLocation1).isEqualTo(functionalLocation2);

        functionalLocation2 = getFunctionalLocationSample2();
        assertThat(functionalLocation1).isNotEqualTo(functionalLocation2);
    }
}
