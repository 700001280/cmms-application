package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.KeyPerformanceDefine} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class KeyPerformanceDefineDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String dataFrom;

    @NotNull
    @Size(max = 255)
    private String dataOwner;

    @NotNull
    @Size(max = 255)
    private String defineDescription;

    @NotNull
    @Size(max = 255)
    private String monthScoreDefine;

    private Boolean percent;

    private BigDecimal performanceWeight;

    @NotNull
    private Integer performanceYear;

    private Integer serialNumber;

    @NotNull
    @Size(max = 255)
    private String yearTodayScoreDefine;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDataFrom() {
        return dataFrom;
    }

    public void setDataFrom(String dataFrom) {
        this.dataFrom = dataFrom;
    }

    public String getDataOwner() {
        return dataOwner;
    }

    public void setDataOwner(String dataOwner) {
        this.dataOwner = dataOwner;
    }

    public String getDefineDescription() {
        return defineDescription;
    }

    public void setDefineDescription(String defineDescription) {
        this.defineDescription = defineDescription;
    }

    public String getMonthScoreDefine() {
        return monthScoreDefine;
    }

    public void setMonthScoreDefine(String monthScoreDefine) {
        this.monthScoreDefine = monthScoreDefine;
    }

    public Boolean getPercent() {
        return percent;
    }

    public void setPercent(Boolean percent) {
        this.percent = percent;
    }

    public BigDecimal getPerformanceWeight() {
        return performanceWeight;
    }

    public void setPerformanceWeight(BigDecimal performanceWeight) {
        this.performanceWeight = performanceWeight;
    }

    public Integer getPerformanceYear() {
        return performanceYear;
    }

    public void setPerformanceYear(Integer performanceYear) {
        this.performanceYear = performanceYear;
    }

    public Integer getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(Integer serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getYearTodayScoreDefine() {
        return yearTodayScoreDefine;
    }

    public void setYearTodayScoreDefine(String yearTodayScoreDefine) {
        this.yearTodayScoreDefine = yearTodayScoreDefine;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeyPerformanceDefineDTO)) {
            return false;
        }

        KeyPerformanceDefineDTO keyPerformanceDefineDTO = (KeyPerformanceDefineDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, keyPerformanceDefineDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "KeyPerformanceDefineDTO{" +
            "id=" + getId() +
            ", dataFrom='" + getDataFrom() + "'" +
            ", dataOwner='" + getDataOwner() + "'" +
            ", defineDescription='" + getDefineDescription() + "'" +
            ", monthScoreDefine='" + getMonthScoreDefine() + "'" +
            ", percent='" + getPercent() + "'" +
            ", performanceWeight=" + getPerformanceWeight() +
            ", performanceYear=" + getPerformanceYear() +
            ", serialNumber=" + getSerialNumber() +
            ", yearTodayScoreDefine='" + getYearTodayScoreDefine() + "'" +
            "}";
    }
}
