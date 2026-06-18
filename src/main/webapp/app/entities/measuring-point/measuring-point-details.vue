<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="measuringPoint">
        <h2 class="jh-entity-heading" data-cy="measuringPointDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.measuringPoint.detail.title') }}MeasuringPoint</span> {{ measuringPoint.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringPoint.description') }}</span>
          </dt>
          <dd>
            <span>{{ measuringPoint.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringPoint.location') }}</span>
          </dt>
          <dd>
            <span>{{ measuringPoint.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringPoint.tag') }}</span>
          </dt>
          <dd>
            <span>{{ measuringPoint.tag }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="measuringPoint.id"
          :to="{ name: 'MeasuringPointEdit', params: { measuringPointId: measuringPoint.id } }"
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

<script lang="ts" src="./measuring-point-details.component.ts"></script>
