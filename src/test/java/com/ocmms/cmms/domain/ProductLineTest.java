package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ProductLineTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ProductLineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProductLine.class);
        ProductLine productLine1 = getProductLineSample1();
        ProductLine productLine2 = new ProductLine();
        assertThat(productLine1).isNotEqualTo(productLine2);

        productLine2.setId(productLine1.getId());
        assertThat(productLine1).isEqualTo(productLine2);

        productLine2 = getProductLineSample2();
        assertThat(productLine1).isNotEqualTo(productLine2);
    }
}
