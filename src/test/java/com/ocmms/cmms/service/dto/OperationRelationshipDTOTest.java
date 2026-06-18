package com.ocmms.cmms.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OperationRelationshipDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OperationRelationshipDTO.class);
        OperationRelationshipDTO operationRelationshipDTO1 = new OperationRelationshipDTO();
        operationRelationshipDTO1.setId(1L);
        OperationRelationshipDTO operationRelationshipDTO2 = new OperationRelationshipDTO();
        assertThat(operationRelationshipDTO1).isNotEqualTo(operationRelationshipDTO2);
        operationRelationshipDTO2.setId(operationRelationshipDTO1.getId());
        assertThat(operationRelationshipDTO1).isEqualTo(operationRelationshipDTO2);
        operationRelationshipDTO2.setId(2L);
        assertThat(operationRelationshipDTO1).isNotEqualTo(operationRelationshipDTO2);
        operationRelationshipDTO1.setId(null);
        assertThat(operationRelationshipDTO1).isNotEqualTo(operationRelationshipDTO2);
    }
}
