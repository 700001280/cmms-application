<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="activityInitiator">
        <h2 class="jh-entity-heading" data-cy="activityInitiatorDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.activityInitiator.detail.title') }}ActivityInitiator</span> {{ activityInitiator.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.activityInitiator.code') }}</span>
          </dt>
          <dd>
            <span>{{ activityInitiator.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activityInitiator.description') }}</span>
          </dt>
          <dd>
            <span>{{ activityInitiator.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activityInitiator.showEnable') }}</span>
          </dt>
          <dd>
            <span>{{ activityInitiator.showEnable }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="activityInitiator.id"
          :to="{ name: 'ActivityInitiatorEdit', params: { activityInitiatorId: activityInitiator.id } }"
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

<script lang="ts" src="./activity-initiator-details.component.ts"></script>
