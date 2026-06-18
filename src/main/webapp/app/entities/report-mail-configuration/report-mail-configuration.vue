<template>
  <div>
    <h2 id="page-heading" data-cy="ReportMailConfigurationHeading">
      <span id="report-mail-configuration">{{ t$('cmmsApplicationApp.reportMailConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ReportMailConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-report-mail-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && reportMailConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="reportMailConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="reportMailConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('attachReport')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.attachReport') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'attachReport'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('classname')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.classname') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'classname'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameters')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.parameters') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'parameters'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sqlQuery')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.sqlQuery') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'sqlQuery'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subreport')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.subreport') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'subreport'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subreportClass')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.subreportClass') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'subreportClass'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('template')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.template') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'template'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('cmmsApplicationApp.reportMailConfiguration.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'title'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="reportMailConfiguration in reportMailConfigurations" :key="reportMailConfiguration.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'ReportMailConfigurationView', params: { reportMailConfigurationId: reportMailConfiguration.id } }"
                >{{ reportMailConfiguration.id }}</router-link
              >
            </td>
            <td>{{ reportMailConfiguration.attachReport }}</td>
            <td>{{ reportMailConfiguration.classname }}</td>
            <td>{{ reportMailConfiguration.description }}</td>
            <td>{{ reportMailConfiguration.parameters }}</td>
            <td>{{ reportMailConfiguration.sqlQuery }}</td>
            <td>{{ reportMailConfiguration.subreport }}</td>
            <td>{{ reportMailConfiguration.subreportClass }}</td>
            <td>{{ reportMailConfiguration.template }}</td>
            <td>{{ reportMailConfiguration.title }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ReportMailConfigurationView', params: { reportMailConfigurationId: reportMailConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ReportMailConfigurationEdit', params: { reportMailConfigurationId: reportMailConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(reportMailConfiguration)"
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
        <span id="cmmsApplicationApp.reportMailConfiguration.delete.question" data-cy="reportMailConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-reportMailConfiguration-heading">
          {{ t$('cmmsApplicationApp.reportMailConfiguration.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-reportMailConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeReportMailConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="reportMailConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./report-mail-configuration.component.ts"></script>
