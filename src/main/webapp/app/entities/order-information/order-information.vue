<template>
  <div>
    <h2 id="page-heading" data-cy="OrderInformationHeading">
      <span id="order-information">{{ t$('cmmsApplicationApp.orderInformation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.orderInformation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OrderInformationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-order-information"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.orderInformation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && orderInformations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.orderInformation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="orderInformations?.length > 0">
      <table class="table table-striped" aria-describedby="orderInformations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('barcodeMessage')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.barcodeMessage') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'barcodeMessage'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('color')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.color') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'color'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grade')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.grade') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'grade'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelTemplate')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.labelTemplate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'labelTemplate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('labelUrl')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.labelUrl') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'labelUrl'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mrpController')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.mrpController') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mrpController'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('processOrder')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.processOrder') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'processOrder'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productBatch')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.productBatch') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productBatch'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterial')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.productMaterial') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productMaterial'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('productMaterialDesc')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.productMaterialDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'productMaterialDesc'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('quantity')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.quantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'quantity'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroup')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.recipeGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'recipeGroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipeGroupDesc')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.recipeGroupDesc') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'recipeGroupDesc'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uom')">
              <span>{{ t$('cmmsApplicationApp.orderInformation.uom') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'uom'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="orderInformation in orderInformations" :key="orderInformation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OrderInformationView', params: { orderInformationId: orderInformation.id } }">{{
                orderInformation.id
              }}</router-link>
            </td>
            <td>{{ orderInformation.barcodeMessage }}</td>
            <td>{{ orderInformation.color }}</td>
            <td>{{ orderInformation.grade }}</td>
            <td>{{ orderInformation.labelTemplate }}</td>
            <td>{{ orderInformation.labelUrl }}</td>
            <td>{{ orderInformation.mrpController }}</td>
            <td>{{ orderInformation.processOrder }}</td>
            <td>{{ orderInformation.productBatch }}</td>
            <td>{{ orderInformation.productMaterial }}</td>
            <td>{{ orderInformation.productMaterialDesc }}</td>
            <td>{{ orderInformation.quantity }}</td>
            <td>{{ orderInformation.recipeGroup }}</td>
            <td>{{ orderInformation.recipeGroupDesc }}</td>
            <td>{{ orderInformation.uom }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'OrderInformationView', params: { orderInformationId: orderInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'OrderInformationEdit', params: { orderInformationId: orderInformation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(orderInformation)"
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
        <span id="cmmsApplicationApp.orderInformation.delete.question" data-cy="orderInformationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-orderInformation-heading">{{ t$('cmmsApplicationApp.orderInformation.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-orderInformation"
            data-cy="entityConfirmDeleteButton"
            @click="removeOrderInformation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="orderInformations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./order-information.component.ts"></script>
