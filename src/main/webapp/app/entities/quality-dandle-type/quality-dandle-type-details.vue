<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="qualityDandleType">
        <h2 class="jh-entity-heading" data-cy="qualityDandleTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.qualityDandleType.detail.title') }}QualityDandleType</span> {{ qualityDandleType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityDandleType.code') }}</span>
          </dt>
          <dd>
            <span>{{ qualityDandleType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityDandleType.description') }}</span>
          </dt>
          <dd>
            <span>{{ qualityDandleType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.qualityDandleType.memo') }}</span>
          </dt>
          <dd>
            <span>{{ qualityDandleType.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="qualityDandleType.id"
          :to="{ name: 'QualityDandleTypeEdit', params: { qualityDandleTypeId: qualityDandleType.id } }"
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

<script lang="ts" src="./quality-dandle-type-details.component.ts"></script>
