package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LabelPrintHistorical} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LabelPrintHistoricalResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /label-print-historicals?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LabelPrintHistoricalCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter mrpController;

    private StringFilter barcodeMessage;

    private StringFilter color;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter grade;

    private StringFilter labelText;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private StringFilter processOrder;

    private StringFilter productBatch;

    private StringFilter productMaterial;

    private StringFilter productMaterialDesc;

    private StringFilter recipeGroup;

    private StringFilter recipeGroupDesc;

    private IntegerFilter serialNumber;

    private StringFilter sublotNumber;

    private Boolean distinct;

    public LabelPrintHistoricalCriteria() {}

    public LabelPrintHistoricalCriteria(LabelPrintHistoricalCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.mrpController = other.optionalMrpController().map(StringFilter::copy).orElse(null);
        this.barcodeMessage = other.optionalBarcodeMessage().map(StringFilter::copy).orElse(null);
        this.color = other.optionalColor().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.grade = other.optionalGrade().map(StringFilter::copy).orElse(null);
        this.labelText = other.optionalLabelText().map(StringFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.processOrder = other.optionalProcessOrder().map(StringFilter::copy).orElse(null);
        this.productBatch = other.optionalProductBatch().map(StringFilter::copy).orElse(null);
        this.productMaterial = other.optionalProductMaterial().map(StringFilter::copy).orElse(null);
        this.productMaterialDesc = other.optionalProductMaterialDesc().map(StringFilter::copy).orElse(null);
        this.recipeGroup = other.optionalRecipeGroup().map(StringFilter::copy).orElse(null);
        this.recipeGroupDesc = other.optionalRecipeGroupDesc().map(StringFilter::copy).orElse(null);
        this.serialNumber = other.optionalSerialNumber().map(IntegerFilter::copy).orElse(null);
        this.sublotNumber = other.optionalSublotNumber().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LabelPrintHistoricalCriteria copy() {
        return new LabelPrintHistoricalCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getMrpController() {
        return mrpController;
    }

    public Optional<StringFilter> optionalMrpController() {
        return Optional.ofNullable(mrpController);
    }

    public StringFilter mrpController() {
        if (mrpController == null) {
            setMrpController(new StringFilter());
        }
        return mrpController;
    }

    public void setMrpController(StringFilter mrpController) {
        this.mrpController = mrpController;
    }

    public StringFilter getBarcodeMessage() {
        return barcodeMessage;
    }

    public Optional<StringFilter> optionalBarcodeMessage() {
        return Optional.ofNullable(barcodeMessage);
    }

    public StringFilter barcodeMessage() {
        if (barcodeMessage == null) {
            setBarcodeMessage(new StringFilter());
        }
        return barcodeMessage;
    }

    public void setBarcodeMessage(StringFilter barcodeMessage) {
        this.barcodeMessage = barcodeMessage;
    }

    public StringFilter getColor() {
        return color;
    }

    public Optional<StringFilter> optionalColor() {
        return Optional.ofNullable(color);
    }

    public StringFilter color() {
        if (color == null) {
            setColor(new StringFilter());
        }
        return color;
    }

    public void setColor(StringFilter color) {
        this.color = color;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getGrade() {
        return grade;
    }

    public Optional<StringFilter> optionalGrade() {
        return Optional.ofNullable(grade);
    }

    public StringFilter grade() {
        if (grade == null) {
            setGrade(new StringFilter());
        }
        return grade;
    }

    public void setGrade(StringFilter grade) {
        this.grade = grade;
    }

    public StringFilter getLabelText() {
        return labelText;
    }

    public Optional<StringFilter> optionalLabelText() {
        return Optional.ofNullable(labelText);
    }

    public StringFilter labelText() {
        if (labelText == null) {
            setLabelText(new StringFilter());
        }
        return labelText;
    }

    public void setLabelText(StringFilter labelText) {
        this.labelText = labelText;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public StringFilter getProcessOrder() {
        return processOrder;
    }

    public Optional<StringFilter> optionalProcessOrder() {
        return Optional.ofNullable(processOrder);
    }

    public StringFilter processOrder() {
        if (processOrder == null) {
            setProcessOrder(new StringFilter());
        }
        return processOrder;
    }

    public void setProcessOrder(StringFilter processOrder) {
        this.processOrder = processOrder;
    }

    public StringFilter getProductBatch() {
        return productBatch;
    }

    public Optional<StringFilter> optionalProductBatch() {
        return Optional.ofNullable(productBatch);
    }

    public StringFilter productBatch() {
        if (productBatch == null) {
            setProductBatch(new StringFilter());
        }
        return productBatch;
    }

    public void setProductBatch(StringFilter productBatch) {
        this.productBatch = productBatch;
    }

    public StringFilter getProductMaterial() {
        return productMaterial;
    }

    public Optional<StringFilter> optionalProductMaterial() {
        return Optional.ofNullable(productMaterial);
    }

    public StringFilter productMaterial() {
        if (productMaterial == null) {
            setProductMaterial(new StringFilter());
        }
        return productMaterial;
    }

    public void setProductMaterial(StringFilter productMaterial) {
        this.productMaterial = productMaterial;
    }

    public StringFilter getProductMaterialDesc() {
        return productMaterialDesc;
    }

    public Optional<StringFilter> optionalProductMaterialDesc() {
        return Optional.ofNullable(productMaterialDesc);
    }

    public StringFilter productMaterialDesc() {
        if (productMaterialDesc == null) {
            setProductMaterialDesc(new StringFilter());
        }
        return productMaterialDesc;
    }

    public void setProductMaterialDesc(StringFilter productMaterialDesc) {
        this.productMaterialDesc = productMaterialDesc;
    }

    public StringFilter getRecipeGroup() {
        return recipeGroup;
    }

    public Optional<StringFilter> optionalRecipeGroup() {
        return Optional.ofNullable(recipeGroup);
    }

    public StringFilter recipeGroup() {
        if (recipeGroup == null) {
            setRecipeGroup(new StringFilter());
        }
        return recipeGroup;
    }

    public void setRecipeGroup(StringFilter recipeGroup) {
        this.recipeGroup = recipeGroup;
    }

    public StringFilter getRecipeGroupDesc() {
        return recipeGroupDesc;
    }

    public Optional<StringFilter> optionalRecipeGroupDesc() {
        return Optional.ofNullable(recipeGroupDesc);
    }

    public StringFilter recipeGroupDesc() {
        if (recipeGroupDesc == null) {
            setRecipeGroupDesc(new StringFilter());
        }
        return recipeGroupDesc;
    }

    public void setRecipeGroupDesc(StringFilter recipeGroupDesc) {
        this.recipeGroupDesc = recipeGroupDesc;
    }

    public IntegerFilter getSerialNumber() {
        return serialNumber;
    }

    public Optional<IntegerFilter> optionalSerialNumber() {
        return Optional.ofNullable(serialNumber);
    }

    public IntegerFilter serialNumber() {
        if (serialNumber == null) {
            setSerialNumber(new IntegerFilter());
        }
        return serialNumber;
    }

    public void setSerialNumber(IntegerFilter serialNumber) {
        this.serialNumber = serialNumber;
    }

    public StringFilter getSublotNumber() {
        return sublotNumber;
    }

    public Optional<StringFilter> optionalSublotNumber() {
        return Optional.ofNullable(sublotNumber);
    }

    public StringFilter sublotNumber() {
        if (sublotNumber == null) {
            setSublotNumber(new StringFilter());
        }
        return sublotNumber;
    }

    public void setSublotNumber(StringFilter sublotNumber) {
        this.sublotNumber = sublotNumber;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final LabelPrintHistoricalCriteria that = (LabelPrintHistoricalCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(mrpController, that.mrpController) &&
            Objects.equals(barcodeMessage, that.barcodeMessage) &&
            Objects.equals(color, that.color) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(grade, that.grade) &&
            Objects.equals(labelText, that.labelText) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(processOrder, that.processOrder) &&
            Objects.equals(productBatch, that.productBatch) &&
            Objects.equals(productMaterial, that.productMaterial) &&
            Objects.equals(productMaterialDesc, that.productMaterialDesc) &&
            Objects.equals(recipeGroup, that.recipeGroup) &&
            Objects.equals(recipeGroupDesc, that.recipeGroupDesc) &&
            Objects.equals(serialNumber, that.serialNumber) &&
            Objects.equals(sublotNumber, that.sublotNumber) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            mrpController,
            barcodeMessage,
            color,
            createdBy,
            createdDate,
            grade,
            labelText,
            lastModifiedBy,
            lastModifiedDate,
            processOrder,
            productBatch,
            productMaterial,
            productMaterialDesc,
            recipeGroup,
            recipeGroupDesc,
            serialNumber,
            sublotNumber,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LabelPrintHistoricalCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMrpController().map(f -> "mrpController=" + f + ", ").orElse("") +
            optionalBarcodeMessage().map(f -> "barcodeMessage=" + f + ", ").orElse("") +
            optionalColor().map(f -> "color=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalGrade().map(f -> "grade=" + f + ", ").orElse("") +
            optionalLabelText().map(f -> "labelText=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProcessOrder().map(f -> "processOrder=" + f + ", ").orElse("") +
            optionalProductBatch().map(f -> "productBatch=" + f + ", ").orElse("") +
            optionalProductMaterial().map(f -> "productMaterial=" + f + ", ").orElse("") +
            optionalProductMaterialDesc().map(f -> "productMaterialDesc=" + f + ", ").orElse("") +
            optionalRecipeGroup().map(f -> "recipeGroup=" + f + ", ").orElse("") +
            optionalRecipeGroupDesc().map(f -> "recipeGroupDesc=" + f + ", ").orElse("") +
            optionalSerialNumber().map(f -> "serialNumber=" + f + ", ").orElse("") +
            optionalSublotNumber().map(f -> "sublotNumber=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
