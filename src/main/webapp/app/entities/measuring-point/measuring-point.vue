<template>
  <div>
    <h2 id="page-heading" data-cy="MeasuringPointHeading">
      <span id="measuring-point">{{ t$('cmmsApplicationApp.measuringPoint.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.measuringPoint.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MeasuringPointCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-measuring-point"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.measuringPoint.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && measuringPoints?.length === 0">
      <span>{{ t$('cmmsApplicationApp.measuringPoint.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="measuringPoints?.length > 0">
      <table class="table table-striped" aria-describedby="measuringPoints">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.measuringPoint.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('cmmsApplicationApp.measuringPoint.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'location'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tag')">
              <span>{{ t$('cmmsApplicationApp.measuringPoint.tag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'tag'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="measuringPoint in measuringPoints" :key="measuringPoint.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MeasuringPointView', params: { measuringPointId: measuringPoint.id } }">{{
                measuringPoint.id
              }}</router-link>
            </td>
            <td>{{ measuringPoint.description }}</td>
            <td>{{ measuringPoint.location }}</td>
            <td>{{ measuringPoint.tag }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MeasuringPointView', params: { measuringPointId: measuringPoint.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MeasuringPointEdit', params: { measuringPointId: measuringPoint.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(measuringPoint)"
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
        <span id="cmmsApplicationApp.measuringPoint.delete.question" data-cy="measuringPointDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-measuringPoint-heading">{{ t$('cmmsApplicationApp.measuringPoint.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-measuringPoint"
            data-cy="entityConfirmDeleteButton"
            @click="removeMeasuringPoint"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="measuringPoints?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./measuring-point.component.ts"></script>
