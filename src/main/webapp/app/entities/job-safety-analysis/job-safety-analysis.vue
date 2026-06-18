<template>
  <div>
    <h2 id="page-heading" data-cy="JobSafetyAnalysisHeading">
      <span id="job-safety-analysis">{{ t$('cmmsApplicationApp.jobSafetyAnalysis.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'JobSafetyAnalysisCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-job-safety-analysis"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && jobSafetyAnalyses?.length === 0">
      <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="jobSafetyAnalyses?.length > 0">
      <table class="table table-striped" aria-describedby="jobSafetyAnalyses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('approval')">
              <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.approval') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'approval'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'code'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'memo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stepDescription')">
              <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.stepDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'stepDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('template')">
              <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.template') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'template'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="jobSafetyAnalysis in jobSafetyAnalyses" :key="jobSafetyAnalysis.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'JobSafetyAnalysisView', params: { jobSafetyAnalysisId: jobSafetyAnalysis.id } }">{{
                jobSafetyAnalysis.id
              }}</router-link>
            </td>
            <td>{{ jobSafetyAnalysis.approval }}</td>
            <td>{{ jobSafetyAnalysis.code }}</td>
            <td>{{ jobSafetyAnalysis.memo }}</td>
            <td>{{ jobSafetyAnalysis.stepDescription }}</td>
            <td>{{ jobSafetyAnalysis.template }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'JobSafetyAnalysisView', params: { jobSafetyAnalysisId: jobSafetyAnalysis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'JobSafetyAnalysisEdit', params: { jobSafetyAnalysisId: jobSafetyAnalysis.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(jobSafetyAnalysis)"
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
        <span id="cmmsApplicationApp.jobSafetyAnalysis.delete.question" data-cy="jobSafetyAnalysisDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-jobSafetyAnalysis-heading">{{ t$('cmmsApplicationApp.jobSafetyAnalysis.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-jobSafetyAnalysis"
            data-cy="entityConfirmDeleteButton"
            @click="removeJobSafetyAnalysis"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="jobSafetyAnalyses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./job-safety-analysis.component.ts"></script>
