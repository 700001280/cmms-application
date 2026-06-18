package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.FixedAsset} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.FixedAssetResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /fixed-assets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter acquiredDate;

    private StringFilter assetCode;

    private InstantFilter capitalizedDate;

    private BigDecimalFilter capitalizedValue;

    private BigDecimalFilter depreciationRate;

    private InstantFilter depreciationStartDate;

    private BigDecimalFilter depreciationYear;

    private StringFilter description;

    private InstantFilter disposedDate;

    private StringFilter localDescription;

    private StringFilter memo;

    private StringFilter projectNumber;

    private Boolean distinct;

    public FixedAssetCriteria() {}

    public FixedAssetCriteria(FixedAssetCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.acquiredDate = other.optionalAcquiredDate().map(InstantFilter::copy).orElse(null);
        this.assetCode = other.optionalAssetCode().map(StringFilter::copy).orElse(null);
        this.capitalizedDate = other.optionalCapitalizedDate().map(InstantFilter::copy).orElse(null);
        this.capitalizedValue = other.optionalCapitalizedValue().map(BigDecimalFilter::copy).orElse(null);
        this.depreciationRate = other.optionalDepreciationRate().map(BigDecimalFilter::copy).orElse(null);
        this.depreciationStartDate = other.optionalDepreciationStartDate().map(InstantFilter::copy).orElse(null);
        this.depreciationYear = other.optionalDepreciationYear().map(BigDecimalFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.disposedDate = other.optionalDisposedDate().map(InstantFilter::copy).orElse(null);
        this.localDescription = other.optionalLocalDescription().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.projectNumber = other.optionalProjectNumber().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FixedAssetCriteria copy() {
        return new FixedAssetCriteria(this);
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

    public InstantFilter getAcquiredDate() {
        return acquiredDate;
    }

    public Optional<InstantFilter> optionalAcquiredDate() {
        return Optional.ofNullable(acquiredDate);
    }

    public InstantFilter acquiredDate() {
        if (acquiredDate == null) {
            setAcquiredDate(new InstantFilter());
        }
        return acquiredDate;
    }

    public void setAcquiredDate(InstantFilter acquiredDate) {
        this.acquiredDate = acquiredDate;
    }

    public StringFilter getAssetCode() {
        return assetCode;
    }

    public Optional<StringFilter> optionalAssetCode() {
        return Optional.ofNullable(assetCode);
    }

    public StringFilter assetCode() {
        if (assetCode == null) {
            setAssetCode(new StringFilter());
        }
        return assetCode;
    }

    public void setAssetCode(StringFilter assetCode) {
        this.assetCode = assetCode;
    }

    public InstantFilter getCapitalizedDate() {
        return capitalizedDate;
    }

    public Optional<InstantFilter> optionalCapitalizedDate() {
        return Optional.ofNullable(capitalizedDate);
    }

    public InstantFilter capitalizedDate() {
        if (capitalizedDate == null) {
            setCapitalizedDate(new InstantFilter());
        }
        return capitalizedDate;
    }

    public void setCapitalizedDate(InstantFilter capitalizedDate) {
        this.capitalizedDate = capitalizedDate;
    }

    public BigDecimalFilter getCapitalizedValue() {
        return capitalizedValue;
    }

    public Optional<BigDecimalFilter> optionalCapitalizedValue() {
        return Optional.ofNullable(capitalizedValue);
    }

    public BigDecimalFilter capitalizedValue() {
        if (capitalizedValue == null) {
            setCapitalizedValue(new BigDecimalFilter());
        }
        return capitalizedValue;
    }

    public void setCapitalizedValue(BigDecimalFilter capitalizedValue) {
        this.capitalizedValue = capitalizedValue;
    }

    public BigDecimalFilter getDepreciationRate() {
        return depreciationRate;
    }

    public Optional<BigDecimalFilter> optionalDepreciationRate() {
        return Optional.ofNullable(depreciationRate);
    }

    public BigDecimalFilter depreciationRate() {
        if (depreciationRate == null) {
            setDepreciationRate(new BigDecimalFilter());
        }
        return depreciationRate;
    }

    public void setDepreciationRate(BigDecimalFilter depreciationRate) {
        this.depreciationRate = depreciationRate;
    }

    public InstantFilter getDepreciationStartDate() {
        return depreciationStartDate;
    }

    public Optional<InstantFilter> optionalDepreciationStartDate() {
        return Optional.ofNullable(depreciationStartDate);
    }

    public InstantFilter depreciationStartDate() {
        if (depreciationStartDate == null) {
            setDepreciationStartDate(new InstantFilter());
        }
        return depreciationStartDate;
    }

    public void setDepreciationStartDate(InstantFilter depreciationStartDate) {
        this.depreciationStartDate = depreciationStartDate;
    }

    public BigDecimalFilter getDepreciationYear() {
        return depreciationYear;
    }

    public Optional<BigDecimalFilter> optionalDepreciationYear() {
        return Optional.ofNullable(depreciationYear);
    }

    public BigDecimalFilter depreciationYear() {
        if (depreciationYear == null) {
            setDepreciationYear(new BigDecimalFilter());
        }
        return depreciationYear;
    }

    public void setDepreciationYear(BigDecimalFilter depreciationYear) {
        this.depreciationYear = depreciationYear;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public InstantFilter getDisposedDate() {
        return disposedDate;
    }

    public Optional<InstantFilter> optionalDisposedDate() {
        return Optional.ofNullable(disposedDate);
    }

    public InstantFilter disposedDate() {
        if (disposedDate == null) {
            setDisposedDate(new InstantFilter());
        }
        return disposedDate;
    }

    public void setDisposedDate(InstantFilter disposedDate) {
        this.disposedDate = disposedDate;
    }

    public StringFilter getLocalDescription() {
        return localDescription;
    }

    public Optional<StringFilter> optionalLocalDescription() {
        return Optional.ofNullable(localDescription);
    }

    public StringFilter localDescription() {
        if (localDescription == null) {
            setLocalDescription(new StringFilter());
        }
        return localDescription;
    }

    public void setLocalDescription(StringFilter localDescription) {
        this.localDescription = localDescription;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
    }

    public StringFilter getProjectNumber() {
        return projectNumber;
    }

    public Optional<StringFilter> optionalProjectNumber() {
        return Optional.ofNullable(projectNumber);
    }

    public StringFilter projectNumber() {
        if (projectNumber == null) {
            setProjectNumber(new StringFilter());
        }
        return projectNumber;
    }

    public void setProjectNumber(StringFilter projectNumber) {
        this.projectNumber = projectNumber;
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
        final FixedAssetCriteria that = (FixedAssetCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(acquiredDate, that.acquiredDate) &&
            Objects.equals(assetCode, that.assetCode) &&
            Objects.equals(capitalizedDate, that.capitalizedDate) &&
            Objects.equals(capitalizedValue, that.capitalizedValue) &&
            Objects.equals(depreciationRate, that.depreciationRate) &&
            Objects.equals(depreciationStartDate, that.depreciationStartDate) &&
            Objects.equals(depreciationYear, that.depreciationYear) &&
            Objects.equals(description, that.description) &&
            Objects.equals(disposedDate, that.disposedDate) &&
            Objects.equals(localDescription, that.localDescription) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(projectNumber, that.projectNumber) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            acquiredDate,
            assetCode,
            capitalizedDate,
            capitalizedValue,
            depreciationRate,
            depreciationStartDate,
            depreciationYear,
            description,
            disposedDate,
            localDescription,
            memo,
            projectNumber,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAcquiredDate().map(f -> "acquiredDate=" + f + ", ").orElse("") +
            optionalAssetCode().map(f -> "assetCode=" + f + ", ").orElse("") +
            optionalCapitalizedDate().map(f -> "capitalizedDate=" + f + ", ").orElse("") +
            optionalCapitalizedValue().map(f -> "capitalizedValue=" + f + ", ").orElse("") +
            optionalDepreciationRate().map(f -> "depreciationRate=" + f + ", ").orElse("") +
            optionalDepreciationStartDate().map(f -> "depreciationStartDate=" + f + ", ").orElse("") +
            optionalDepreciationYear().map(f -> "depreciationYear=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalDisposedDate().map(f -> "disposedDate=" + f + ", ").orElse("") +
            optionalLocalDescription().map(f -> "localDescription=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalProjectNumber().map(f -> "projectNumber=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
