<template>
  <div>
    <h2 id="page-heading" data-cy="SpecialEquipmentHeading">
      <span id="special-equipment">{{ t$('cmmsApplicationApp.specialEquipment.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.specialEquipment.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'SpecialEquipmentCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-special-equipment"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.specialEquipment.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && specialEquipments?.length === 0">
      <span>{{ t$('cmmsApplicationApp.specialEquipment.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="specialEquipments?.length > 0">
      <table class="table table-striped" aria-describedby="specialEquipments">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.buildDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'buildDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildUnitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.buildUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'buildUnitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('buildUnitUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.buildUnitUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'buildUnitUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('unitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.unitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'unitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('desUseDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.desUseDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'desUseDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('designDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.designDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'designDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('designUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.designUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'designUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('designUnitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.designUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'designUnitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('disposedDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.disposedDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'disposedDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentCategory')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentCategory') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentCategory'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentRegCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentRegCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentRegCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentRetCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentRetCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentRetCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentStatus')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentStatus'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentType')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentType') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentType'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('equipmentVariety')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.equipmentVariety') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'equipmentVariety'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insOrg')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insOrg') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insOrg'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insOrgName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insOrgName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insOrgName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insOrgNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insOrgNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insOrgNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insOrgUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insOrgUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insOrgUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('insRepNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.insRepNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'insRepNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.manDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'manDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.manUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'manUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('manUnitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.manUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'manUnitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'memo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mnuInsOrgUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.mnuInsOrgUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mnuInsOrgUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('onServiceDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.onServiceDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'onServiceDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('proUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.proUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'proUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('prodNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.prodNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'prodNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('repUnitDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.repUnitDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'repUnitDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('repUnitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.repUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'repUnitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('safetyLevel')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.safetyLevel') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'safetyLevel'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('testLicNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.testLicNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'testLicNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('testUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.testUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'testUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('testUnitName')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.testUnitName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'testUnitName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('typeSpec')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.typeSpec') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'typeSpec'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useDate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useRegNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useRegNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useRegNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useStatus')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useStatus') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useStatus'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useStatusUpdate')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useStatusUpdate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useStatusUpdate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useUnitAddr')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useUnitAddr') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useUnitAddr'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useUnitCode')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useUnitCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useUnitCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useUnitNum')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useUnitNum') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useUnitNum'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('useUnitSiteAddr')">
              <span>{{ t$('cmmsApplicationApp.specialEquipment.useUnitSiteAddr') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'useUnitSiteAddr'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="specialEquipment in specialEquipments" :key="specialEquipment.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'SpecialEquipmentView', params: { specialEquipmentId: specialEquipment.id } }">{{
                specialEquipment.id
              }}</router-link>
            </td>
            <td>{{ specialEquipment.buildDate }}</td>
            <td>{{ specialEquipment.buildUnitName }}</td>
            <td>{{ specialEquipment.buildUnitUnitCode }}</td>
            <td>{{ specialEquipment.unitName }}</td>
            <td>{{ specialEquipment.desUseDate }}</td>
            <td>{{ specialEquipment.designDate }}</td>
            <td>{{ specialEquipment.designUnitCode }}</td>
            <td>{{ specialEquipment.designUnitName }}</td>
            <td>{{ formatDateShort(specialEquipment.disposedDate) || '' }}</td>
            <td>{{ specialEquipment.equipmentCategory }}</td>
            <td>{{ specialEquipment.equipmentCode }}</td>
            <td>{{ specialEquipment.equipmentName }}</td>
            <td>{{ specialEquipment.equipmentRegCode }}</td>
            <td>{{ specialEquipment.equipmentRetCode }}</td>
            <td>{{ t$('cmmsApplicationApp.EquipmentStatus.' + specialEquipment.equipmentStatus) }}</td>
            <td>{{ specialEquipment.equipmentType }}</td>
            <td>{{ specialEquipment.equipmentVariety }}</td>
            <td>{{ specialEquipment.insDate }}</td>
            <td>{{ specialEquipment.insOrg }}</td>
            <td>{{ specialEquipment.insOrgName }}</td>
            <td>{{ specialEquipment.insOrgNum }}</td>
            <td>{{ specialEquipment.insOrgUnitCode }}</td>
            <td>{{ specialEquipment.insRepNum }}</td>
            <td>{{ specialEquipment.manDate }}</td>
            <td>{{ specialEquipment.manUnitCode }}</td>
            <td>{{ specialEquipment.manUnitName }}</td>
            <td>{{ specialEquipment.memo }}</td>
            <td>{{ specialEquipment.mnuInsOrgUnitCode }}</td>
            <td>{{ formatDateShort(specialEquipment.onServiceDate) || '' }}</td>
            <td>{{ specialEquipment.proUnitCode }}</td>
            <td>{{ specialEquipment.prodNum }}</td>
            <td>{{ specialEquipment.repUnitDate }}</td>
            <td>{{ specialEquipment.repUnitName }}</td>
            <td>{{ specialEquipment.safetyLevel }}</td>
            <td>{{ specialEquipment.testLicNum }}</td>
            <td>{{ specialEquipment.testUnitCode }}</td>
            <td>{{ specialEquipment.testUnitName }}</td>
            <td>{{ specialEquipment.typeSpec }}</td>
            <td>{{ specialEquipment.useDate }}</td>
            <td>{{ specialEquipment.useRegNum }}</td>
            <td>{{ specialEquipment.useStatus }}</td>
            <td>{{ specialEquipment.useStatusUpdate }}</td>
            <td>{{ specialEquipment.useUnitAddr }}</td>
            <td>{{ specialEquipment.useUnitCode }}</td>
            <td>{{ specialEquipment.useUnitNum }}</td>
            <td>{{ specialEquipment.useUnitSiteAddr }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'SpecialEquipmentView', params: { specialEquipmentId: specialEquipment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'SpecialEquipmentEdit', params: { specialEquipmentId: specialEquipment.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(specialEquipment)"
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
        <span id="cmmsApplicationApp.specialEquipment.delete.question" data-cy="specialEquipmentDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-specialEquipment-heading">{{ t$('cmmsApplicationApp.specialEquipment.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-specialEquipment"
            data-cy="entityConfirmDeleteButton"
            @click="removeSpecialEquipment"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="specialEquipments?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./special-equipment.component.ts"></script>
