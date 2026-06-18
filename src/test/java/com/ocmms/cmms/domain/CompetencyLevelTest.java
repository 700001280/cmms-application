package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.CompetencyLevelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompetencyLevelTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CompetencyLevel.class);
        CompetencyLevel competencyLevel1 = getCompetencyLevelSample1();
        CompetencyLevel competencyLevel2 = new CompetencyLevel();
        assertThat(competencyLevel1).isNotEqualTo(competencyLevel2);

        competencyLevel2.setId(competencyLevel1.getId());
        assertThat(competencyLevel1).isEqualTo(competencyLevel2);

        competencyLevel2 = getCompetencyLevelSample2();
        assertThat(competencyLevel1).isNotEqualTo(competencyLevel2);
    }
}
