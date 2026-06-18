<template>
  <div>
    <h2 id="page-heading" data-cy="TechnicalObjectParameterHeading">
      <span id="technical-object-parameter">{{ t$('cmmsApplicationApp.technicalObjectParameter.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'TechnicalObjectParameterCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-technical-object-parameter"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && technicalObjectParameters?.length === 0">
      <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="technicalObjectParameters?.length > 0">
      <table class="table table-striped" aria-describedby="technicalObjectParameters">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameterName')">
              <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.parameterName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'parameterName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('parameterValue')">
              <span>{{ t$('cmmsApplicationApp.technicalObjectParameter.parameterValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'parameterValue'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="technicalObjectParameter in technicalObjectParameters" :key="technicalObjectParameter.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'TechnicalObjectParameterView', params: { technicalObjectParameterId: technicalObjectParameter.id } }"
                >{{ technicalObjectParameter.id }}</router-link
              >
            </td>
            <td>{{ technicalObjectParameter.parameterName }}</td>
            <td>{{ technicalObjectParameter.parameterValue }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'TechnicalObjectParameterView', params: { technicalObjectParameterId: technicalObjectParameter.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'TechnicalObjectParameterEdit', params: { technicalObjectParameterId: technicalObjectParameter.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(technicalObjectParameter)"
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
        <span id="cmmsApplicationApp.technicalObjectParameter.delete.question" data-cy="technicalObjectParameterDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-technicalObjectParameter-heading">
          {{ t$('cmmsApplicationApp.technicalObjectParameter.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-technicalObjectParameter"
            data-cy="entityConfirmDeleteButton"
            @click="removeTechnicalObjectParameter"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="technicalObjectParameters?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./technical-object-parameter.component.ts"></script>
