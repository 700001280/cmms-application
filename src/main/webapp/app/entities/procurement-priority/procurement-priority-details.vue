<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="procurementPriority">
        <h2 class="jh-entity-heading" data-cy="procurementPriorityDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.procurementPriority.detail.title') }}ProcurementPriority</span> {{ procurementPriority.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.procurementPriority.description') }}</span>
          </dt>
          <dd>
            <span>{{ procurementPriority.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.procurementPriority.type') }}</span>
          </dt>
          <dd>
            <span>{{ procurementPriority.type }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="procurementPriority.id"
          :to="{ name: 'ProcurementPriorityEdit', params: { procurementPriorityId: procurementPriority.id } }"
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

<script lang="ts" src="./procurement-priority-details.component.ts"></script>
