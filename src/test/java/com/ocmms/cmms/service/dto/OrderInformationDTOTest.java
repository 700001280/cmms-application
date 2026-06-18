package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrderInformationDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrderInformationDTO.class);
        OrderInformationDTO orderInformationDTO1 = new OrderInformationDTO();
        orderInformationDTO1.setId(1L);
        OrderInformationDTO orderInformationDTO2 = new OrderInformationDTO();
        assertThat(orderInformationDTO1).isNotEqualTo(orderInformationDTO2);
        orderInformationDTO2.setId(orderInformationDTO1.getId());
        assertThat(orderInformationDTO1).isEqualTo(orderInformationDTO2);
        orderInformationDTO2.setId(2L);
        assertThat(orderInformationDTO1).isNotEqualTo(orderInformationDTO2);
        orderInformationDTO1.setId(null);
        assertThat(orderInformationDTO1).isNotEqualTo(orderInformationDTO2);
    }
}
