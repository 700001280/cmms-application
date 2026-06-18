<template>
  <div>
    <b-dropdown-item to="/abc-indicator">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.abcIndicator') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/fixed-asset">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.fixedAsset') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/asset-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.assetType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/bill-of-material">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.billOfMaterial') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/depreciation-time">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.depreciationTime') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/depreciation-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.depreciationType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/ehss-critical-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.ehssCriticalType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/equipment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.equipment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/functional-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.functionalLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/measuring-point">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.measuringPoint') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/measuring-record">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.measuringRecord') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/measuring-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.measuringType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/object-damage">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.objectDamage') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/object-damage-cause">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.objectDamageCause') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/object-failure-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.objectFailureInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/object-failure-part-code">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.objectFailurePartCode') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/operation-relationship">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.operationRelationship') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/plant-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.plantLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/plant-section">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.plantSection') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/preventive-maintenance-detail">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.preventiveMaintenanceDetail') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/preventive-maintenance-plan">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.preventiveMaintenancePlan') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/process-medium">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.processMedium') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/refurbished-part-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.refurbishedPartStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/special-equipment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.specialEquipment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-downtime-code">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectDowntimeCode') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-lubrication">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectLubrication') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-parameter">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectParameter') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-regulatory-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectRegulatoryType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/technical-object-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.technicalObjectType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/currency">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.currency') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/unit-of-measure">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.unitOfMeasure') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/archive-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.archiveType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/book-classification">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.bookClassification') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/documentation">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/documentation-library">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentationLibrary') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/documentation-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.documentationType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/standard-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.standardType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/training-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.trainingType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/calculation-method">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.calculationMethod') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/development-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.developmentType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/key-performance-class">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.keyPerformanceClass') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/key-performance-define">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.keyPerformanceDefine') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/key-performance-define-detail">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.keyPerformanceDefineDetail') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/key-performance-index">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.keyPerformanceIndex') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/key-performance-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.keyPerformanceType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/order-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.orderInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/label-print-historical">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.labelPrintHistorical') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/label-template-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.labelTemplateInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-dictionary">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialDictionary') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-discipline">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialDiscipline') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-instock-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInstockCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-instock-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInstockInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-instock-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInstockType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-inventory">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialInventory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-outstock-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialOutstockInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-outstock-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialOutstockType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/material-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.materialType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/procurement-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.procurementCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/procurement-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.procurementInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/procurement-priority">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.procurementPriority') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/service-dictionary">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.serviceDictionary') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/storage-location">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.storageLocation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/unspsc-code">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.unspscCode') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/warehouse">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.warehouse') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/competency-level">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.competencyLevel') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/cost-center">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.costCenter') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/job-grade">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.jobGrade') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/organization">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.organization') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/department">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.department') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/employee">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.employee') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/employee-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.employeeType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/position-role">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.positionRole') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/position-role-competency">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.positionRoleCompetency') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/packing-machine-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.packingMachineStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-line">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productLine') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/product-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.productType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/screw-shaft-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.screwShaftType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/shift-plan">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.shiftPlan') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/quality-classification">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.qualityClassification') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/quality-dandle-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.qualityDandleType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/job-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.jobConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/language-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.languageConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/mail-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.mailConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/report-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.reportConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/report-mail-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.reportMailConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/schedule-job-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.scheduleJobType') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/subsystem-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.subsystemConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/table-configuration">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.tableConfiguration') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/training-course">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.trainingCourse') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/training-matrix">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.trainingMatrix') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/activity">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.activity') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/activity-category">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.activityCategory') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/activity-initiator">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.activityInitiator') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/activity-priority">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.activityPriority') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/activity-status">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.activityStatus') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/general-work-permit">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.generalWorkPermit') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/hazard-mitigation-activity">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.hazardMitigationActivity') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/job-safety-analysis">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.jobSafetyAnalysis') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-configuration-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoConfigurationInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-label-information">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoLabelInformation') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/loto-source-detail">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.lotoSourceDetail') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/permit-safety-check">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.permitSafetyCheck') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/personal-protective-equipment">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.personalProtectiveEquipment') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/potential-hazard">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.potentialHazard') }}</span>
    </b-dropdown-item>
    <b-dropdown-item to="/work-permit-type">
      <font-awesome-icon icon="asterisk" />
      <span>{{ t$('global.menu.entities.workPermitType') }}</span>
    </b-dropdown-item>
    <!-- jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here -->
  </div>
</template>

<script lang="ts" src="./entities-menu.component.ts"></script>
