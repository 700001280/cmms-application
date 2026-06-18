<template>
  <div>
    <h2 id="page-heading" data-cy="ActivityPriorityHeading">
      <span id="activity-priority">{{ t$('cmmsApplicationApp.activityPriority.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.activityPriority.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'ActivityPriorityCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-activity-priority"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.activityPriority.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && activityPriorities?.length === 0">
      <span>{{ t$('cmmsApplicationApp.activityPriority.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="activityPriorities?.length > 0">
      <table class="table table-striped" aria-describedby="activityPriorities">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('complete')">
              <span>{{ t$('cmmsApplicationApp.activityPriority.complete') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'complete'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.activityPriority.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('priority')">
              <span>{{ t$('cmmsApplicationApp.activityPriority.priority') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'priority'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('schedule')">
              <span>{{ t$('cmmsApplicationApp.activityPriority.schedule') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'schedule'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="activityPriority in activityPriorities" :key="activityPriority.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'ActivityPriorityView', params: { activityPriorityId: activityPriority.id } }">{{
                activityPriority.id
              }}</router-link>
            </td>
            <td>{{ activityPriority.complete }}</td>
            <td>{{ activityPriority.description }}</td>
            <td>{{ activityPriority.priority }}</td>
            <td>{{ activityPriority.schedule }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'ActivityPriorityView', params: { activityPriorityId: activityPriority.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'ActivityPriorityEdit', params: { activityPriorityId: activityPriority.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(activityPriority)"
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
        <span id="cmmsApplicationApp.activityPriority.delete.question" data-cy="activityPriorityDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-activityPriority-heading">{{ t$('cmmsApplicationApp.activityPriority.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-activityPriority"
            data-cy="entityConfirmDeleteButton"
            @click="removeActivityPriority"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="activityPriorities?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./activity-priority.component.ts"></script>
