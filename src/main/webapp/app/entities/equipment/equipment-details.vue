<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="equipment">
        <h2 class="jh-entity-heading" data-cy="equipmentDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.equipment.detail.title') }}Equipment</span> {{ equipment.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.acquiredDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.acquiredDate">{{ formatDateLong(equipment.acquiredDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.constTypeMaterial') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.constTypeMaterial }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.description') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.dimension') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.dimension }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.disposedDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.disposedDate">{{ formatDateLong(equipment.disposedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.drawingNumber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.drawingNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.ehssCritical') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.ehssCritical }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.equipmentStatus') }}</span>
          </dt>
          <dd>
            <span>{{ t$('cmmsApplicationApp.EquipmentStatus.' + equipment.equipmentStatus) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.grossWeight') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.grossWeight }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.localDescription') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.localDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.maintCost') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.maintCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.maintLaborCost') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.maintLaborCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.maintLaborHours') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.maintLaborHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.maintMaterialCost') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.maintMaterialCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.manufactureDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.manufactureDate">{{ formatDateLong(equipment.manufactureDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.memo') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.modelNUmber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.modelNUmber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.onServiceDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.onServiceDate">{{ formatDateLong(equipment.onServiceDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.partNumber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.partNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.regulatory') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.regulatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.rollupCost') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.rollupCost }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.safetyStock') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.safetyStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.setSize') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.setSize }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.tag') }}</span>
          </dt>
          <dd>
            <span>{{ equipment.tag }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.warrantyEndDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.warrantyEndDate">{{ formatDateLong(equipment.warrantyEndDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.equipment.warrantyStartDate') }}</span>
          </dt>
          <dd>
            <span v-if="equipment.warrantyStartDate">{{ formatDateLong(equipment.warrantyStartDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="equipment.id"
          :to="{ name: 'EquipmentEdit', params: { equipmentId: equipment.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./equipment-details.component.ts"></script>
