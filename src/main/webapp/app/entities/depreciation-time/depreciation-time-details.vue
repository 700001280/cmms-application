<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="depreciationTime">
        <h2 class="jh-entity-heading" data-cy="depreciationTimeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.depreciationTime.detail.title') }}DepreciationTime</span> {{ depreciationTime.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.depreciationTime.code') }}</span>
          </dt>
          <dd>
            <span>{{ depreciationTime.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.depreciationTime.description') }}</span>
          </dt>
          <dd>
            <span>{{ depreciationTime.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="depreciationTime.id"
          :to="{ name: 'DepreciationTimeEdit', params: { depreciationTimeId: depreciationTime.id } }"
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

<script lang="ts" src="./depreciation-time-details.component.ts"></script>
