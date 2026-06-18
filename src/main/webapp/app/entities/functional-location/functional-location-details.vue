<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="functionalLocation">
        <h2 class="jh-entity-heading" data-cy="functionalLocationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.functionalLocation.detail.title') }}FunctionalLocation</span> {{ functionalLocation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.description') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.drawingNumber') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.drawingNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.memo') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.root') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.root }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.tag') }}</span>
          </dt>
          <dd>
            <span>{{ functionalLocation.tag }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="functionalLocation.id"
          :to="{ name: 'FunctionalLocationEdit', params: { functionalLocationId: functionalLocation.id } }"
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

<script lang="ts" src="./functional-location-details.component.ts"></script>
