package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ObjectDamageCause} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ObjectDamageCauseResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /object-damage-causes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ObjectDamageCauseCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter causeCode;

    private StringFilter causeCodeDescription;

    private StringFilter codeGroup;

    private StringFilter codeGroupDescription;

    private StringFilter explanation;

    private Boolean distinct;

    public ObjectDamageCauseCriteria() {}

    public ObjectDamageCauseCriteria(ObjectDamageCauseCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.causeCode = other.optionalCauseCode().map(StringFilter::copy).orElse(null);
        this.causeCodeDescription = other.optionalCauseCodeDescription().map(StringFilter::copy).orElse(null);
        this.codeGroup = other.optionalCodeGroup().map(StringFilter::copy).orElse(null);
        this.codeGroupDescription = other.optionalCodeGroupDescription().map(StringFilter::copy).orElse(null);
        this.explanation = other.optionalExplanation().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ObjectDamageCauseCriteria copy() {
        return new ObjectDamageCauseCriteria(this);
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

    public StringFilter getCauseCode() {
        return causeCode;
    }

    public Optional<StringFilter> optionalCauseCode() {
        return Optional.ofNullable(causeCode);
    }

    public StringFilter causeCode() {
        if (causeCode == null) {
            setCauseCode(new StringFilter());
        }
        return causeCode;
    }

    public void setCauseCode(StringFilter causeCode) {
        this.causeCode = causeCode;
    }

    public StringFilter getCauseCodeDescription() {
        return causeCodeDescription;
    }

    public Optional<StringFilter> optionalCauseCodeDescription() {
        return Optional.ofNullable(causeCodeDescription);
    }

    public StringFilter causeCodeDescription() {
        if (causeCodeDescription == null) {
            setCauseCodeDescription(new StringFilter());
        }
        return causeCodeDescription;
    }

    public void setCauseCodeDescription(StringFilter causeCodeDescription) {
        this.causeCodeDescription = causeCodeDescription;
    }

    public StringFilter getCodeGroup() {
        return codeGroup;
    }

    public Optional<StringFilter> optionalCodeGroup() {
        return Optional.ofNullable(codeGroup);
    }

    public StringFilter codeGroup() {
        if (codeGroup == null) {
            setCodeGroup(new StringFilter());
        }
        return codeGroup;
    }

    public void setCodeGroup(StringFilter codeGroup) {
        this.codeGroup = codeGroup;
    }

    public StringFilter getCodeGroupDescription() {
        return codeGroupDescription;
    }

    public Optional<StringFilter> optionalCodeGroupDescription() {
        return Optional.ofNullable(codeGroupDescription);
    }

    public StringFilter codeGroupDescription() {
        if (codeGroupDescription == null) {
            setCodeGroupDescription(new StringFilter());
        }
        return codeGroupDescription;
    }

    public void setCodeGroupDescription(StringFilter codeGroupDescription) {
        this.codeGroupDescription = codeGroupDescription;
    }

    public StringFilter getExplanation() {
        return explanation;
    }

    public Optional<StringFilter> optionalExplanation() {
        return Optional.ofNullable(explanation);
    }

    public StringFilter explanation() {
        if (explanation == null) {
            setExplanation(new StringFilter());
        }
        return explanation;
    }

    public void setExplanation(StringFilter explanation) {
        this.explanation = explanation;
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
        final ObjectDamageCauseCriteria that = (ObjectDamageCauseCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(causeCode, that.causeCode) &&
            Objects.equals(causeCodeDescription, that.causeCodeDescription) &&
            Objects.equals(codeGroup, that.codeGroup) &&
            Objects.equals(codeGroupDescription, that.codeGroupDescription) &&
            Objects.equals(explanation, that.explanation) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, causeCode, causeCodeDescription, codeGroup, codeGroupDescription, explanation, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ObjectDamageCauseCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCauseCode().map(f -> "causeCode=" + f + ", ").orElse("") +
            optionalCauseCodeDescription().map(f -> "causeCodeDescription=" + f + ", ").orElse("") +
            optionalCodeGroup().map(f -> "codeGroup=" + f + ", ").orElse("") +
            optionalCodeGroupDescription().map(f -> "codeGroupDescription=" + f + ", ").orElse("") +
            optionalExplanation().map(f -> "explanation=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
