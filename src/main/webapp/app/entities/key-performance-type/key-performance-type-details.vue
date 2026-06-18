<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="keyPerformanceType">
        <h2 class="jh-entity-heading" data-cy="keyPerformanceTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.keyPerformanceType.detail.title') }}KeyPerformanceType</span> {{ keyPerformanceType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceType.code') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceType.description') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceType.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="keyPerformanceType.id"
          :to="{ name: 'KeyPerformanceTypeEdit', params: { keyPerformanceTypeId: keyPerformanceType.id } }"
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

<script lang="ts" src="./key-performance-type-details.component.ts"></script>
