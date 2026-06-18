package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialDictionary} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialDictionaryDTO implements Serializable {

    private Long id;

    @Size(max = 255)
    private String classAbbrivaition;

    @Size(max = 1255)
    private String classDefinition;

    @Size(max = 255)
    private String directMaterial;

    @Size(max = 255)
    private String itemRef;

    @Size(max = 255)
    private String mandatoryInd;

    @Size(max = 255)
    private String materialClass;

    @Size(max = 255)
    private String podSeq;

    @Size(max = 255)
    private String property;

    @Size(max = 255)
    private String propertyAbbreviation;

    @Size(max = 1255)
    private String propertyDefinition;

    @Size(max = 255)
    private String sfdSeq;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClassAbbrivaition() {
        return classAbbrivaition;
    }

    public void setClassAbbrivaition(String classAbbrivaition) {
        this.classAbbrivaition = classAbbrivaition;
    }

    public String getClassDefinition() {
        return classDefinition;
    }

    public void setClassDefinition(String classDefinition) {
        this.classDefinition = classDefinition;
    }

    public String getDirectMaterial() {
        return directMaterial;
    }

    public void setDirectMaterial(String directMaterial) {
        this.directMaterial = directMaterial;
    }

    public String getItemRef() {
        return itemRef;
    }

    public void setItemRef(String itemRef) {
        this.itemRef = itemRef;
    }

    public String getMandatoryInd() {
        return mandatoryInd;
    }

    public void setMandatoryInd(String mandatoryInd) {
        this.mandatoryInd = mandatoryInd;
    }

    public String getMaterialClass() {
        return materialClass;
    }

    public void setMaterialClass(String materialClass) {
        this.materialClass = materialClass;
    }

    public String getPodSeq() {
        return podSeq;
    }

    public void setPodSeq(String podSeq) {
        this.podSeq = podSeq;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public String getPropertyAbbreviation() {
        return propertyAbbreviation;
    }

    public void setPropertyAbbreviation(String propertyAbbreviation) {
        this.propertyAbbreviation = propertyAbbreviation;
    }

    public String getPropertyDefinition() {
        return propertyDefinition;
    }

    public void setPropertyDefinition(String propertyDefinition) {
        this.propertyDefinition = propertyDefinition;
    }

    public String getSfdSeq() {
        return sfdSeq;
    }

    public void setSfdSeq(String sfdSeq) {
        this.sfdSeq = sfdSeq;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialDictionaryDTO)) {
            return false;
        }

        MaterialDictionaryDTO materialDictionaryDTO = (MaterialDictionaryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, materialDictionaryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialDictionaryDTO{" +
            "id=" + getId() +
            ", classAbbrivaition='" + getClassAbbrivaition() + "'" +
            ", classDefinition='" + getClassDefinition() + "'" +
            ", directMaterial='" + getDirectMaterial() + "'" +
            ", itemRef='" + getItemRef() + "'" +
            ", mandatoryInd='" + getMandatoryInd() + "'" +
            ", materialClass='" + getMaterialClass() + "'" +
            ", podSeq='" + getPodSeq() + "'" +
            ", property='" + getProperty() + "'" +
            ", propertyAbbreviation='" + getPropertyAbbreviation() + "'" +
            ", propertyDefinition='" + getPropertyDefinition() + "'" +
            ", sfdSeq='" + getSfdSeq() + "'" +
            "}";
    }
}
