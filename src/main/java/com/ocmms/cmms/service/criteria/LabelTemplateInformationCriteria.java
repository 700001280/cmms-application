package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LabelTemplateInformation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LabelTemplateInformationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /label-template-informations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LabelTemplateInformationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter labelDesc;

    private StringFilter labelSample;

    private StringFilter labelTemplate;

    private StringFilter labelType;

    private Boolean distinct;

    public LabelTemplateInformationCriteria() {}

    public LabelTemplateInformationCriteria(LabelTemplateInformationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.labelDesc = other.optionalLabelDesc().map(StringFilter::copy).orElse(null);
        this.labelSample = other.optionalLabelSample().map(StringFilter::copy).orElse(null);
        this.labelTemplate = other.optionalLabelTemplate().map(StringFilter::copy).orElse(null);
        this.labelType = other.optionalLabelType().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LabelTemplateInformationCriteria copy() {
        return new LabelTemplateInformationCriteria(this);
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

    public StringFilter getLabelDesc() {
        return labelDesc;
    }

    public Optional<StringFilter> optionalLabelDesc() {
        return Optional.ofNullable(labelDesc);
    }

    public StringFilter labelDesc() {
        if (labelDesc == null) {
            setLabelDesc(new StringFilter());
        }
        return labelDesc;
    }

    public void setLabelDesc(StringFilter labelDesc) {
        this.labelDesc = labelDesc;
    }

    public StringFilter getLabelSample() {
        return labelSample;
    }

    public Optional<StringFilter> optionalLabelSample() {
        return Optional.ofNullable(labelSample);
    }

    public StringFilter labelSample() {
        if (labelSample == null) {
            setLabelSample(new StringFilter());
        }
        return labelSample;
    }

    public void setLabelSample(StringFilter labelSample) {
        this.labelSample = labelSample;
    }

    public StringFilter getLabelTemplate() {
        return labelTemplate;
    }

    public Optional<StringFilter> optionalLabelTemplate() {
        return Optional.ofNullable(labelTemplate);
    }

    public StringFilter labelTemplate() {
        if (labelTemplate == null) {
            setLabelTemplate(new StringFilter());
        }
        return labelTemplate;
    }

    public void setLabelTemplate(StringFilter labelTemplate) {
        this.labelTemplate = labelTemplate;
    }

    public StringFilter getLabelType() {
        return labelType;
    }

    public Optional<StringFilter> optionalLabelType() {
        return Optional.ofNullable(labelType);
    }

    public StringFilter labelType() {
        if (labelType == null) {
            setLabelType(new StringFilter());
        }
        return labelType;
    }

    public void setLabelType(StringFilter labelType) {
        this.labelType = labelType;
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
        final LabelTemplateInformationCriteria that = (LabelTemplateInformationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(labelDesc, that.labelDesc) &&
            Objects.equals(labelSample, that.labelSample) &&
            Objects.equals(labelTemplate, that.labelTemplate) &&
            Objects.equals(labelType, that.labelType) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, labelDesc, labelSample, labelTemplate, labelType, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LabelTemplateInformationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLabelDesc().map(f -> "labelDesc=" + f + ", ").orElse("") +
            optionalLabelSample().map(f -> "labelSample=" + f + ", ").orElse("") +
            optionalLabelTemplate().map(f -> "labelTemplate=" + f + ", ").orElse("") +
            optionalLabelType().map(f -> "labelType=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
