<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="lotoLabelInformation">
        <h2 class="jh-entity-heading" data-cy="lotoLabelInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.detail.title') }}LotoLabelInformation</span> {{ lotoLabelInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.lastWorkProcess') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.lastWorkProcess }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.lastWorkProcessComment') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.lastWorkProcessComment }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.location') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.location }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.lotoTag') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.lotoTag }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.nextAuditDate') }}</span>
          </dt>
          <dd>
            <span v-if="lotoLabelInformation.nextAuditDate">{{ formatDateLong(lotoLabelInformation.nextAuditDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.note') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.note }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.oldEquipmentDescription') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.oldEquipmentDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.oldEquipmentTag') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.oldEquipmentTag }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.lotoLabelInformation.oldLotoTag') }}</span>
          </dt>
          <dd>
            <span>{{ lotoLabelInformation.oldLotoTag }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="lotoLabelInformation.id"
          :to="{ name: 'LotoLabelInformationEdit', params: { lotoLabelInformationId: lotoLabelInformation.id } }"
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

<script lang="ts" src="./loto-label-information-details.component.ts"></script>
