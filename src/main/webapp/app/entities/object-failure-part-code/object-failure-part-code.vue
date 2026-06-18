<template>
  <div>
    <h2 id="page-heading" data-cy="ObjectFailurePartCodeHeading">
      <span id="object-failure-part-code">{{ t$('cmmsApplicationApp.objectFailurePartCode.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ObjectFailurePartCodeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-object-failure-part-code"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && objectFailurePartCodes?.length === 0">
      <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="objectFailurePartCodes?.length > 0">
      <table class="table table-striped" aria-describedby="objectFailurePartCodes">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codegroup')">
              <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.codegroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codegroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codeGroupDescription')">
              <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.codeGroupDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codeGroupDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('partCode')">
              <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.partCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'partCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('partCodeDescription')">
              <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.partCodeDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'partCodeDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="objectFailurePartCode in objectFailurePartCodes" :key="objectFailurePartCode.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ObjectFailurePartCodeView', params: { objectFailurePartCodeId: objectFailurePartCode.id } }">{{
                objectFailurePartCode.id
              }}</router-link>
            </td>
            <td>{{ objectFailurePartCode.codegroup }}</td>
            <td>{{ objectFailurePartCode.codeGroupDescription }}</td>
            <td>{{ objectFailurePartCode.partCode }}</td>
            <td>{{ objectFailurePartCode.partCodeDescription }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ObjectFailurePartCodeView', params: { objectFailurePartCodeId: objectFailurePartCode.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ObjectFailurePartCodeEdit', params: { objectFailurePartCodeId: objectFailurePartCode.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(objectFailurePartCode)"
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
        <span id="cmmsApplicationApp.objectFailurePartCode.delete.question" data-cy="objectFailurePartCodeDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-objectFailurePartCode-heading">
          {{ t$('cmmsApplicationApp.objectFailurePartCode.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-objectFailurePartCode"
            data-cy="entityConfirmDeleteButton"
            @click="removeObjectFailurePartCode"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="objectFailurePartCodes?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./object-failure-part-code.component.ts"></script>
