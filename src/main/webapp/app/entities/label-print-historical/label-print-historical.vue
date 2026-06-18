<template>
  <div>
    <h2 id="page-heading" data-cy="LabelPrintHistoricalHeading">
      <span id="label-print-historical">{{ t$('cmmsApplicationApp.labelPrintHistorical.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LabelPrintHistoricalCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-label-print-historical"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && labelPrintHistoricals?.length === 0">
      <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="labelPrintHistoricals?.length > 0">
      <table class="table table-striped" aria-describedby="labelPrintHistoricals">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mrpController')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.mrpController') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mrpController'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('barcodeMessage')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.barcodeMessage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'barcodeMessage'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('color')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.color') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'color'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdBy')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.createdBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'createdBy'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('createdDate')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.createdDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'createdDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grade')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.grade') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'grade'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelText')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.labelText') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'labelText'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedBy')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.lastModifiedBy') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastModifiedBy'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModifiedDate')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.lastModifiedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastModifiedDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processOrder')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.processOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'processOrder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productBatch')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.productBatch') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productBatch'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterial')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.productMaterial') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productMaterial'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterialDesc')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.productMaterialDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productMaterialDesc'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroup')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.recipeGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'recipeGroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroupDesc')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.recipeGroupDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'recipeGroupDesc'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'serialNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sublotNumber')">
              <span>{{ t$('cmmsApplicationApp.labelPrintHistorical.sublotNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'sublotNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="labelPrintHistorical in labelPrintHistoricals" :key="labelPrintHistorical.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LabelPrintHistoricalView', params: { labelPrintHistoricalId: labelPrintHistorical.id } }">{{
                labelPrintHistorical.id
              }}</router-link>
            </td>
            <td>{{ labelPrintHistorical.mrpController }}</td>
            <td>{{ labelPrintHistorical.barcodeMessage }}</td>
            <td>{{ labelPrintHistorical.color }}</td>
            <td>{{ labelPrintHistorical.createdBy }}</td>
            <td>{{ formatDateShort(labelPrintHistorical.createdDate) || '' }}</td>
            <td>{{ labelPrintHistorical.grade }}</td>
            <td>{{ labelPrintHistorical.labelText }}</td>
            <td>{{ labelPrintHistorical.lastModifiedBy }}</td>
            <td>{{ formatDateShort(labelPrintHistorical.lastModifiedDate) || '' }}</td>
            <td>{{ labelPrintHistorical.processOrder }}</td>
            <td>{{ labelPrintHistorical.productBatch }}</td>
            <td>{{ labelPrintHistorical.productMaterial }}</td>
            <td>{{ labelPrintHistorical.productMaterialDesc }}</td>
            <td>{{ labelPrintHistorical.recipeGroup }}</td>
            <td>{{ labelPrintHistorical.recipeGroupDesc }}</td>
            <td>{{ labelPrintHistorical.serialNumber }}</td>
            <td>{{ labelPrintHistorical.sublotNumber }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LabelPrintHistoricalView', params: { labelPrintHistoricalId: labelPrintHistorical.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LabelPrintHistoricalEdit', params: { labelPrintHistoricalId: labelPrintHistorical.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(labelPrintHistorical)"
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
        <span id="cmmsApplicationApp.labelPrintHistorical.delete.question" data-cy="labelPrintHistoricalDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-labelPrintHistorical-heading">
          {{ t$('cmmsApplicationApp.labelPrintHistorical.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-labelPrintHistorical"
            data-cy="entityConfirmDeleteButton"
            @click="removeLabelPrintHistorical"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="labelPrintHistoricals?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./label-print-historical.component.ts"></script>
