<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="plantLocation">
        <h2 class="jh-entity-heading" data-cy="plantLocationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.plantLocation.detail.title') }}PlantLocation</span> {{ plantLocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.plantLocation.description') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.plantLocation.location') }}</span>
          </dt>
          <dd>
            <span>{{ plantLocation.location }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="plantLocation.id"
          :to="{ name: 'PlantLocationEdit', params: { plantLocationId: plantLocation.id } }"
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

<script lang="ts" src="./plant-location-details.component.ts"></script>
