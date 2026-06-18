<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="hazardMitigationActivity">
        <h2 class="jh-entity-heading" data-cy="hazardMitigationActivityDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.detail.title') }}HazardMitigationActivity</span>
          {{ hazardMitigationActivity.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.approval') }}</span>
          </dt>
          <dd>
            <span>{{ hazardMitigationActivity.approval }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.code') }}</span>
          </dt>
          <dd>
            <span>{{ hazardMitigationActivity.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.memo') }}</span>
          </dt>
          <dd>
            <span>{{ hazardMitigationActivity.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.mitigation') }}</span>
          </dt>
          <dd>
            <span>{{ hazardMitigationActivity.mitigation }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.hazardMitigationActivity.template') }}</span>
          </dt>
          <dd>
            <span>{{ hazardMitigationActivity.template }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="hazardMitigationActivity.id"
          :to="{ name: 'HazardMitigationActivityEdit', params: { hazardMitigationActivityId: hazardMitigationActivity.id } }"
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

<script lang="ts" src="./hazard-mitigation-activity-details.component.ts"></script>
