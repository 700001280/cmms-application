<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="reportMailConfiguration">
        <h2 class="jh-entity-heading" data-cy="reportMailConfigurationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.detail.title') }}ReportMailConfiguration</span>
          {{ reportMailConfiguration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.attachReport') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.attachReport }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.classname') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.classname }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.description') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.parameters') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.parameters }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.sqlQuery') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.sqlQuery }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.subreport') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.subreport }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.subreportClass') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.subreportClass }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.template') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.template }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.title') }}</span>
          </dt>
          <dd>
            <span>{{ reportMailConfiguration.title }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="reportMailConfiguration.id"
          :to="{ name: 'ReportMailConfigurationEdit', params: { reportMailConfigurationId: reportMailConfiguration.id } }"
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

<script lang="ts" src="./report-mail-configuration-details.component.ts"></script>
