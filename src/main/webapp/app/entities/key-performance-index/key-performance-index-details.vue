<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="keyPerformanceIndex">
        <h2 class="jh-entity-heading" data-cy="keyPerformanceIndexDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.detail.title') }}KeyPerformanceIndex</span> {{ keyPerformanceIndex.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.denominator') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceIndex.denominator }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.description') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceIndex.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.memo') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceIndex.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.kpiMonth') }}</span>
          </dt>
          <dd>
            <span>{{ t$('cmmsApplicationApp.Month.' + keyPerformanceIndex.kpiMonth) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.numerator') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceIndex.numerator }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceIndex.performance') }}</span>
          </dt>
          <dd>
            <span>{{ keyPerformanceIndex.performance }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="keyPerformanceIndex.id"
          :to="{ name: 'KeyPerformanceIndexEdit', params: { keyPerformanceIndexId: keyPerformanceIndex.id } }"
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

<script lang="ts" src="./key-performance-index-details.component.ts"></script>
