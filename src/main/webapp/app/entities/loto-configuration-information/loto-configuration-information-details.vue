<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoConfigurationInformation">
        <h2 class="jh-entity-heading" data-cy="lotoConfigurationInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.detail.title') }}LotoConfigurationInformation</span>
          {{ lotoConfigurationInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.lotoCountReminder') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.lotoCountReminder }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.lotoExecution') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.lotoExecution }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.preparation') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.preparation }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.restorationEnergySource') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.restorationEnergySource }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.safetyReminder') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.safetyReminder }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.shutdown') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.shutdown }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.title') }}</span>
          </dt>
          <dd>
            <span>{{ lotoConfigurationInformation.title }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoConfigurationInformation.id"
          :to="{ name: 'LotoConfigurationInformationEdit', params: { lotoConfigurationInformationId: lotoConfigurationInformation.id } }"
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

<script lang="ts" src="./loto-configuration-information-details.component.ts"></script>
