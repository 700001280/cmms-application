<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="objectFailureInformation">
        <h2 class="jh-entity-heading" data-cy="objectFailureInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.objectFailureInformation.detail.title') }}ObjectFailureInformation</span>
          {{ objectFailureInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailureInformation.directCause') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailureInformation.directCause }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailureInformation.influence') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailureInformation.influence }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailureInformation.rootCause') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailureInformation.rootCause }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailureInformation.solution') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailureInformation.solution }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailureInformation.suggestion') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailureInformation.suggestion }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="objectFailureInformation.id"
          :to="{ name: 'ObjectFailureInformationEdit', params: { objectFailureInformationId: objectFailureInformation.id } }"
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

<script lang="ts" src="./object-failure-information-details.component.ts"></script>
