<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="preventiveMaintenancePlan">
        <h2 class="jh-entity-heading" data-cy="preventiveMaintenancePlanDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.preventiveMaintenancePlan.detail.title') }}PreventiveMaintenancePlan</span>
          {{ preventiveMaintenancePlan.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenancePlan.baseRuntime') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenancePlan.baseRuntime }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenancePlan.description') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenancePlan.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenancePlan.serialNumber') }}</span>
          </dt>
          <dd>
            <span>{{ preventiveMaintenancePlan.serialNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.preventiveMaintenancePlan.startDate') }}</span>
          </dt>
          <dd>
            <span v-if="preventiveMaintenancePlan.startDate">{{ formatDateLong(preventiveMaintenancePlan.startDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="preventiveMaintenancePlan.id"
          :to="{ name: 'PreventiveMaintenancePlanEdit', params: { preventiveMaintenancePlanId: preventiveMaintenancePlan.id } }"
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

<script lang="ts" src="./preventive-maintenance-plan-details.component.ts"></script>
