package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrderInformationTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrderInformationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrderInformation.class);
        OrderInformation orderInformation1 = getOrderInformationSample1();
        OrderInformation orderInformation2 = new OrderInformation();
        assertThat(orderInformation1).isNotEqualTo(orderInformation2);

        orderInformation2.setId(orderInformation1.getId());
        assertThat(orderInformation1).isEqualTo(orderInformation2);

        orderInformation2 = getOrderInformationSample2();
        assertThat(orderInformation1).isNotEqualTo(orderInformation2);
    }
}
