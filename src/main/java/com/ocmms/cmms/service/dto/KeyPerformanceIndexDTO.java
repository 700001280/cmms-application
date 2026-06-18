package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.Month;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.KeyPerformanceIndex} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class KeyPerformanceIndexDTO implements Serializable {

    private Long id;

    private BigDecimal denominator;

    @Size(max = 255)
    private String description;

    @Size(max = 255)
    private String memo;

    private Month kpiMonth;

    private BigDecimal numerator;

    private BigDecimal performance;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getDenominator() {
        return denominator;
    }

    public void setDenominator(BigDecimal denominator) {
        this.denominator = denominator;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public Month getKpiMonth() {
        return kpiMonth;
    }

    public void setKpiMonth(Month kpiMonth) {
        this.kpiMonth = kpiMonth;
    }

    public BigDecimal getNumerator() {
        return numerator;
    }

    public void setNumerator(BigDecimal numerator) {
        this.numerator = numerator;
    }

    public BigDecimal getPerformance() {
        return performance;
    }

    public void setPerformance(BigDecimal performance) {
        this.performance = performance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeyPerformanceIndexDTO)) {
            return false;
        }

        KeyPerformanceIndexDTO keyPerformanceIndexDTO = (KeyPerformanceIndexDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, keyPerformanceIndexDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "KeyPerformanceIndexDTO{" +
            "id=" + getId() +
            ", denominator=" + getDenominator() +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", kpiMonth='" + getKpiMonth() + "'" +
            ", numerator=" + getNumerator() +
            ", performance=" + getPerformance() +
            "}";
    }
}
