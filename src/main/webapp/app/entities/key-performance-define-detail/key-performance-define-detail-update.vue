<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2
          id="cmmsApplicationApp.keyPerformanceDefineDetail.home.createOrEditLabel"
          data-cy="KeyPerformanceDefineDetailCreateUpdateHeading"
        >
          {{ t$('cmmsApplicationApp.keyPerformanceDefineDetail.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="keyPerformanceDefineDetail.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="keyPerformanceDefineDetail.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-define-detail">{{
              t$('cmmsApplicationApp.keyPerformanceDefineDetail.performance')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="performance"
              id="key-performance-define-detail-performance"
              data-cy="performance"
              :class="{ valid: !v$.performance.$invalid, invalid: v$.performance.$invalid }"
              v-model="v$.performance.$model"
              required
            />
            <div v-if="v$.performance.$anyDirty && v$.performance.$invalid">
              <small class="form-text text-danger" v-for="error of v$.performance.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-define-detail">{{
              t$('cmmsApplicationApp.keyPerformanceDefineDetail.rate')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="rate"
              id="key-performance-define-detail-rate"
              data-cy="rate"
              :class="{ valid: !v$.rate.$invalid, invalid: v$.rate.$invalid }"
              v-model="v$.rate.$model"
            />
            <div v-if="v$.rate.$anyDirty && v$.rate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.rate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-define-detail">{{
              t$('cmmsApplicationApp.keyPerformanceDefineDetail.score')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="score"
              id="key-performance-define-detail-score"
              data-cy="score"
              :class="{ valid: !v$.score.$invalid, invalid: v$.score.$invalid }"
              v-model.number="v$.score.$model"
              required
            />
            <div v-if="v$.score.$anyDirty && v$.score.$invalid">
              <small class="form-text text-danger" v-for="error of v$.score.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./key-performance-define-detail-update.component.ts"></script>
