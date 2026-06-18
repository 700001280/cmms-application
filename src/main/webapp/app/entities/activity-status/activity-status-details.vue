<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="activityStatus">
        <h2 class="jh-entity-heading" data-cy="activityStatusDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.activityStatus.detail.title') }}ActivityStatus</span> {{ activityStatus.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.activityStatus.code') }}</span>
          </dt>
          <dd>
            <span>{{ activityStatus.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activityStatus.description') }}</span>
          </dt>
          <dd>
            <span>{{ activityStatus.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="activityStatus.id"
          :to="{ name: 'ActivityStatusEdit', params: { activityStatusId: activityStatus.id } }"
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

<script lang="ts" src="./activity-status-details.component.ts"></script>
