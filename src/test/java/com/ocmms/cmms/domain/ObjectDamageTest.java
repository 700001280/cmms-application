package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ObjectDamageTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObjectDamageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObjectDamage.class);
        ObjectDamage objectDamage1 = getObjectDamageSample1();
        ObjectDamage objectDamage2 = new ObjectDamage();
        assertThat(objectDamage1).isNotEqualTo(objectDamage2);

        objectDamage2.setId(objectDamage1.getId());
        assertThat(objectDamage1).isEqualTo(objectDamage2);

        objectDamage2 = getObjectDamageSample2();
        assertThat(objectDamage1).isNotEqualTo(objectDamage2);
    }
}
