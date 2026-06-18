<template>
  <div>
    <h2 id="page-heading" data-cy="MeasuringRecordHeading">
      <span id="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.measuringRecord.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MeasuringRecordCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-measuring-record"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.measuringRecord.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && measuringRecords?.length === 0">
      <span>{{ t$('cmmsApplicationApp.measuringRecord.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="measuringRecords?.length > 0">
      <table class="table table-striped" aria-describedby="measuringRecords">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('booleanValue')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.booleanValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'booleanValue'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('floatValue')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.floatValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'floatValue'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('measuringDate')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.measuringDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'measuringDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('newInstrument')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.newInstrument') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'newInstrument'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('stringValue')">
              <span>{{ t$('cmmsApplicationApp.measuringRecord.stringValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'stringValue'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="measuringRecord in measuringRecords" :key="measuringRecord.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MeasuringRecordView', params: { measuringRecordId: measuringRecord.id } }">{{
                measuringRecord.id
              }}</router-link>
            </td>
            <td>{{ measuringRecord.booleanValue }}</td>
            <td>{{ measuringRecord.description }}</td>
            <td>{{ measuringRecord.floatValue }}</td>
            <td>{{ formatDateShort(measuringRecord.measuringDate) || '' }}</td>
            <td>{{ measuringRecord.newInstrument }}</td>
            <td>{{ measuringRecord.stringValue }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MeasuringRecordView', params: { measuringRecordId: measuringRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MeasuringRecordEdit', params: { measuringRecordId: measuringRecord.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(measuringRecord)"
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
        <span id="cmmsApplicationApp.measuringRecord.delete.question" data-cy="measuringRecordDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-measuringRecord-heading">{{ t$('cmmsApplicationApp.measuringRecord.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-measuringRecord"
            data-cy="entityConfirmDeleteButton"
            @click="removeMeasuringRecord"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="measuringRecords?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./measuring-record.component.ts"></script>
