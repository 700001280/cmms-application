package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MaterialInstockCategoryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MaterialInstockCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MaterialInstockCategory.class);
        MaterialInstockCategory materialInstockCategory1 = getMaterialInstockCategorySample1();
        MaterialInstockCategory materialInstockCategory2 = new MaterialInstockCategory();
        assertThat(materialInstockCategory1).isNotEqualTo(materialInstockCategory2);

        materialInstockCategory2.setId(materialInstockCategory1.getId());
        assertThat(materialInstockCategory1).isEqualTo(materialInstockCategory2);

        materialInstockCategory2 = getMaterialInstockCategorySample2();
        assertThat(materialInstockCategory1).isNotEqualTo(materialInstockCategory2);
    }
}
