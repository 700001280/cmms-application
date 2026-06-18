<template>
  <div>
    <h2 id="page-heading" data-cy="KeyPerformanceDefineHeading">
      <span id="key-performance-define">{{ t$('cmmsApplicationApp.keyPerformanceDefine.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'KeyPerformanceDefineCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-key-performance-define"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && keyPerformanceDefines?.length === 0">
      <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="keyPerformanceDefines?.length > 0">
      <table class="table table-striped" aria-describedby="keyPerformanceDefines">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataFrom')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.dataFrom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'dataFrom'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dataOwner')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.dataOwner') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'dataOwner'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('defineDescription')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.defineDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'defineDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('monthScoreDefine')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.monthScoreDefine') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'monthScoreDefine'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('percent')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.percent') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'percent'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('performanceWeight')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.performanceWeight') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'performanceWeight'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('performanceYear')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.performanceYear') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'performanceYear'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'serialNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('yearTodayScoreDefine')">
              <span>{{ t$('cmmsApplicationApp.keyPerformanceDefine.yearTodayScoreDefine') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'yearTodayScoreDefine'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="keyPerformanceDefine in keyPerformanceDefines" :key="keyPerformanceDefine.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'KeyPerformanceDefineView', params: { keyPerformanceDefineId: keyPerformanceDefine.id } }">{{
                keyPerformanceDefine.id
              }}</router-link>
            </td>
            <td>{{ keyPerformanceDefine.dataFrom }}</td>
            <td>{{ keyPerformanceDefine.dataOwner }}</td>
            <td>{{ keyPerformanceDefine.defineDescription }}</td>
            <td>{{ keyPerformanceDefine.monthScoreDefine }}</td>
            <td>{{ keyPerformanceDefine.percent }}</td>
            <td>{{ keyPerformanceDefine.performanceWeight }}</td>
            <td>{{ keyPerformanceDefine.performanceYear }}</td>
            <td>{{ keyPerformanceDefine.serialNumber }}</td>
            <td>{{ keyPerformanceDefine.yearTodayScoreDefine }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'KeyPerformanceDefineView', params: { keyPerformanceDefineId: keyPerformanceDefine.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'KeyPerformanceDefineEdit', params: { keyPerformanceDefineId: keyPerformanceDefine.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(keyPerformanceDefine)"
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
        <span id="cmmsApplicationApp.keyPerformanceDefine.delete.question" data-cy="keyPerformanceDefineDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-keyPerformanceDefine-heading">
          {{ t$('cmmsApplicationApp.keyPerformanceDefine.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-keyPerformanceDefine"
            data-cy="entityConfirmDeleteButton"
            @click="removeKeyPerformanceDefine"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="keyPerformanceDefines?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./key-performance-define.component.ts"></script>
