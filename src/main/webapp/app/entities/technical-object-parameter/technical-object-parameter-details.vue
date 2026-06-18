<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="technicalObjectParameter">
        <h2 class="jh-entity-heading" data-cy="technicalObjectParameterDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.detail.title') }}TechnicalObjectParameter</span>
          {{ technicalObjectParameter.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.parameterName') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectParameter.parameterName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.parameterValue') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectParameter.parameterValue }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="technicalObjectParameter.id"
          :to="{ name: 'TechnicalObjectParameterEdit', params: { technicalObjectParameterId: technicalObjectParameter.id } }"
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

<script lang="ts" src="./technical-object-parameter-details.component.ts"></script>
