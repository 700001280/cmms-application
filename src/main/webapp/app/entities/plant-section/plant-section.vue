<template>
  <div>
    <h2 id="page-heading" data-cy="PlantSectionHeading">
      <span id="plant-section">{{ t$('cmmsApplicationApp.plantSection.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.plantSection.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'PlantSectionCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-plant-section"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.plantSection.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && plantSections?.length === 0">
      <span>{{ t$('cmmsApplicationApp.plantSection.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="plantSections?.length > 0">
      <table class="table table-striped" aria-describedby="plantSections">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.plantSection.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('section')">
              <span>{{ t$('cmmsApplicationApp.plantSection.section') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'section'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sectionPhoneNumber')">
              <span>{{ t$('cmmsApplicationApp.plantSection.sectionPhoneNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'sectionPhoneNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="plantSection in plantSections" :key="plantSection.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: plantSection.id } }">{{
                plantSection.id
              }}</router-link>
            </td>
            <td>{{ plantSection.description }}</td>
            <td>{{ plantSection.section }}</td>
            <td>{{ plantSection.sectionPhoneNumber }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'PlantSectionView', params: { plantSectionId: plantSection.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'PlantSectionEdit', params: { plantSectionId: plantSection.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(plantSection)"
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
        <span id="cmmsApplicationApp.plantSection.delete.question" data-cy="plantSectionDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-plantSection-heading">{{ t$('cmmsApplicationApp.plantSection.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-plantSection"
            data-cy="entityConfirmDeleteButton"
            @click="removePlantSection"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="plantSections?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./plant-section.component.ts"></script>
