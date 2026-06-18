package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ServiceDictionaryTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ServiceDictionaryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ServiceDictionary.class);
        ServiceDictionary serviceDictionary1 = getServiceDictionarySample1();
        ServiceDictionary serviceDictionary2 = new ServiceDictionary();
        assertThat(serviceDictionary1).isNotEqualTo(serviceDictionary2);

        serviceDictionary2.setId(serviceDictionary1.getId());
        assertThat(serviceDictionary1).isEqualTo(serviceDictionary2);

        serviceDictionary2 = getServiceDictionarySample2();
        assertThat(serviceDictionary1).isNotEqualTo(serviceDictionary2);
    }
}
