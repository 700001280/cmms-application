<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="qualityClassification">
        <h2 class="jh-entity-heading" data-cy="qualityClassificationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.qualityClassification.detail.title') }}QualityClassification</span> {{ qualityClassification.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityClassification.code') }}</span>
          </dt>
          <dd>
            <span>{{ qualityClassification.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityClassification.description') }}</span>
          </dt>
          <dd>
            <span>{{ qualityClassification.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityClassification.memo') }}</span>
          </dt>
          <dd>
            <span>{{ qualityClassification.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="qualityClassification.id"
          :to="{ name: 'QualityClassificationEdit', params: { qualityClassificationId: qualityClassification.id } }"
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

<script lang="ts" src="./quality-classification-details.component.ts"></script>
