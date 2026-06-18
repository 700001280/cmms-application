package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ObjectFailurePartCode} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ObjectFailurePartCodeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /object-failure-part-codes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ObjectFailurePartCodeCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codegroup;

    private StringFilter codeGroupDescription;

    private StringFilter partCode;

    private StringFilter partCodeDescription;

    private Boolean distinct;

    public ObjectFailurePartCodeCriteria() {}

    public ObjectFailurePartCodeCriteria(ObjectFailurePartCodeCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codegroup = other.optionalCodegroup().map(StringFilter::copy).orElse(null);
        this.codeGroupDescription = other.optionalCodeGroupDescription().map(StringFilter::copy).orElse(null);
        this.partCode = other.optionalPartCode().map(StringFilter::copy).orElse(null);
        this.partCodeDescription = other.optionalPartCodeDescription().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ObjectFailurePartCodeCriteria copy() {
        return new ObjectFailurePartCodeCriteria(this);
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

    public StringFilter getCodegroup() {
        return codegroup;
    }

    public Optional<StringFilter> optionalCodegroup() {
        return Optional.ofNullable(codegroup);
    }

    public StringFilter codegroup() {
        if (codegroup == null) {
            setCodegroup(new StringFilter());
        }
        return codegroup;
    }

    public void setCodegroup(StringFilter codegroup) {
        this.codegroup = codegroup;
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

    public StringFilter getPartCode() {
        return partCode;
    }

    public Optional<StringFilter> optionalPartCode() {
        return Optional.ofNullable(partCode);
    }

    public StringFilter partCode() {
        if (partCode == null) {
            setPartCode(new StringFilter());
        }
        return partCode;
    }

    public void setPartCode(StringFilter partCode) {
        this.partCode = partCode;
    }

    public StringFilter getPartCodeDescription() {
        return partCodeDescription;
    }

    public Optional<StringFilter> optionalPartCodeDescription() {
        return Optional.ofNullable(partCodeDescription);
    }

    public StringFilter partCodeDescription() {
        if (partCodeDescription == null) {
            setPartCodeDescription(new StringFilter());
        }
        return partCodeDescription;
    }

    public void setPartCodeDescription(StringFilter partCodeDescription) {
        this.partCodeDescription = partCodeDescription;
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
        final ObjectFailurePartCodeCriteria that = (ObjectFailurePartCodeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codegroup, that.codegroup) &&
            Objects.equals(codeGroupDescription, that.codeGroupDescription) &&
            Objects.equals(partCode, that.partCode) &&
            Objects.equals(partCodeDescription, that.partCodeDescription) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, codegroup, codeGroupDescription, partCode, partCodeDescription, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ObjectFailurePartCodeCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodegroup().map(f -> "codegroup=" + f + ", ").orElse("") +
            optionalCodeGroupDescription().map(f -> "codeGroupDescription=" + f + ", ").orElse("") +
            optionalPartCode().map(f -> "partCode=" + f + ", ").orElse("") +
            optionalPartCodeDescription().map(f -> "partCodeDescription=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
