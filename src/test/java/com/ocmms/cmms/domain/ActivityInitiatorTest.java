package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ActivityInitiatorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ActivityInitiatorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ActivityInitiator.class);
        ActivityInitiator activityInitiator1 = getActivityInitiatorSample1();
        ActivityInitiator activityInitiator2 = new ActivityInitiator();
        assertThat(activityInitiator1).isNotEqualTo(activityInitiator2);

        activityInitiator2.setId(activityInitiator1.getId());
        assertThat(activityInitiator1).isEqualTo(activityInitiator2);

        activityInitiator2 = getActivityInitiatorSample2();
        assertThat(activityInitiator1).isNotEqualTo(activityInitiator2);
    }
}
