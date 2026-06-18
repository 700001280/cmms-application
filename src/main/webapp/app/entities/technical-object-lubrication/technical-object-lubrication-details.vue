<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="technicalObjectLubrication">
        <h2 class="jh-entity-heading" data-cy="technicalObjectLubricationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.detail.title') }}TechnicalObjectLubrication</span>
          {{ technicalObjectLubrication.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.cycleOfInterval') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectLubrication.cycleOfInterval }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.cycleOfRuntime') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectLubrication.cycleOfRuntime }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.description') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectLubrication.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.fillINGQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectLubrication.fillINGQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectLubrication.lubricationPoint') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectLubrication.lubricationPoint }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="technicalObjectLubrication.id"
          :to="{ name: 'TechnicalObjectLubricationEdit', params: { technicalObjectLubricationId: technicalObjectLubrication.id } }"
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

<script lang="ts" src="./technical-object-lubrication-details.component.ts"></script>
