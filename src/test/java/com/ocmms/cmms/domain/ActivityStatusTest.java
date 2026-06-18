package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ActivityStatusTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ActivityStatusTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ActivityStatus.class);
        ActivityStatus activityStatus1 = getActivityStatusSample1();
        ActivityStatus activityStatus2 = new ActivityStatus();
        assertThat(activityStatus1).isNotEqualTo(activityStatus2);

        activityStatus2.setId(activityStatus1.getId());
        assertThat(activityStatus1).isEqualTo(activityStatus2);

        activityStatus2 = getActivityStatusSample2();
        assertThat(activityStatus1).isNotEqualTo(activityStatus2);
    }
}
