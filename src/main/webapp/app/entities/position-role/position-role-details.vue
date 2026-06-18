<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="positionRole">
        <h2 class="jh-entity-heading" data-cy="positionRoleDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.positionRole.detail.title') }}PositionRole</span> {{ positionRole.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.positionRole.code') }}</span>
          </dt>
          <dd>
            <span>{{ positionRole.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.positionRole.description') }}</span>
          </dt>
          <dd>
            <span>{{ positionRole.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.positionRole.jobTitle') }}</span>
          </dt>
          <dd>
            <span>{{ positionRole.jobTitle }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="positionRole.id"
          :to="{ name: 'PositionRoleEdit', params: { positionRoleId: positionRole.id } }"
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

<script lang="ts" src="./position-role-details.component.ts"></script>
