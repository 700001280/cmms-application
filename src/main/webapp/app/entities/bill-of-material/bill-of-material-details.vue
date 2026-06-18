<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="billOfMaterial">
        <h2 class="jh-entity-heading" data-cy="billOfMaterialDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.billOfMaterial.detail.title') }}BillOfMaterial</span> {{ billOfMaterial.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.constTypeMaterial') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.constTypeMaterial }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.description') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.dimension') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.dimension }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.drawingNumber') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.drawingNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.ehssCritical') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.ehssCritical }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.grossWeight') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.grossWeight }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.localDescription') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.localDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.modelNumber') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.modelNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.partNumber') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.partNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.regulatory') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.regulatory }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.safetyStock') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.safetyStock }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.setSize') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.setSize }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.billOfMaterial.tag') }}</span>
          </dt>
          <dd>
            <span>{{ billOfMaterial.tag }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="billOfMaterial.id"
          :to="{ name: 'BillOfMaterialEdit', params: { billOfMaterialId: billOfMaterial.id } }"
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

<script lang="ts" src="./bill-of-material-details.component.ts"></script>
