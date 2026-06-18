<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.keyPerformanceIndex.home.createOrEditLabel" data-cy="KeyPerformanceIndexCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.keyPerformanceIndex.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="keyPerformanceIndex.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="keyPerformanceIndex.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{
              t$('cmmsApplicationApp.keyPerformanceIndex.denominator')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="denominator"
              id="key-performance-index-denominator"
              data-cy="denominator"
              :class="{ valid: !v$.denominator.$invalid, invalid: v$.denominator.$invalid }"
              v-model.number="v$.denominator.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{
              t$('cmmsApplicationApp.keyPerformanceIndex.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="key-performance-index-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{ t$('cmmsApplicationApp.keyPerformanceIndex.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="key-performance-index-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{
              t$('cmmsApplicationApp.keyPerformanceIndex.kpiMonth')
            }}</label>
            <select
              class="form-control"
              name="kpiMonth"
              :class="{ valid: !v$.kpiMonth.$invalid, invalid: v$.kpiMonth.$invalid }"
              v-model="v$.kpiMonth.$model"
              id="key-performance-index-kpiMonth"
              data-cy="kpiMonth"
            >
              <option v-for="month in monthValues" :key="month" :value="month" :label="t$('cmmsApplicationApp.Month.' + month)">
                {{ month }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{
              t$('cmmsApplicationApp.keyPerformanceIndex.numerator')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="numerator"
              id="key-performance-index-numerator"
              data-cy="numerator"
              :class="{ valid: !v$.numerator.$invalid, invalid: v$.numerator.$invalid }"
              v-model.number="v$.numerator.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="key-performance-index">{{
              t$('cmmsApplicationApp.keyPerformanceIndex.performance')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="performance"
              id="key-performance-index-performance"
              data-cy="performance"
              :class="{ valid: !v$.performance.$invalid, invalid: v$.performance.$invalid }"
              v-model.number="v$.performance.$model"
            />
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
<script lang="ts" src="./key-performance-index-update.component.ts"></script>
