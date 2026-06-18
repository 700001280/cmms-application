<template>
  <div>
    <h2 id="page-heading" data-cy="LotoSourceDetailHeading">
      <span id="loto-source-detail">{{ t$('cmmsApplicationApp.lotoSourceDetail.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LotoSourceDetailCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-loto-source-detail"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && lotoSourceDetails?.length === 0">
      <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="lotoSourceDetails?.length > 0">
      <table class="table table-striped" aria-describedby="lotoSourceDetails">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dimension')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.dimension') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'dimension'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isolatePointTag')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.isolatePointTag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'isolatePointTag'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'location'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('method')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.method') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'method'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('note')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.note') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'note'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('oldSourceTag')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.oldSourceTag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'oldSourceTag'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('releaseEnergy')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.releaseEnergy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'releaseEnergy'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('returnServiceOrder')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.returnServiceOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'returnServiceOrder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('verification')">
              <span>{{ t$('cmmsApplicationApp.lotoSourceDetail.verification') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'verification'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="lotoSourceDetail in lotoSourceDetails" :key="lotoSourceDetail.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LotoSourceDetailView', params: { lotoSourceDetailId: lotoSourceDetail.id } }">{{
                lotoSourceDetail.id
              }}</router-link>
            </td>
            <td>{{ lotoSourceDetail.dimension }}</td>
            <td>{{ lotoSourceDetail.isolatePointTag }}</td>
            <td>{{ lotoSourceDetail.location }}</td>
            <td>{{ lotoSourceDetail.method }}</td>
            <td>{{ lotoSourceDetail.note }}</td>
            <td>{{ lotoSourceDetail.oldSourceTag }}</td>
            <td>{{ lotoSourceDetail.releaseEnergy }}</td>
            <td>{{ lotoSourceDetail.returnServiceOrder }}</td>
            <td>{{ lotoSourceDetail.verification }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LotoSourceDetailView', params: { lotoSourceDetailId: lotoSourceDetail.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LotoSourceDetailEdit', params: { lotoSourceDetailId: lotoSourceDetail.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(lotoSourceDetail)"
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
        <span id="cmmsApplicationApp.lotoSourceDetail.delete.question" data-cy="lotoSourceDetailDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-lotoSourceDetail-heading">{{ t$('cmmsApplicationApp.lotoSourceDetail.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-lotoSourceDetail"
            data-cy="entityConfirmDeleteButton"
            @click="removeLotoSourceDetail"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="lotoSourceDetails?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./loto-source-detail.component.ts"></script>
