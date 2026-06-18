package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.TechnicalObjectRegulatoryType} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TechnicalObjectRegulatoryTypeDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String code;

    @NotNull
    @Size(max = 255)
    private String description;

    @Size(max = 255)
    private String memo;

    private Boolean root;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public Boolean getRoot() {
        return root;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TechnicalObjectRegulatoryTypeDTO)) {
            return false;
        }

        TechnicalObjectRegulatoryTypeDTO technicalObjectRegulatoryTypeDTO = (TechnicalObjectRegulatoryTypeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, technicalObjectRegulatoryTypeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TechnicalObjectRegulatoryTypeDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", root='" + getRoot() + "'" +
            "}";
    }
}
