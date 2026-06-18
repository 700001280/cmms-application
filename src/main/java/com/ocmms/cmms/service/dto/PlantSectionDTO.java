package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.PlantSection} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PlantSectionDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String description;

    @NotNull
    @Size(max = 255)
    private String section;

    @NotNull
    @Size(max = 255)
    private String sectionPhoneNumber;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getSectionPhoneNumber() {
        return sectionPhoneNumber;
    }

    public void setSectionPhoneNumber(String sectionPhoneNumber) {
        this.sectionPhoneNumber = sectionPhoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlantSectionDTO)) {
            return false;
        }

        PlantSectionDTO plantSectionDTO = (PlantSectionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, plantSectionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PlantSectionDTO{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", section='" + getSection() + "'" +
            ", sectionPhoneNumber='" + getSectionPhoneNumber() + "'" +
            "}";
    }
}
