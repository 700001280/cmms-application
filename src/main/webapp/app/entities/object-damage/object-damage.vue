<template>
  <div>
    <h2 id="page-heading" data-cy="ObjectDamageHeading">
      <span id="object-damage">{{ t$('cmmsApplicationApp.objectDamage.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.objectDamage.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ObjectDamageCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-object-damage"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.objectDamage.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && objectDamages?.length === 0">
      <span>{{ t$('cmmsApplicationApp.objectDamage.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="objectDamages?.length > 0">
      <table class="table table-striped" aria-describedby="objectDamages">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codeGroup')">
              <span>{{ t$('cmmsApplicationApp.objectDamage.codeGroup') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codeGroup'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('codeGroupDescription')">
              <span>{{ t$('cmmsApplicationApp.objectDamage.codeGroupDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'codeGroupDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('damageCode')">
              <span>{{ t$('cmmsApplicationApp.objectDamage.damageCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'damageCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('damageCodeDescription')">
              <span>{{ t$('cmmsApplicationApp.objectDamage.damageCodeDescription') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'damageCodeDescription'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="objectDamage in objectDamages" :key="objectDamage.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ObjectDamageView', params: { objectDamageId: objectDamage.id } }">{{
                objectDamage.id
              }}</router-link>
            </td>
            <td>{{ objectDamage.codeGroup }}</td>
            <td>{{ objectDamage.codeGroupDescription }}</td>
            <td>{{ objectDamage.damageCode }}</td>
            <td>{{ objectDamage.damageCodeDescription }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'ObjectDamageView', params: { objectDamageId: objectDamage.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'ObjectDamageEdit', params: { objectDamageId: objectDamage.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(objectDamage)"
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
        <span id="cmmsApplicationApp.objectDamage.delete.question" data-cy="objectDamageDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-objectDamage-heading">{{ t$('cmmsApplicationApp.objectDamage.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-objectDamage"
            data-cy="entityConfirmDeleteButton"
            @click="removeObjectDamage"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="objectDamages?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./object-damage.component.ts"></script>
