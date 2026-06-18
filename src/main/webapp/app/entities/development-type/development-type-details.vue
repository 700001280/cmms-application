<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="developmentType">
        <h2 class="jh-entity-heading" data-cy="developmentTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.developmentType.detail.title') }}DevelopmentType</span> {{ developmentType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.developmentType.code') }}</span>
          </dt>
          <dd>
            <span>{{ developmentType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.developmentType.description') }}</span>
          </dt>
          <dd>
            <span>{{ developmentType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.developmentType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ developmentType.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="developmentType.id"
          :to="{ name: 'DevelopmentTypeEdit', params: { developmentTypeId: developmentType.id } }"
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

<script lang="ts" src="./development-type-details.component.ts"></script>
