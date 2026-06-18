<template>
  <div>
    <h2 id="page-heading" data-cy="PackingMachineStatusHeading">
      <span id="packing-machine-status">{{ t$('cmmsApplicationApp.packingMachineStatus.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.packingMachineStatus.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'PackingMachineStatusCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-packing-machine-status"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.packingMachineStatus.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && packingMachineStatuses?.length === 0">
      <span>{{ t$('cmmsApplicationApp.packingMachineStatus.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="packingMachineStatuses?.length > 0">
      <table class="table table-striped" aria-describedby="packingMachineStatuses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'createdBy'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'createdDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneInLineFive')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneInLineFive') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneInLineFive'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneInLineFour')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneInLineFour') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneInLineFour'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneInLineOne')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneInLineOne') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneInLineOne'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneInLineThree')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneInLineThree') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneInLineThree'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneInLineTwo')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneInLineTwo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneInLineTwo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneOperation')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneOperation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneOperation'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsOneReady')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsOneReady') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsOneReady'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoInLineFive')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoInLineFive') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoInLineFive'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoInLineFour')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoInLineFour') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoInLineFour'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoInLineOne')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoInLineOne') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoInLineOne'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoInLineThree')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoInLineThree') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoInLineThree'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoInLineTwo')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoInLineTwo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoInLineTwo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoOperation')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoOperation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoOperation'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ffsTwoReady')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.ffsTwoReady') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ffsTwoReady'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastModifiedBy'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('cmmsApplicationApp.packingMachineStatus.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastModifiedDate'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="packingMachineStatus in packingMachineStatuses" :key="packingMachineStatus.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'PackingMachineStatusView', params: { packingMachineStatusId: packingMachineStatus.id } }">{{
                packingMachineStatus.id
              }}</router-link>
            </td>
            <td>{{ packingMachineStatus.createdBy }}</td>
            <td>{{ formatDateShort(packingMachineStatus.createdDate) || '' }}</td>
            <td>{{ packingMachineStatus.ffsOneInLineFive }}</td>
            <td>{{ packingMachineStatus.ffsOneInLineFour }}</td>
            <td>{{ packingMachineStatus.ffsOneInLineOne }}</td>
            <td>{{ packingMachineStatus.ffsOneInLineThree }}</td>
            <td>{{ packingMachineStatus.ffsOneInLineTwo }}</td>
            <td>{{ packingMachineStatus.ffsOneOperation }}</td>
            <td>{{ packingMachineStatus.ffsOneReady }}</td>
            <td>{{ packingMachineStatus.ffsTwoInLineFive }}</td>
            <td>{{ packingMachineStatus.ffsTwoInLineFour }}</td>
            <td>{{ packingMachineStatus.ffsTwoInLineOne }}</td>
            <td>{{ packingMachineStatus.ffsTwoInLineThree }}</td>
            <td>{{ packingMachineStatus.ffsTwoInLineTwo }}</td>
            <td>{{ packingMachineStatus.ffsTwoOperation }}</td>
            <td>{{ packingMachineStatus.ffsTwoReady }}</td>
            <td>{{ packingMachineStatus.lastModifiedBy }}</td>
            <td>{{ formatDateShort(packingMachineStatus.lastModifiedDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'PackingMachineStatusView', params: { packingMachineStatusId: packingMachineStatus.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'PackingMachineStatusEdit', params: { packingMachineStatusId: packingMachineStatus.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(packingMachineStatus)"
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
        <span id="cmmsApplicationApp.packingMachineStatus.delete.question" data-cy="packingMachineStatusDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-packingMachineStatus-heading">
          {{ t$('cmmsApplicationApp.packingMachineStatus.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-packingMachineStatus"
            data-cy="entityConfirmDeleteButton"
            @click="removePackingMachineStatus"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="packingMachineStatuses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./packing-machine-status.component.ts"></script>
