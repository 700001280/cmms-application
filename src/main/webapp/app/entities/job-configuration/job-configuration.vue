<template>
  <div>
    <h2 id="page-heading" data-cy="JobConfigurationHeading">
      <span id="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.jobConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'JobConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-job-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.jobConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && jobConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.jobConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="jobConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="jobConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('cron')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.cron') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'cron'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('enable')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.enable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'enable'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('endDate')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.endDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'endDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('jobGroup')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.jobGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'jobGroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('jobName')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.jobName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'jobName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('jobType')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.jobType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'jobType'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('startDate')">
              <span>{{ t$('cmmsApplicationApp.jobConfiguration.startDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'startDate'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="jobConfiguration in jobConfigurations" :key="jobConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'JobConfigurationView', params: { jobConfigurationId: jobConfiguration.id } }">{{
                jobConfiguration.id
              }}</router-link>
            </td>
            <td>{{ jobConfiguration.cron }}</td>
            <td>{{ jobConfiguration.description }}</td>
            <td>{{ jobConfiguration.enable }}</td>
            <td>{{ formatDateShort(jobConfiguration.endDate) || '' }}</td>
            <td>{{ jobConfiguration.jobGroup }}</td>
            <td>{{ jobConfiguration.jobName }}</td>
            <td>{{ jobConfiguration.jobType }}</td>
            <td>{{ formatDateShort(jobConfiguration.startDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'JobConfigurationView', params: { jobConfigurationId: jobConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'JobConfigurationEdit', params: { jobConfigurationId: jobConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(jobConfiguration)"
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
        <span id="cmmsApplicationApp.jobConfiguration.delete.question" data-cy="jobConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-jobConfiguration-heading">{{ t$('cmmsApplicationApp.jobConfiguration.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-jobConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeJobConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="jobConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./job-configuration.component.ts"></script>
