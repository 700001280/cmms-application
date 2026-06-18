<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="measuringType">
        <h2 class="jh-entity-heading" data-cy="measuringTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.measuringType.detail.title') }}MeasuringType</span> {{ measuringType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringType.code') }}</span>
          </dt>
          <dd>
            <span>{{ measuringType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringType.description') }}</span>
          </dt>
          <dd>
            <span>{{ measuringType.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="measuringType.id"
          :to="{ name: 'MeasuringTypeEdit', params: { measuringTypeId: measuringType.id } }"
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

<script lang="ts" src="./measuring-type-details.component.ts"></script>
