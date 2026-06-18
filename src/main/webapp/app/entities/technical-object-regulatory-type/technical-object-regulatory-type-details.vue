<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="technicalObjectRegulatoryType">
        <h2 class="jh-entity-heading" data-cy="technicalObjectRegulatoryTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.detail.title') }}TechnicalObjectRegulatoryType</span>
          {{ technicalObjectRegulatoryType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.code') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectRegulatoryType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.description') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectRegulatoryType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectRegulatoryType.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.root') }}</span>
          </dt>
          <dd>
            <span>{{ technicalObjectRegulatoryType.root }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="technicalObjectRegulatoryType.id"
          :to="{ name: 'TechnicalObjectRegulatoryTypeEdit', params: { technicalObjectRegulatoryTypeId: technicalObjectRegulatoryType.id } }"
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

<script lang="ts" src="./technical-object-regulatory-type-details.component.ts"></script>
