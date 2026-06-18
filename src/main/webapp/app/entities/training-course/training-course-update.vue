<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.trainingCourse.home.createOrEditLabel" data-cy="TrainingCourseCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.trainingCourse.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="trainingCourse.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="trainingCourse.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="training-course">{{ t$('cmmsApplicationApp.trainingCourse.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="training-course-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
              required
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="training-course">{{ t$('cmmsApplicationApp.trainingCourse.duringTime') }}</label>
            <input
              type="number"
              class="form-control"
              name="duringTime"
              id="training-course-duringTime"
              data-cy="duringTime"
              :class="{ valid: !v$.duringTime.$invalid, invalid: v$.duringTime.$invalid }"
              v-model.number="v$.duringTime.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="training-course">{{ t$('cmmsApplicationApp.trainingCourse.topic') }}</label>
            <input
              type="text"
              class="form-control"
              name="topic"
              id="training-course-topic"
              data-cy="topic"
              :class="{ valid: !v$.topic.$invalid, invalid: v$.topic.$invalid }"
              v-model="v$.topic.$model"
              required
            />
            <div v-if="v$.topic.$anyDirty && v$.topic.$invalid">
              <small class="form-text text-danger" v-for="error of v$.topic.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./training-course-update.component.ts"></script>
