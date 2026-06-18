package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.EquipmentStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SpecialEquipment} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SpecialEquipmentResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /special-equipments?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SpecialEquipmentCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EquipmentStatus
     */
    public static class EquipmentStatusFilter extends Filter<EquipmentStatus> {

        public EquipmentStatusFilter() {}

        public EquipmentStatusFilter(EquipmentStatusFilter filter) {
            super(filter);
        }

        @Override
        public EquipmentStatusFilter copy() {
            return new EquipmentStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter buildDate;

    private StringFilter buildUnitName;

    private StringFilter buildUnitUnitCode;

    private StringFilter unitName;

    private IntegerFilter desUseDate;

    private LocalDateFilter designDate;

    private StringFilter designUnitCode;

    private StringFilter designUnitName;

    private InstantFilter disposedDate;

    private StringFilter equipmentCategory;

    private StringFilter equipmentCode;

    private StringFilter equipmentName;

    private StringFilter equipmentRegCode;

    private StringFilter equipmentRetCode;

    private EquipmentStatusFilter equipmentStatus;

    private StringFilter equipmentType;

    private StringFilter equipmentVariety;

    private LocalDateFilter insDate;

    private StringFilter insOrg;

    private StringFilter insOrgName;

    private StringFilter insOrgNum;

    private StringFilter insOrgUnitCode;

    private StringFilter insRepNum;

    private LocalDateFilter manDate;

    private StringFilter manUnitCode;

    private StringFilter manUnitName;

    private StringFilter memo;

    private StringFilter mnuInsOrgUnitCode;

    private InstantFilter onServiceDate;

    private StringFilter proUnitCode;

    private StringFilter prodNum;

    private LocalDateFilter repUnitDate;

    private StringFilter repUnitName;

    private StringFilter safetyLevel;

    private StringFilter testLicNum;

    private StringFilter testUnitCode;

    private StringFilter testUnitName;

    private StringFilter typeSpec;

    private LocalDateFilter useDate;

    private StringFilter useRegNum;

    private StringFilter useStatus;

    private LocalDateFilter useStatusUpdate;

    private StringFilter useUnitAddr;

    private StringFilter useUnitCode;

    private StringFilter useUnitNum;

    private StringFilter useUnitSiteAddr;

    private Boolean distinct;

    public SpecialEquipmentCriteria() {}

    public SpecialEquipmentCriteria(SpecialEquipmentCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.buildDate = other.optionalBuildDate().map(LocalDateFilter::copy).orElse(null);
        this.buildUnitName = other.optionalBuildUnitName().map(StringFilter::copy).orElse(null);
        this.buildUnitUnitCode = other.optionalBuildUnitUnitCode().map(StringFilter::copy).orElse(null);
        this.unitName = other.optionalUnitName().map(StringFilter::copy).orElse(null);
        this.desUseDate = other.optionalDesUseDate().map(IntegerFilter::copy).orElse(null);
        this.designDate = other.optionalDesignDate().map(LocalDateFilter::copy).orElse(null);
        this.designUnitCode = other.optionalDesignUnitCode().map(StringFilter::copy).orElse(null);
        this.designUnitName = other.optionalDesignUnitName().map(StringFilter::copy).orElse(null);
        this.disposedDate = other.optionalDisposedDate().map(InstantFilter::copy).orElse(null);
        this.equipmentCategory = other.optionalEquipmentCategory().map(StringFilter::copy).orElse(null);
        this.equipmentCode = other.optionalEquipmentCode().map(StringFilter::copy).orElse(null);
        this.equipmentName = other.optionalEquipmentName().map(StringFilter::copy).orElse(null);
        this.equipmentRegCode = other.optionalEquipmentRegCode().map(StringFilter::copy).orElse(null);
        this.equipmentRetCode = other.optionalEquipmentRetCode().map(StringFilter::copy).orElse(null);
        this.equipmentStatus = other.optionalEquipmentStatus().map(EquipmentStatusFilter::copy).orElse(null);
        this.equipmentType = other.optionalEquipmentType().map(StringFilter::copy).orElse(null);
        this.equipmentVariety = other.optionalEquipmentVariety().map(StringFilter::copy).orElse(null);
        this.insDate = other.optionalInsDate().map(LocalDateFilter::copy).orElse(null);
        this.insOrg = other.optionalInsOrg().map(StringFilter::copy).orElse(null);
        this.insOrgName = other.optionalInsOrgName().map(StringFilter::copy).orElse(null);
        this.insOrgNum = other.optionalInsOrgNum().map(StringFilter::copy).orElse(null);
        this.insOrgUnitCode = other.optionalInsOrgUnitCode().map(StringFilter::copy).orElse(null);
        this.insRepNum = other.optionalInsRepNum().map(StringFilter::copy).orElse(null);
        this.manDate = other.optionalManDate().map(LocalDateFilter::copy).orElse(null);
        this.manUnitCode = other.optionalManUnitCode().map(StringFilter::copy).orElse(null);
        this.manUnitName = other.optionalManUnitName().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.mnuInsOrgUnitCode = other.optionalMnuInsOrgUnitCode().map(StringFilter::copy).orElse(null);
        this.onServiceDate = other.optionalOnServiceDate().map(InstantFilter::copy).orElse(null);
        this.proUnitCode = other.optionalProUnitCode().map(StringFilter::copy).orElse(null);
        this.prodNum = other.optionalProdNum().map(StringFilter::copy).orElse(null);
        this.repUnitDate = other.optionalRepUnitDate().map(LocalDateFilter::copy).orElse(null);
        this.repUnitName = other.optionalRepUnitName().map(StringFilter::copy).orElse(null);
        this.safetyLevel = other.optionalSafetyLevel().map(StringFilter::copy).orElse(null);
        this.testLicNum = other.optionalTestLicNum().map(StringFilter::copy).orElse(null);
        this.testUnitCode = other.optionalTestUnitCode().map(StringFilter::copy).orElse(null);
        this.testUnitName = other.optionalTestUnitName().map(StringFilter::copy).orElse(null);
        this.typeSpec = other.optionalTypeSpec().map(StringFilter::copy).orElse(null);
        this.useDate = other.optionalUseDate().map(LocalDateFilter::copy).orElse(null);
        this.useRegNum = other.optionalUseRegNum().map(StringFilter::copy).orElse(null);
        this.useStatus = other.optionalUseStatus().map(StringFilter::copy).orElse(null);
        this.useStatusUpdate = other.optionalUseStatusUpdate().map(LocalDateFilter::copy).orElse(null);
        this.useUnitAddr = other.optionalUseUnitAddr().map(StringFilter::copy).orElse(null);
        this.useUnitCode = other.optionalUseUnitCode().map(StringFilter::copy).orElse(null);
        this.useUnitNum = other.optionalUseUnitNum().map(StringFilter::copy).orElse(null);
        this.useUnitSiteAddr = other.optionalUseUnitSiteAddr().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SpecialEquipmentCriteria copy() {
        return new SpecialEquipmentCriteria(this);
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

    public LocalDateFilter getBuildDate() {
        return buildDate;
    }

    public Optional<LocalDateFilter> optionalBuildDate() {
        return Optional.ofNullable(buildDate);
    }

    public LocalDateFilter buildDate() {
        if (buildDate == null) {
            setBuildDate(new LocalDateFilter());
        }
        return buildDate;
    }

    public void setBuildDate(LocalDateFilter buildDate) {
        this.buildDate = buildDate;
    }

    public StringFilter getBuildUnitName() {
        return buildUnitName;
    }

    public Optional<StringFilter> optionalBuildUnitName() {
        return Optional.ofNullable(buildUnitName);
    }

    public StringFilter buildUnitName() {
        if (buildUnitName == null) {
            setBuildUnitName(new StringFilter());
        }
        return buildUnitName;
    }

    public void setBuildUnitName(StringFilter buildUnitName) {
        this.buildUnitName = buildUnitName;
    }

    public StringFilter getBuildUnitUnitCode() {
        return buildUnitUnitCode;
    }

    public Optional<StringFilter> optionalBuildUnitUnitCode() {
        return Optional.ofNullable(buildUnitUnitCode);
    }

    public StringFilter buildUnitUnitCode() {
        if (buildUnitUnitCode == null) {
            setBuildUnitUnitCode(new StringFilter());
        }
        return buildUnitUnitCode;
    }

    public void setBuildUnitUnitCode(StringFilter buildUnitUnitCode) {
        this.buildUnitUnitCode = buildUnitUnitCode;
    }

    public StringFilter getUnitName() {
        return unitName;
    }

    public Optional<StringFilter> optionalUnitName() {
        return Optional.ofNullable(unitName);
    }

    public StringFilter unitName() {
        if (unitName == null) {
            setUnitName(new StringFilter());
        }
        return unitName;
    }

    public void setUnitName(StringFilter unitName) {
        this.unitName = unitName;
    }

    public IntegerFilter getDesUseDate() {
        return desUseDate;
    }

    public Optional<IntegerFilter> optionalDesUseDate() {
        return Optional.ofNullable(desUseDate);
    }

    public IntegerFilter desUseDate() {
        if (desUseDate == null) {
            setDesUseDate(new IntegerFilter());
        }
        return desUseDate;
    }

    public void setDesUseDate(IntegerFilter desUseDate) {
        this.desUseDate = desUseDate;
    }

    public LocalDateFilter getDesignDate() {
        return designDate;
    }

    public Optional<LocalDateFilter> optionalDesignDate() {
        return Optional.ofNullable(designDate);
    }

    public LocalDateFilter designDate() {
        if (designDate == null) {
            setDesignDate(new LocalDateFilter());
        }
        return designDate;
    }

    public void setDesignDate(LocalDateFilter designDate) {
        this.designDate = designDate;
    }

    public StringFilter getDesignUnitCode() {
        return designUnitCode;
    }

    public Optional<StringFilter> optionalDesignUnitCode() {
        return Optional.ofNullable(designUnitCode);
    }

    public StringFilter designUnitCode() {
        if (designUnitCode == null) {
            setDesignUnitCode(new StringFilter());
        }
        return designUnitCode;
    }

    public void setDesignUnitCode(StringFilter designUnitCode) {
        this.designUnitCode = designUnitCode;
    }

    public StringFilter getDesignUnitName() {
        return designUnitName;
    }

    public Optional<StringFilter> optionalDesignUnitName() {
        return Optional.ofNullable(designUnitName);
    }

    public StringFilter designUnitName() {
        if (designUnitName == null) {
            setDesignUnitName(new StringFilter());
        }
        return designUnitName;
    }

    public void setDesignUnitName(StringFilter designUnitName) {
        this.designUnitName = designUnitName;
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

    public StringFilter getEquipmentCategory() {
        return equipmentCategory;
    }

    public Optional<StringFilter> optionalEquipmentCategory() {
        return Optional.ofNullable(equipmentCategory);
    }

    public StringFilter equipmentCategory() {
        if (equipmentCategory == null) {
            setEquipmentCategory(new StringFilter());
        }
        return equipmentCategory;
    }

    public void setEquipmentCategory(StringFilter equipmentCategory) {
        this.equipmentCategory = equipmentCategory;
    }

    public StringFilter getEquipmentCode() {
        return equipmentCode;
    }

    public Optional<StringFilter> optionalEquipmentCode() {
        return Optional.ofNullable(equipmentCode);
    }

    public StringFilter equipmentCode() {
        if (equipmentCode == null) {
            setEquipmentCode(new StringFilter());
        }
        return equipmentCode;
    }

    public void setEquipmentCode(StringFilter equipmentCode) {
        this.equipmentCode = equipmentCode;
    }

    public StringFilter getEquipmentName() {
        return equipmentName;
    }

    public Optional<StringFilter> optionalEquipmentName() {
        return Optional.ofNullable(equipmentName);
    }

    public StringFilter equipmentName() {
        if (equipmentName == null) {
            setEquipmentName(new StringFilter());
        }
        return equipmentName;
    }

    public void setEquipmentName(StringFilter equipmentName) {
        this.equipmentName = equipmentName;
    }

    public StringFilter getEquipmentRegCode() {
        return equipmentRegCode;
    }

    public Optional<StringFilter> optionalEquipmentRegCode() {
        return Optional.ofNullable(equipmentRegCode);
    }

    public StringFilter equipmentRegCode() {
        if (equipmentRegCode == null) {
            setEquipmentRegCode(new StringFilter());
        }
        return equipmentRegCode;
    }

    public void setEquipmentRegCode(StringFilter equipmentRegCode) {
        this.equipmentRegCode = equipmentRegCode;
    }

    public StringFilter getEquipmentRetCode() {
        return equipmentRetCode;
    }

    public Optional<StringFilter> optionalEquipmentRetCode() {
        return Optional.ofNullable(equipmentRetCode);
    }

    public StringFilter equipmentRetCode() {
        if (equipmentRetCode == null) {
            setEquipmentRetCode(new StringFilter());
        }
        return equipmentRetCode;
    }

    public void setEquipmentRetCode(StringFilter equipmentRetCode) {
        this.equipmentRetCode = equipmentRetCode;
    }

    public EquipmentStatusFilter getEquipmentStatus() {
        return equipmentStatus;
    }

    public Optional<EquipmentStatusFilter> optionalEquipmentStatus() {
        return Optional.ofNullable(equipmentStatus);
    }

    public EquipmentStatusFilter equipmentStatus() {
        if (equipmentStatus == null) {
            setEquipmentStatus(new EquipmentStatusFilter());
        }
        return equipmentStatus;
    }

    public void setEquipmentStatus(EquipmentStatusFilter equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public StringFilter getEquipmentType() {
        return equipmentType;
    }

    public Optional<StringFilter> optionalEquipmentType() {
        return Optional.ofNullable(equipmentType);
    }

    public StringFilter equipmentType() {
        if (equipmentType == null) {
            setEquipmentType(new StringFilter());
        }
        return equipmentType;
    }

    public void setEquipmentType(StringFilter equipmentType) {
        this.equipmentType = equipmentType;
    }

    public StringFilter getEquipmentVariety() {
        return equipmentVariety;
    }

    public Optional<StringFilter> optionalEquipmentVariety() {
        return Optional.ofNullable(equipmentVariety);
    }

    public StringFilter equipmentVariety() {
        if (equipmentVariety == null) {
            setEquipmentVariety(new StringFilter());
        }
        return equipmentVariety;
    }

    public void setEquipmentVariety(StringFilter equipmentVariety) {
        this.equipmentVariety = equipmentVariety;
    }

    public LocalDateFilter getInsDate() {
        return insDate;
    }

    public Optional<LocalDateFilter> optionalInsDate() {
        return Optional.ofNullable(insDate);
    }

    public LocalDateFilter insDate() {
        if (insDate == null) {
            setInsDate(new LocalDateFilter());
        }
        return insDate;
    }

    public void setInsDate(LocalDateFilter insDate) {
        this.insDate = insDate;
    }

    public StringFilter getInsOrg() {
        return insOrg;
    }

    public Optional<StringFilter> optionalInsOrg() {
        return Optional.ofNullable(insOrg);
    }

    public StringFilter insOrg() {
        if (insOrg == null) {
            setInsOrg(new StringFilter());
        }
        return insOrg;
    }

    public void setInsOrg(StringFilter insOrg) {
        this.insOrg = insOrg;
    }

    public StringFilter getInsOrgName() {
        return insOrgName;
    }

    public Optional<StringFilter> optionalInsOrgName() {
        return Optional.ofNullable(insOrgName);
    }

    public StringFilter insOrgName() {
        if (insOrgName == null) {
            setInsOrgName(new StringFilter());
        }
        return insOrgName;
    }

    public void setInsOrgName(StringFilter insOrgName) {
        this.insOrgName = insOrgName;
    }

    public StringFilter getInsOrgNum() {
        return insOrgNum;
    }

    public Optional<StringFilter> optionalInsOrgNum() {
        return Optional.ofNullable(insOrgNum);
    }

    public StringFilter insOrgNum() {
        if (insOrgNum == null) {
            setInsOrgNum(new StringFilter());
        }
        return insOrgNum;
    }

    public void setInsOrgNum(StringFilter insOrgNum) {
        this.insOrgNum = insOrgNum;
    }

    public StringFilter getInsOrgUnitCode() {
        return insOrgUnitCode;
    }

    public Optional<StringFilter> optionalInsOrgUnitCode() {
        return Optional.ofNullable(insOrgUnitCode);
    }

    public StringFilter insOrgUnitCode() {
        if (insOrgUnitCode == null) {
            setInsOrgUnitCode(new StringFilter());
        }
        return insOrgUnitCode;
    }

    public void setInsOrgUnitCode(StringFilter insOrgUnitCode) {
        this.insOrgUnitCode = insOrgUnitCode;
    }

    public StringFilter getInsRepNum() {
        return insRepNum;
    }

    public Optional<StringFilter> optionalInsRepNum() {
        return Optional.ofNullable(insRepNum);
    }

    public StringFilter insRepNum() {
        if (insRepNum == null) {
            setInsRepNum(new StringFilter());
        }
        return insRepNum;
    }

    public void setInsRepNum(StringFilter insRepNum) {
        this.insRepNum = insRepNum;
    }

    public LocalDateFilter getManDate() {
        return manDate;
    }

    public Optional<LocalDateFilter> optionalManDate() {
        return Optional.ofNullable(manDate);
    }

    public LocalDateFilter manDate() {
        if (manDate == null) {
            setManDate(new LocalDateFilter());
        }
        return manDate;
    }

    public void setManDate(LocalDateFilter manDate) {
        this.manDate = manDate;
    }

    public StringFilter getManUnitCode() {
        return manUnitCode;
    }

    public Optional<StringFilter> optionalManUnitCode() {
        return Optional.ofNullable(manUnitCode);
    }

    public StringFilter manUnitCode() {
        if (manUnitCode == null) {
            setManUnitCode(new StringFilter());
        }
        return manUnitCode;
    }

    public void setManUnitCode(StringFilter manUnitCode) {
        this.manUnitCode = manUnitCode;
    }

    public StringFilter getManUnitName() {
        return manUnitName;
    }

    public Optional<StringFilter> optionalManUnitName() {
        return Optional.ofNullable(manUnitName);
    }

    public StringFilter manUnitName() {
        if (manUnitName == null) {
            setManUnitName(new StringFilter());
        }
        return manUnitName;
    }

    public void setManUnitName(StringFilter manUnitName) {
        this.manUnitName = manUnitName;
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

    public StringFilter getMnuInsOrgUnitCode() {
        return mnuInsOrgUnitCode;
    }

    public Optional<StringFilter> optionalMnuInsOrgUnitCode() {
        return Optional.ofNullable(mnuInsOrgUnitCode);
    }

    public StringFilter mnuInsOrgUnitCode() {
        if (mnuInsOrgUnitCode == null) {
            setMnuInsOrgUnitCode(new StringFilter());
        }
        return mnuInsOrgUnitCode;
    }

    public void setMnuInsOrgUnitCode(StringFilter mnuInsOrgUnitCode) {
        this.mnuInsOrgUnitCode = mnuInsOrgUnitCode;
    }

    public InstantFilter getOnServiceDate() {
        return onServiceDate;
    }

    public Optional<InstantFilter> optionalOnServiceDate() {
        return Optional.ofNullable(onServiceDate);
    }

    public InstantFilter onServiceDate() {
        if (onServiceDate == null) {
            setOnServiceDate(new InstantFilter());
        }
        return onServiceDate;
    }

    public void setOnServiceDate(InstantFilter onServiceDate) {
        this.onServiceDate = onServiceDate;
    }

    public StringFilter getProUnitCode() {
        return proUnitCode;
    }

    public Optional<StringFilter> optionalProUnitCode() {
        return Optional.ofNullable(proUnitCode);
    }

    public StringFilter proUnitCode() {
        if (proUnitCode == null) {
            setProUnitCode(new StringFilter());
        }
        return proUnitCode;
    }

    public void setProUnitCode(StringFilter proUnitCode) {
        this.proUnitCode = proUnitCode;
    }

    public StringFilter getProdNum() {
        return prodNum;
    }

    public Optional<StringFilter> optionalProdNum() {
        return Optional.ofNullable(prodNum);
    }

    public StringFilter prodNum() {
        if (prodNum == null) {
            setProdNum(new StringFilter());
        }
        return prodNum;
    }

    public void setProdNum(StringFilter prodNum) {
        this.prodNum = prodNum;
    }

    public LocalDateFilter getRepUnitDate() {
        return repUnitDate;
    }

    public Optional<LocalDateFilter> optionalRepUnitDate() {
        return Optional.ofNullable(repUnitDate);
    }

    public LocalDateFilter repUnitDate() {
        if (repUnitDate == null) {
            setRepUnitDate(new LocalDateFilter());
        }
        return repUnitDate;
    }

    public void setRepUnitDate(LocalDateFilter repUnitDate) {
        this.repUnitDate = repUnitDate;
    }

    public StringFilter getRepUnitName() {
        return repUnitName;
    }

    public Optional<StringFilter> optionalRepUnitName() {
        return Optional.ofNullable(repUnitName);
    }

    public StringFilter repUnitName() {
        if (repUnitName == null) {
            setRepUnitName(new StringFilter());
        }
        return repUnitName;
    }

    public void setRepUnitName(StringFilter repUnitName) {
        this.repUnitName = repUnitName;
    }

    public StringFilter getSafetyLevel() {
        return safetyLevel;
    }

    public Optional<StringFilter> optionalSafetyLevel() {
        return Optional.ofNullable(safetyLevel);
    }

    public StringFilter safetyLevel() {
        if (safetyLevel == null) {
            setSafetyLevel(new StringFilter());
        }
        return safetyLevel;
    }

    public void setSafetyLevel(StringFilter safetyLevel) {
        this.safetyLevel = safetyLevel;
    }

    public StringFilter getTestLicNum() {
        return testLicNum;
    }

    public Optional<StringFilter> optionalTestLicNum() {
        return Optional.ofNullable(testLicNum);
    }

    public StringFilter testLicNum() {
        if (testLicNum == null) {
            setTestLicNum(new StringFilter());
        }
        return testLicNum;
    }

    public void setTestLicNum(StringFilter testLicNum) {
        this.testLicNum = testLicNum;
    }

    public StringFilter getTestUnitCode() {
        return testUnitCode;
    }

    public Optional<StringFilter> optionalTestUnitCode() {
        return Optional.ofNullable(testUnitCode);
    }

    public StringFilter testUnitCode() {
        if (testUnitCode == null) {
            setTestUnitCode(new StringFilter());
        }
        return testUnitCode;
    }

    public void setTestUnitCode(StringFilter testUnitCode) {
        this.testUnitCode = testUnitCode;
    }

    public StringFilter getTestUnitName() {
        return testUnitName;
    }

    public Optional<StringFilter> optionalTestUnitName() {
        return Optional.ofNullable(testUnitName);
    }

    public StringFilter testUnitName() {
        if (testUnitName == null) {
            setTestUnitName(new StringFilter());
        }
        return testUnitName;
    }

    public void setTestUnitName(StringFilter testUnitName) {
        this.testUnitName = testUnitName;
    }

    public StringFilter getTypeSpec() {
        return typeSpec;
    }

    public Optional<StringFilter> optionalTypeSpec() {
        return Optional.ofNullable(typeSpec);
    }

    public StringFilter typeSpec() {
        if (typeSpec == null) {
            setTypeSpec(new StringFilter());
        }
        return typeSpec;
    }

    public void setTypeSpec(StringFilter typeSpec) {
        this.typeSpec = typeSpec;
    }

    public LocalDateFilter getUseDate() {
        return useDate;
    }

    public Optional<LocalDateFilter> optionalUseDate() {
        return Optional.ofNullable(useDate);
    }

    public LocalDateFilter useDate() {
        if (useDate == null) {
            setUseDate(new LocalDateFilter());
        }
        return useDate;
    }

    public void setUseDate(LocalDateFilter useDate) {
        this.useDate = useDate;
    }

    public StringFilter getUseRegNum() {
        return useRegNum;
    }

    public Optional<StringFilter> optionalUseRegNum() {
        return Optional.ofNullable(useRegNum);
    }

    public StringFilter useRegNum() {
        if (useRegNum == null) {
            setUseRegNum(new StringFilter());
        }
        return useRegNum;
    }

    public void setUseRegNum(StringFilter useRegNum) {
        this.useRegNum = useRegNum;
    }

    public StringFilter getUseStatus() {
        return useStatus;
    }

    public Optional<StringFilter> optionalUseStatus() {
        return Optional.ofNullable(useStatus);
    }

    public StringFilter useStatus() {
        if (useStatus == null) {
            setUseStatus(new StringFilter());
        }
        return useStatus;
    }

    public void setUseStatus(StringFilter useStatus) {
        this.useStatus = useStatus;
    }

    public LocalDateFilter getUseStatusUpdate() {
        return useStatusUpdate;
    }

    public Optional<LocalDateFilter> optionalUseStatusUpdate() {
        return Optional.ofNullable(useStatusUpdate);
    }

    public LocalDateFilter useStatusUpdate() {
        if (useStatusUpdate == null) {
            setUseStatusUpdate(new LocalDateFilter());
        }
        return useStatusUpdate;
    }

    public void setUseStatusUpdate(LocalDateFilter useStatusUpdate) {
        this.useStatusUpdate = useStatusUpdate;
    }

    public StringFilter getUseUnitAddr() {
        return useUnitAddr;
    }

    public Optional<StringFilter> optionalUseUnitAddr() {
        return Optional.ofNullable(useUnitAddr);
    }

    public StringFilter useUnitAddr() {
        if (useUnitAddr == null) {
            setUseUnitAddr(new StringFilter());
        }
        return useUnitAddr;
    }

    public void setUseUnitAddr(StringFilter useUnitAddr) {
        this.useUnitAddr = useUnitAddr;
    }

    public StringFilter getUseUnitCode() {
        return useUnitCode;
    }

    public Optional<StringFilter> optionalUseUnitCode() {
        return Optional.ofNullable(useUnitCode);
    }

    public StringFilter useUnitCode() {
        if (useUnitCode == null) {
            setUseUnitCode(new StringFilter());
        }
        return useUnitCode;
    }

    public void setUseUnitCode(StringFilter useUnitCode) {
        this.useUnitCode = useUnitCode;
    }

    public StringFilter getUseUnitNum() {
        return useUnitNum;
    }

    public Optional<StringFilter> optionalUseUnitNum() {
        return Optional.ofNullable(useUnitNum);
    }

    public StringFilter useUnitNum() {
        if (useUnitNum == null) {
            setUseUnitNum(new StringFilter());
        }
        return useUnitNum;
    }

    public void setUseUnitNum(StringFilter useUnitNum) {
        this.useUnitNum = useUnitNum;
    }

    public StringFilter getUseUnitSiteAddr() {
        return useUnitSiteAddr;
    }

    public Optional<StringFilter> optionalUseUnitSiteAddr() {
        return Optional.ofNullable(useUnitSiteAddr);
    }

    public StringFilter useUnitSiteAddr() {
        if (useUnitSiteAddr == null) {
            setUseUnitSiteAddr(new StringFilter());
        }
        return useUnitSiteAddr;
    }

    public void setUseUnitSiteAddr(StringFilter useUnitSiteAddr) {
        this.useUnitSiteAddr = useUnitSiteAddr;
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
        final SpecialEquipmentCriteria that = (SpecialEquipmentCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(buildDate, that.buildDate) &&
            Objects.equals(buildUnitName, that.buildUnitName) &&
            Objects.equals(buildUnitUnitCode, that.buildUnitUnitCode) &&
            Objects.equals(unitName, that.unitName) &&
            Objects.equals(desUseDate, that.desUseDate) &&
            Objects.equals(designDate, that.designDate) &&
            Objects.equals(designUnitCode, that.designUnitCode) &&
            Objects.equals(designUnitName, that.designUnitName) &&
            Objects.equals(disposedDate, that.disposedDate) &&
            Objects.equals(equipmentCategory, that.equipmentCategory) &&
            Objects.equals(equipmentCode, that.equipmentCode) &&
            Objects.equals(equipmentName, that.equipmentName) &&
            Objects.equals(equipmentRegCode, that.equipmentRegCode) &&
            Objects.equals(equipmentRetCode, that.equipmentRetCode) &&
            Objects.equals(equipmentStatus, that.equipmentStatus) &&
            Objects.equals(equipmentType, that.equipmentType) &&
            Objects.equals(equipmentVariety, that.equipmentVariety) &&
            Objects.equals(insDate, that.insDate) &&
            Objects.equals(insOrg, that.insOrg) &&
            Objects.equals(insOrgName, that.insOrgName) &&
            Objects.equals(insOrgNum, that.insOrgNum) &&
            Objects.equals(insOrgUnitCode, that.insOrgUnitCode) &&
            Objects.equals(insRepNum, that.insRepNum) &&
            Objects.equals(manDate, that.manDate) &&
            Objects.equals(manUnitCode, that.manUnitCode) &&
            Objects.equals(manUnitName, that.manUnitName) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(mnuInsOrgUnitCode, that.mnuInsOrgUnitCode) &&
            Objects.equals(onServiceDate, that.onServiceDate) &&
            Objects.equals(proUnitCode, that.proUnitCode) &&
            Objects.equals(prodNum, that.prodNum) &&
            Objects.equals(repUnitDate, that.repUnitDate) &&
            Objects.equals(repUnitName, that.repUnitName) &&
            Objects.equals(safetyLevel, that.safetyLevel) &&
            Objects.equals(testLicNum, that.testLicNum) &&
            Objects.equals(testUnitCode, that.testUnitCode) &&
            Objects.equals(testUnitName, that.testUnitName) &&
            Objects.equals(typeSpec, that.typeSpec) &&
            Objects.equals(useDate, that.useDate) &&
            Objects.equals(useRegNum, that.useRegNum) &&
            Objects.equals(useStatus, that.useStatus) &&
            Objects.equals(useStatusUpdate, that.useStatusUpdate) &&
            Objects.equals(useUnitAddr, that.useUnitAddr) &&
            Objects.equals(useUnitCode, that.useUnitCode) &&
            Objects.equals(useUnitNum, that.useUnitNum) &&
            Objects.equals(useUnitSiteAddr, that.useUnitSiteAddr) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            buildDate,
            buildUnitName,
            buildUnitUnitCode,
            unitName,
            desUseDate,
            designDate,
            designUnitCode,
            designUnitName,
            disposedDate,
            equipmentCategory,
            equipmentCode,
            equipmentName,
            equipmentRegCode,
            equipmentRetCode,
            equipmentStatus,
            equipmentType,
            equipmentVariety,
            insDate,
            insOrg,
            insOrgName,
            insOrgNum,
            insOrgUnitCode,
            insRepNum,
            manDate,
            manUnitCode,
            manUnitName,
            memo,
            mnuInsOrgUnitCode,
            onServiceDate,
            proUnitCode,
            prodNum,
            repUnitDate,
            repUnitName,
            safetyLevel,
            testLicNum,
            testUnitCode,
            testUnitName,
            typeSpec,
            useDate,
            useRegNum,
            useStatus,
            useStatusUpdate,
            useUnitAddr,
            useUnitCode,
            useUnitNum,
            useUnitSiteAddr,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SpecialEquipmentCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBuildDate().map(f -> "buildDate=" + f + ", ").orElse("") +
            optionalBuildUnitName().map(f -> "buildUnitName=" + f + ", ").orElse("") +
            optionalBuildUnitUnitCode().map(f -> "buildUnitUnitCode=" + f + ", ").orElse("") +
            optionalUnitName().map(f -> "unitName=" + f + ", ").orElse("") +
            optionalDesUseDate().map(f -> "desUseDate=" + f + ", ").orElse("") +
            optionalDesignDate().map(f -> "designDate=" + f + ", ").orElse("") +
            optionalDesignUnitCode().map(f -> "designUnitCode=" + f + ", ").orElse("") +
            optionalDesignUnitName().map(f -> "designUnitName=" + f + ", ").orElse("") +
            optionalDisposedDate().map(f -> "disposedDate=" + f + ", ").orElse("") +
            optionalEquipmentCategory().map(f -> "equipmentCategory=" + f + ", ").orElse("") +
            optionalEquipmentCode().map(f -> "equipmentCode=" + f + ", ").orElse("") +
            optionalEquipmentName().map(f -> "equipmentName=" + f + ", ").orElse("") +
            optionalEquipmentRegCode().map(f -> "equipmentRegCode=" + f + ", ").orElse("") +
            optionalEquipmentRetCode().map(f -> "equipmentRetCode=" + f + ", ").orElse("") +
            optionalEquipmentStatus().map(f -> "equipmentStatus=" + f + ", ").orElse("") +
            optionalEquipmentType().map(f -> "equipmentType=" + f + ", ").orElse("") +
            optionalEquipmentVariety().map(f -> "equipmentVariety=" + f + ", ").orElse("") +
            optionalInsDate().map(f -> "insDate=" + f + ", ").orElse("") +
            optionalInsOrg().map(f -> "insOrg=" + f + ", ").orElse("") +
            optionalInsOrgName().map(f -> "insOrgName=" + f + ", ").orElse("") +
            optionalInsOrgNum().map(f -> "insOrgNum=" + f + ", ").orElse("") +
            optionalInsOrgUnitCode().map(f -> "insOrgUnitCode=" + f + ", ").orElse("") +
            optionalInsRepNum().map(f -> "insRepNum=" + f + ", ").orElse("") +
            optionalManDate().map(f -> "manDate=" + f + ", ").orElse("") +
            optionalManUnitCode().map(f -> "manUnitCode=" + f + ", ").orElse("") +
            optionalManUnitName().map(f -> "manUnitName=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalMnuInsOrgUnitCode().map(f -> "mnuInsOrgUnitCode=" + f + ", ").orElse("") +
            optionalOnServiceDate().map(f -> "onServiceDate=" + f + ", ").orElse("") +
            optionalProUnitCode().map(f -> "proUnitCode=" + f + ", ").orElse("") +
            optionalProdNum().map(f -> "prodNum=" + f + ", ").orElse("") +
            optionalRepUnitDate().map(f -> "repUnitDate=" + f + ", ").orElse("") +
            optionalRepUnitName().map(f -> "repUnitName=" + f + ", ").orElse("") +
            optionalSafetyLevel().map(f -> "safetyLevel=" + f + ", ").orElse("") +
            optionalTestLicNum().map(f -> "testLicNum=" + f + ", ").orElse("") +
            optionalTestUnitCode().map(f -> "testUnitCode=" + f + ", ").orElse("") +
            optionalTestUnitName().map(f -> "testUnitName=" + f + ", ").orElse("") +
            optionalTypeSpec().map(f -> "typeSpec=" + f + ", ").orElse("") +
            optionalUseDate().map(f -> "useDate=" + f + ", ").orElse("") +
            optionalUseRegNum().map(f -> "useRegNum=" + f + ", ").orElse("") +
            optionalUseStatus().map(f -> "useStatus=" + f + ", ").orElse("") +
            optionalUseStatusUpdate().map(f -> "useStatusUpdate=" + f + ", ").orElse("") +
            optionalUseUnitAddr().map(f -> "useUnitAddr=" + f + ", ").orElse("") +
            optionalUseUnitCode().map(f -> "useUnitCode=" + f + ", ").orElse("") +
            optionalUseUnitNum().map(f -> "useUnitNum=" + f + ", ").orElse("") +
            optionalUseUnitSiteAddr().map(f -> "useUnitSiteAddr=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
