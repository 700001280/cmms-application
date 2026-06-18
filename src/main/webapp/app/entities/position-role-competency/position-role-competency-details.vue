<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="positionRoleCompetency">
        <h2 class="jh-entity-heading" data-cy="positionRoleCompetencyDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.positionRoleCompetency.detail.title') }}PositionRoleCompetency</span>
          {{ positionRoleCompetency.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.positionRoleCompetency.description') }}</span>
          </dt>
          <dd>
            <span>{{ positionRoleCompetency.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.positionRoleCompetency.topic') }}</span>
          </dt>
          <dd>
            <span>{{ positionRoleCompetency.topic }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="positionRoleCompetency.id"
          :to="{ name: 'PositionRoleCompetencyEdit', params: { positionRoleCompetencyId: positionRoleCompetency.id } }"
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

<script lang="ts" src="./position-role-competency-details.component.ts"></script>
