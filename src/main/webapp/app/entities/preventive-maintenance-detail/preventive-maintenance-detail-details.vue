<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="preventiveMaintenanceDetail">
        <h2 class="jh-entity-heading" data-cy="preventiveMaintenanceDetailDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.detail.title') }}PreventiveMaintenanceDetail</span>
          {{ preventiveMaintenanceDetail.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.baseRuntime') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.baseRuntime }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.description') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.method') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.method }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.runtimeCycle') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.runtimeCycle }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.singleCycle') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.singleCycle }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.standard') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.standard }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.tool') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenanceDetail.tool }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="preventiveMaintenanceDetail.id"
          :to="{ name: 'PreventiveMaintenanceDetailEdit', params: { preventiveMaintenanceDetailId: preventiveMaintenanceDetail.id } }"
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

<script lang="ts" src="./preventive-maintenance-detail-details.component.ts"></script>
