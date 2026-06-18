<template>
  <div>
    <h2 id="page-heading" data-cy="ObjectDamageCauseHeading">
      <span id="object-damage-cause">{{ t$('cmmsApplicationApp.objectDamageCause.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.objectDamageCause.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ObjectDamageCauseCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-object-damage-cause"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && objectDamageCauses?.length === 0">
      <span>{{ t$('cmmsApplicationApp.objectDamageCause.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="objectDamageCauses?.length > 0">
      <table class="table table-striped" aria-describedby="objectDamageCauses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('causeCode')">
              <span>{{ t$('cmmsApplicationApp.objectDamageCause.causeCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'causeCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('causeCodeDescription')">
              <span>{{ t$('cmmsApplicationApp.objectDamageCause.causeCodeDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'causeCodeDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codeGroup')">
              <span>{{ t$('cmmsApplicationApp.objectDamageCause.codeGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codeGroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codeGroupDescription')">
              <span>{{ t$('cmmsApplicationApp.objectDamageCause.codeGroupDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codeGroupDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('explanation')">
              <span>{{ t$('cmmsApplicationApp.objectDamageCause.explanation') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'explanation'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="objectDamageCause in objectDamageCauses" :key="objectDamageCause.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ObjectDamageCauseView', params: { objectDamageCauseId: objectDamageCause.id } }">{{
                objectDamageCause.id
              }}</router-link>
            </td>
            <td>{{ objectDamageCause.causeCode }}</td>
            <td>{{ objectDamageCause.causeCodeDescription }}</td>
            <td>{{ objectDamageCause.codeGroup }}</td>
            <td>{{ objectDamageCause.codeGroupDescription }}</td>
            <td>{{ objectDamageCause.explanation }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ObjectDamageCauseView', params: { objectDamageCauseId: objectDamageCause.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ObjectDamageCauseEdit', params: { objectDamageCauseId: objectDamageCause.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(objectDamageCause)"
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
        <span id="cmmsApplicationApp.objectDamageCause.delete.question" data-cy="objectDamageCauseDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-objectDamageCause-heading">{{ t$('cmmsApplicationApp.objectDamageCause.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-objectDamageCause"
            data-cy="entityConfirmDeleteButton"
            @click="removeObjectDamageCause"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="objectDamageCauses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./object-damage-cause.component.ts"></script>
