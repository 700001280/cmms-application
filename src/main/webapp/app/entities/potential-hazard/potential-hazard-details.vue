<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="potentialHazard">
        <h2 class="jh-entity-heading" data-cy="potentialHazardDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.potentialHazard.detail.title') }}PotentialHazard</span> {{ potentialHazard.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.potentialHazard.code') }}</span>
          </dt>
          <dd>
            <span>{{ potentialHazard.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.potentialHazard.description') }}</span>
          </dt>
          <dd>
            <span>{{ potentialHazard.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="potentialHazard.id"
          :to="{ name: 'PotentialHazardEdit', params: { potentialHazardId: potentialHazard.id } }"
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

<script lang="ts" src="./potential-hazard-details.component.ts"></script>
