package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInstockTypeTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInstockTypeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInstockType.class);
        MaterialInstockType materialInstockType1 = getMaterialInstockTypeSample1();
        MaterialInstockType materialInstockType2 = new MaterialInstockType();
        assertThat(materialInstockType1).isNotEqualTo(materialInstockType2);

        materialInstockType2.setId(materialInstockType1.getId());
        assertThat(materialInstockType1).isEqualTo(materialInstockType2);

        materialInstockType2 = getMaterialInstockTypeSample2();
        assertThat(materialInstockType1).isNotEqualTo(materialInstockType2);
    }
}
