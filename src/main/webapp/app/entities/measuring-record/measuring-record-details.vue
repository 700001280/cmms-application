<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="measuringRecord">
        <h2 class="jh-entity-heading" data-cy="measuringRecordDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.measuringRecord.detail.title') }}MeasuringRecord</span> {{ measuringRecord.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.booleanValue') }}</span>
          </dt>
          <dd>
            <span>{{ measuringRecord.booleanValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.description') }}</span>
          </dt>
          <dd>
            <span>{{ measuringRecord.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.floatValue') }}</span>
          </dt>
          <dd>
            <span>{{ measuringRecord.floatValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.measuringDate') }}</span>
          </dt>
          <dd>
            <span v-if="measuringRecord.measuringDate">{{ formatDateLong(measuringRecord.measuringDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.newInstrument') }}</span>
          </dt>
          <dd>
            <span>{{ measuringRecord.newInstrument }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.stringValue') }}</span>
          </dt>
          <dd>
            <span>{{ measuringRecord.stringValue }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="measuringRecord.id"
          :to="{ name: 'MeasuringRecordEdit', params: { measuringRecordId: measuringRecord.id } }"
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

<script lang="ts" src="./measuring-record-details.component.ts"></script>
