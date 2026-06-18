<template>
  <div>
    <h2 id="page-heading" data-cy="LotoConfigurationInformationHeading">
      <span id="loto-configuration-information">{{ t$('cmmsApplicationApp.lotoConfigurationInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LotoConfigurationInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-loto-configuration-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lotoConfigurationInformations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lotoConfigurationInformations?.length > 0">
      <table class="table table-striped" aria-describedby="lotoConfigurationInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoCountReminder')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.lotoCountReminder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lotoCountReminder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lotoExecution')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.lotoExecution') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lotoExecution'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('preparation')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.preparation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'preparation'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('restorationEnergySource')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.restorationEnergySource') }}</span>
              <jhi-sort-indicator
                :current-order="propOrder"
                :reverse="reverse"
                :field-name="'restorationEnergySource'"
              ></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyReminder')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.safetyReminder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'safetyReminder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shutdown')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.shutdown') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'shutdown'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('cmmsApplicationApp.lotoConfigurationInformation.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'title'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr
            v-for="lotoConfigurationInformation in lotoConfigurationInformations"
            :key="lotoConfigurationInformation.id"
            data-cy="entityTable"
          >
            <td>
              <router-link
                :to="{
                  name: 'LotoConfigurationInformationView',
                  params: { lotoConfigurationInformationId: lotoConfigurationInformation.id },
                }"
                >{{ lotoConfigurationInformation.id }}</router-link
              >
            </td>
            <td>{{ lotoConfigurationInformation.lotoCountReminder }}</td>
            <td>{{ lotoConfigurationInformation.lotoExecution }}</td>
            <td>{{ lotoConfigurationInformation.preparation }}</td>
            <td>{{ lotoConfigurationInformation.restorationEnergySource }}</td>
            <td>{{ lotoConfigurationInformation.safetyReminder }}</td>
            <td>{{ lotoConfigurationInformation.shutdown }}</td>
            <td>{{ lotoConfigurationInformation.title }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{
                    name: 'LotoConfigurationInformationView',
                    params: { lotoConfigurationInformationId: lotoConfigurationInformation.id },
                  }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{
                    name: 'LotoConfigurationInformationEdit',
                    params: { lotoConfigurationInformationId: lotoConfigurationInformation.id },
                  }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(lotoConfigurationInformation)"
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
        <span
          id="cmmsApplicationApp.lotoConfigurationInformation.delete.question"
          data-cy="lotoConfigurationInformationDeleteDialogHeading"
          >{{ t$('entity.delete.title') }}</span
        >
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lotoConfigurationInformation-heading">
          {{ t$('cmmsApplicationApp.lotoConfigurationInformation.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lotoConfigurationInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeLotoConfigurationInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lotoConfigurationInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./loto-configuration-information.component.ts"></script>
