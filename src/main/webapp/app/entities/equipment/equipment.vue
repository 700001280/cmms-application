<template>
  <div>
    <h2 id="page-heading" data-cy="EquipmentHeading">
      <span id="equipment">{{ t$('cmmsApplicationApp.equipment.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.equipment.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EquipmentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-equipment"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.equipment.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && equipments?.length === 0">
      <span>{{ t$('cmmsApplicationApp.equipment.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="equipments?.length > 0">
      <table class="table table-striped" aria-describedby="equipments">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('acquiredDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.acquiredDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'acquiredDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('constTypeMaterial')">
              <span>{{ t$('cmmsApplicationApp.equipment.constTypeMaterial') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'constTypeMaterial'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.equipment.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dimension')">
              <span>{{ t$('cmmsApplicationApp.equipment.dimension') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'dimension'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('disposedDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.disposedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'disposedDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('drawingNumber')">
              <span>{{ t$('cmmsApplicationApp.equipment.drawingNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'drawingNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('ehssCritical')">
              <span>{{ t$('cmmsApplicationApp.equipment.ehssCritical') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'ehssCritical'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentStatus')">
              <span>{{ t$('cmmsApplicationApp.equipment.equipmentStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentStatus'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('grossWeight')">
              <span>{{ t$('cmmsApplicationApp.equipment.grossWeight') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'grossWeight'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('localDescription')">
              <span>{{ t$('cmmsApplicationApp.equipment.localDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'localDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maintCost')">
              <span>{{ t$('cmmsApplicationApp.equipment.maintCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'maintCost'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maintLaborCost')">
              <span>{{ t$('cmmsApplicationApp.equipment.maintLaborCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'maintLaborCost'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maintLaborHours')">
              <span>{{ t$('cmmsApplicationApp.equipment.maintLaborHours') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'maintLaborHours'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('maintMaterialCost')">
              <span>{{ t$('cmmsApplicationApp.equipment.maintMaterialCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'maintMaterialCost'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manufactureDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.manufactureDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'manufactureDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('cmmsApplicationApp.equipment.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'memo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('modelNUmber')">
              <span>{{ t$('cmmsApplicationApp.equipment.modelNUmber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'modelNUmber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('onServiceDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.onServiceDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'onServiceDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('partNumber')">
              <span>{{ t$('cmmsApplicationApp.equipment.partNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'partNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('regulatory')">
              <span>{{ t$('cmmsApplicationApp.equipment.regulatory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'regulatory'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('rollupCost')">
              <span>{{ t$('cmmsApplicationApp.equipment.rollupCost') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'rollupCost'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyStock')">
              <span>{{ t$('cmmsApplicationApp.equipment.safetyStock') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'safetyStock'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('serialNumber')">
              <span>{{ t$('cmmsApplicationApp.equipment.serialNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'serialNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('setSize')">
              <span>{{ t$('cmmsApplicationApp.equipment.setSize') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'setSize'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tag')">
              <span>{{ t$('cmmsApplicationApp.equipment.tag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'tag'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warrantyEndDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.warrantyEndDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'warrantyEndDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('warrantyStartDate')">
              <span>{{ t$('cmmsApplicationApp.equipment.warrantyStartDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'warrantyStartDate'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="equipment in equipments" :key="equipment.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipment.id } }">{{ equipment.id }}</router-link>
            </td>
            <td>{{ formatDateShort(equipment.acquiredDate) || '' }}</td>
            <td>{{ equipment.constTypeMaterial }}</td>
            <td>{{ equipment.description }}</td>
            <td>{{ equipment.dimension }}</td>
            <td>{{ formatDateShort(equipment.disposedDate) || '' }}</td>
            <td>{{ equipment.drawingNumber }}</td>
            <td>{{ equipment.ehssCritical }}</td>
            <td>{{ t$('cmmsApplicationApp.EquipmentStatus.' + equipment.equipmentStatus) }}</td>
            <td>{{ equipment.grossWeight }}</td>
            <td>{{ equipment.localDescription }}</td>
            <td>{{ equipment.maintCost }}</td>
            <td>{{ equipment.maintLaborCost }}</td>
            <td>{{ equipment.maintLaborHours }}</td>
            <td>{{ equipment.maintMaterialCost }}</td>
            <td>{{ formatDateShort(equipment.manufactureDate) || '' }}</td>
            <td>{{ equipment.memo }}</td>
            <td>{{ equipment.modelNUmber }}</td>
            <td>{{ formatDateShort(equipment.onServiceDate) || '' }}</td>
            <td>{{ equipment.partNumber }}</td>
            <td>{{ equipment.regulatory }}</td>
            <td>{{ equipment.rollupCost }}</td>
            <td>{{ equipment.safetyStock }}</td>
            <td>{{ equipment.serialNumber }}</td>
            <td>{{ equipment.setSize }}</td>
            <td>{{ equipment.tag }}</td>
            <td>{{ formatDateShort(equipment.warrantyEndDate) || '' }}</td>
            <td>{{ formatDateShort(equipment.warrantyStartDate) || '' }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'EquipmentView', params: { equipmentId: equipment.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'EquipmentEdit', params: { equipmentId: equipment.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(equipment)"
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
        <span id="cmmsApplicationApp.equipment.delete.question" data-cy="equipmentDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-equipment-heading">{{ t$('cmmsApplicationApp.equipment.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-equipment"
            data-cy="entityConfirmDeleteButton"
            @click="removeEquipment"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="equipments?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./equipment.component.ts"></script>
