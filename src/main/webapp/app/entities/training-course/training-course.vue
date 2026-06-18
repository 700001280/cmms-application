<template>
  <div>
    <h2 id="page-heading" data-cy="TrainingCourseHeading">
      <span id="training-course">{{ t$('cmmsApplicationApp.trainingCourse.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.trainingCourse.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'TrainingCourseCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-training-course"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.trainingCourse.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && trainingCourses?.length === 0">
      <span>{{ t$('cmmsApplicationApp.trainingCourse.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="trainingCourses?.length > 0">
      <table class="table table-striped" aria-describedby="trainingCourses">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.trainingCourse.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('duringTime')">
              <span>{{ t$('cmmsApplicationApp.trainingCourse.duringTime') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'duringTime'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('topic')">
              <span>{{ t$('cmmsApplicationApp.trainingCourse.topic') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'topic'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="trainingCourse in trainingCourses" :key="trainingCourse.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'TrainingCourseView', params: { trainingCourseId: trainingCourse.id } }">{{
                trainingCourse.id
              }}</router-link>
            </td>
            <td>{{ trainingCourse.description }}</td>
            <td>{{ trainingCourse.duringTime }}</td>
            <td>{{ trainingCourse.topic }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'TrainingCourseView', params: { trainingCourseId: trainingCourse.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'TrainingCourseEdit', params: { trainingCourseId: trainingCourse.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(trainingCourse)"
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
        <span id="cmmsApplicationApp.trainingCourse.delete.question" data-cy="trainingCourseDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-trainingCourse-heading">{{ t$('cmmsApplicationApp.trainingCourse.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-trainingCourse"
            data-cy="entityConfirmDeleteButton"
            @click="removeTrainingCourse"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="trainingCourses?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./training-course.component.ts"></script>
