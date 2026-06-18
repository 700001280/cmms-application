<template>
  <div>
    <h2 id="page-heading" data-cy="ReportConfigurationHeading">
      <span id="report-configuration">{{ t$('cmmsApplicationApp.reportConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.reportConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ReportConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-report-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.reportConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && reportConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.reportConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="reportConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="reportConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.reportConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('entityClasses')">
              <span>{{ t$('cmmsApplicationApp.reportConfiguration.entityClasses') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'entityClasses'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameters')">
              <span>{{ t$('cmmsApplicationApp.reportConfiguration.parameters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'parameters'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('cmmsApplicationApp.reportConfiguration.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'title'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="reportConfiguration in reportConfigurations" :key="reportConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ReportConfigurationView', params: { reportConfigurationId: reportConfiguration.id } }">{{
                reportConfiguration.id
              }}</router-link>
            </td>
            <td>{{ reportConfiguration.description }}</td>
            <td>{{ reportConfiguration.entityClasses }}</td>
            <td>{{ reportConfiguration.parameters }}</td>
            <td>{{ reportConfiguration.title }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ReportConfigurationView', params: { reportConfigurationId: reportConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ReportConfigurationEdit', params: { reportConfigurationId: reportConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(reportConfiguration)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                  v-b-modal.removeEntity
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="cmmsApplicationApp.reportConfiguration.delete.question" data-cy="reportConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-reportConfiguration-heading">
          {{ t$('cmmsApplicationApp.reportConfiguration.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-reportConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeReportConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="reportConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./report-configuration.component.ts"></script>
