package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.TechnicalObjectLubrication} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TechnicalObjectLubricationDTO implements Serializable {

    private Long id;

    @NotNull
    private Long cycleOfInterval;

    @NotNull
    private Long cycleOfRuntime;

    @NotNull
    @Size(max = 255)
    private String description;

    private BigDecimal fillINGQuantity;

    @NotNull
    @Size(max = 255)
    private String lubricationPoint;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCycleOfInterval() {
        return cycleOfInterval;
    }

    public void setCycleOfInterval(Long cycleOfInterval) {
        this.cycleOfInterval = cycleOfInterval;
    }

    public Long getCycleOfRuntime() {
        return cycleOfRuntime;
    }

    public void setCycleOfRuntime(Long cycleOfRuntime) {
        this.cycleOfRuntime = cycleOfRuntime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getFillINGQuantity() {
        return fillINGQuantity;
    }

    public void setFillINGQuantity(BigDecimal fillINGQuantity) {
        this.fillINGQuantity = fillINGQuantity;
    }

    public String getLubricationPoint() {
        return lubricationPoint;
    }

    public void setLubricationPoint(String lubricationPoint) {
        this.lubricationPoint = lubricationPoint;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TechnicalObjectLubricationDTO)) {
            return false;
        }

        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = (TechnicalObjectLubricationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, technicalObjectLubricationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TechnicalObjectLubricationDTO{" +
            "id=" + getId() +
            ", cycleOfInterval=" + getCycleOfInterval() +
            ", cycleOfRuntime=" + getCycleOfRuntime() +
            ", description='" + getDescription() + "'" +
            ", fillINGQuantity=" + getFillINGQuantity() +
            ", lubricationPoint='" + getLubricationPoint() + "'" +
            "}";
    }
}
