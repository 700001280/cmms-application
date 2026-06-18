<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="labelTemplateInformation">
        <h2 class="jh-entity-heading" data-cy="labelTemplateInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.labelTemplateInformation.detail.title') }}LabelTemplateInformation</span>
          {{ labelTemplateInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.labelTemplateInformation.labelDesc') }}</span>
          </dt>
          <dd>
            <span>{{ labelTemplateInformation.labelDesc }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.labelTemplateInformation.labelSample') }}</span>
          </dt>
          <dd>
            <span>{{ labelTemplateInformation.labelSample }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.labelTemplateInformation.labelTemplate') }}</span>
          </dt>
          <dd>
            <span>{{ labelTemplateInformation.labelTemplate }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.labelTemplateInformation.labelType') }}</span>
          </dt>
          <dd>
            <span>{{ labelTemplateInformation.labelType }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="labelTemplateInformation.id"
          :to="{ name: 'LabelTemplateInformationEdit', params: { labelTemplateInformationId: labelTemplateInformation.id } }"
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

<script lang="ts" src="./label-template-information-details.component.ts"></script>
