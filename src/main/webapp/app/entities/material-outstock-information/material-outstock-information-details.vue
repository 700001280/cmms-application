<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialOutstockInformation">
        <h2 class="jh-entity-heading" data-cy="materialOutstockInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.materialOutstockInformation.detail.title') }}MaterialOutstockInformation</span>
          {{ materialOutstockInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialOutstockInformation.memo') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstockInformation.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialOutstockInformation.outstockDate') }}</span>
          </dt>
          <dd>
            <span v-if="materialOutstockInformation.outstockDate">{{ formatDateLong(materialOutstockInformation.outstockDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialOutstockInformation.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstockInformation.quantity }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialOutstockInformation.id"
          :to="{ name: 'MaterialOutstockInformationEdit', params: { materialOutstockInformationId: materialOutstockInformation.id } }"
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

<script lang="ts" src="./material-outstock-information-details.component.ts"></script>
