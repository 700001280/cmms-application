package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OperationRelationshipTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OperationRelationshipTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OperationRelationship.class);
        OperationRelationship operationRelationship1 = getOperationRelationshipSample1();
        OperationRelationship operationRelationship2 = new OperationRelationship();
        assertThat(operationRelationship1).isNotEqualTo(operationRelationship2);

        operationRelationship2.setId(operationRelationship1.getId());
        assertThat(operationRelationship1).isEqualTo(operationRelationship2);

        operationRelationship2 = getOperationRelationshipSample2();
        assertThat(operationRelationship1).isNotEqualTo(operationRelationship2);
    }
}
