package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.KeyPerformanceDefineDetail} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class KeyPerformanceDefineDetailDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String performance;

    @Size(max = 255)
    private String rate;

    @NotNull
    private Integer score;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPerformance() {
        return performance;
    }

    public void setPerformance(String performance) {
        this.performance = performance;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeyPerformanceDefineDetailDTO)) {
            return false;
        }

        KeyPerformanceDefineDetailDTO keyPerformanceDefineDetailDTO = (KeyPerformanceDefineDetailDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, keyPerformanceDefineDetailDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "KeyPerformanceDefineDetailDTO{" +
            "id=" + getId() +
            ", performance='" + getPerformance() + "'" +
            ", rate='" + getRate() + "'" +
            ", score=" + getScore() +
            "}";
    }
}
