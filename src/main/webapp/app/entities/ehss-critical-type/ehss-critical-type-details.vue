<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="ehssCriticalType">
        <h2 class="jh-entity-heading" data-cy="ehssCriticalTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.ehssCriticalType.detail.title') }}EhssCriticalType</span> {{ ehssCriticalType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.ehssCriticalType.category') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.category }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.ehssCriticalType.description') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.ehssCriticalType.riskMatrix') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.riskMatrix }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.ehssCriticalType.root') }}</span>
          </dt>
          <dd>
            <span>{{ ehssCriticalType.root }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="ehssCriticalType.id"
          :to="{ name: 'EhssCriticalTypeEdit', params: { ehssCriticalTypeId: ehssCriticalType.id } }"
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

<script lang="ts" src="./ehss-critical-type-details.component.ts"></script>
