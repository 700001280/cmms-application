<template>
  <div>
    <h2 id="page-heading" data-cy="FunctionalLocationHeading">
      <span id="functional-location">{{ t$('cmmsApplicationApp.functionalLocation.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.functionalLocation.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'FunctionalLocationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-functional-location"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.functionalLocation.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && functionalLocations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.functionalLocation.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="functionalLocations?.length > 0">
      <table class="table table-striped" aria-describedby="functionalLocations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.functionalLocation.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('drawingNumber')">
              <span>{{ t$('cmmsApplicationApp.functionalLocation.drawingNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'drawingNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('memo')">
              <span>{{ t$('cmmsApplicationApp.functionalLocation.memo') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'memo'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('root')">
              <span>{{ t$('cmmsApplicationApp.functionalLocation.root') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'root'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('tag')">
              <span>{{ t$('cmmsApplicationApp.functionalLocation.tag') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'tag'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="functionalLocation in functionalLocations" :key="functionalLocation.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.id } }">{{
                functionalLocation.id
              }}</router-link>
            </td>
            <td>{{ functionalLocation.description }}</td>
            <td>{{ functionalLocation.drawingNumber }}</td>
            <td>{{ functionalLocation.memo }}</td>
            <td>{{ functionalLocation.root }}</td>
            <td>{{ functionalLocation.tag }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'FunctionalLocationView', params: { functionalLocationId: functionalLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'FunctionalLocationEdit', params: { functionalLocationId: functionalLocation.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(functionalLocation)"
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
        <span id="cmmsApplicationApp.functionalLocation.delete.question" data-cy="functionalLocationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-functionalLocation-heading">
          {{ t$('cmmsApplicationApp.functionalLocation.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-functionalLocation"
            data-cy="entityConfirmDeleteButton"
            @click="removeFunctionalLocation"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="functionalLocations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./functional-location.component.ts"></script>
