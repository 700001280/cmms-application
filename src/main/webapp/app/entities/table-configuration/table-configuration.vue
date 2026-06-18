<template>
  <div>
    <h2 id="page-heading" data-cy="TableConfigurationHeading">
      <span id="table-configuration">{{ t$('cmmsApplicationApp.tableConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.tableConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'TableConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-table-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && tableConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.tableConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="tableConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="tableConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('classname')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.classname') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'classname'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('displayEnable')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.displayEnable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'displayEnable'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('displayField')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.displayField') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'displayField'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fieldLabel')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldLabel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fieldLabel'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fieldName')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fieldName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fieldOrder')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fieldOrder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('formShowCode')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.formShowCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'formShowCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('layout')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.layout') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'layout'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('roles')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.roles') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'roles'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sortEnable')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.sortEnable') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'sortEnable'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('width')">
              <span>{{ t$('cmmsApplicationApp.tableConfiguration.width') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'width'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="tableConfiguration in tableConfigurations" :key="tableConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'TableConfigurationView', params: { tableConfigurationId: tableConfiguration.id } }">{{
                tableConfiguration.id
              }}</router-link>
            </td>
            <td>{{ tableConfiguration.classname }}</td>
            <td>{{ tableConfiguration.description }}</td>
            <td>{{ tableConfiguration.displayEnable }}</td>
            <td>{{ tableConfiguration.displayField }}</td>
            <td>{{ tableConfiguration.fieldLabel }}</td>
            <td>{{ tableConfiguration.fieldName }}</td>
            <td>{{ tableConfiguration.fieldOrder }}</td>
            <td>{{ tableConfiguration.formShowCode }}</td>
            <td>{{ tableConfiguration.layout }}</td>
            <td>{{ tableConfiguration.roles }}</td>
            <td>{{ tableConfiguration.sortEnable }}</td>
            <td>{{ tableConfiguration.width }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'TableConfigurationView', params: { tableConfigurationId: tableConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'TableConfigurationEdit', params: { tableConfigurationId: tableConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(tableConfiguration)"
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
        <span id="cmmsApplicationApp.tableConfiguration.delete.question" data-cy="tableConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-tableConfiguration-heading">
          {{ t$('cmmsApplicationApp.tableConfiguration.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-tableConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeTableConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="tableConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./table-configuration.component.ts"></script>
