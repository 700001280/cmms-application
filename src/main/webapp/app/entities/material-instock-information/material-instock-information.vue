<template>
  <div>
    <h2 id="page-heading" data-cy="MaterialInstockInformationHeading">
      <span id="material-instock-information">{{ t$('cmmsApplicationApp.materialInstockInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.materialInstockInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MaterialInstockInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-material-instock-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.materialInstockInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && materialInstockInformations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.materialInstockInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="materialInstockInformations?.length > 0">
      <table class="table table-striped" aria-describedby="materialInstockInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expirationDate')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.expirationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'expirationDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('goodReceiveNumber')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.goodReceiveNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'goodReceiveNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('instockDate')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.instockDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'instockDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'memo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('outstockedQuantity')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.outstockedQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'outstockedQuantity'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('cmmsApplicationApp.materialInstockInformation.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'quantity'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="materialInstockInformation in materialInstockInformations" :key="materialInstockInformation.id" data-cy="entityTable">
            <td>
              <router-link
                :to="{ name: 'MaterialInstockInformationView', params: { materialInstockInformationId: materialInstockInformation.id } }"
                >{{ materialInstockInformation.id }}</router-link
              >
            </td>
            <td>{{ formatDateShort(materialInstockInformation.expirationDate) || '' }}</td>
            <td>{{ materialInstockInformation.goodReceiveNumber }}</td>
            <td>{{ formatDateShort(materialInstockInformation.instockDate) || '' }}</td>
            <td>{{ materialInstockInformation.memo }}</td>
            <td>{{ materialInstockInformation.outstockedQuantity }}</td>
            <td>{{ materialInstockInformation.quantity }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MaterialInstockInformationView', params: { materialInstockInformationId: materialInstockInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MaterialInstockInformationEdit', params: { materialInstockInformationId: materialInstockInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(materialInstockInformation)"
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
        <span id="cmmsApplicationApp.materialInstockInformation.delete.question" data-cy="materialInstockInformationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-materialInstockInformation-heading">
          {{ t$('cmmsApplicationApp.materialInstockInformation.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-materialInstockInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeMaterialInstockInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="materialInstockInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./material-instock-information.component.ts"></script>
