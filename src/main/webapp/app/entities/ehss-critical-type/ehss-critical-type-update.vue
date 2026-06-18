<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.ehssCriticalType.home.createOrEditLabel" data-cy="EhssCriticalTypeCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.ehssCriticalType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="ehssCriticalType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="ehssCriticalType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type">{{ t$('cmmsApplicationApp.ehssCriticalType.category') }}</label>
            <input
              type="text"
              class="form-control"
              name="category"
              id="ehss-critical-type-category"
              data-cy="category"
              :class="{ valid: !v$.category.$invalid, invalid: v$.category.$invalid }"
              v-model="v$.category.$model"
              required
            />
            <div v-if="v$.category.$anyDirty && v$.category.$invalid">
              <small class="form-text text-danger" v-for="error of v$.category.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type">{{ t$('cmmsApplicationApp.ehssCriticalType.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="ehss-critical-type-description"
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
            <label class="form-control-label" for="ehss-critical-type">{{ t$('cmmsApplicationApp.ehssCriticalType.riskMatrix') }}</label>
            <input
              type="text"
              class="form-control"
              name="riskMatrix"
              id="ehss-critical-type-riskMatrix"
              data-cy="riskMatrix"
              :class="{ valid: !v$.riskMatrix.$invalid, invalid: v$.riskMatrix.$invalid }"
              v-model="v$.riskMatrix.$model"
              required
            />
            <div v-if="v$.riskMatrix.$anyDirty && v$.riskMatrix.$invalid">
              <small class="form-text text-danger" v-for="error of v$.riskMatrix.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="ehss-critical-type">{{ t$('cmmsApplicationApp.ehssCriticalType.root') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="root"
              id="ehss-critical-type-root"
              data-cy="root"
              :class="{ valid: !v$.root.$invalid, invalid: v$.root.$invalid }"
              v-model="v$.root.$model"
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
<script lang="ts" src="./ehss-critical-type-update.component.ts"></script>
