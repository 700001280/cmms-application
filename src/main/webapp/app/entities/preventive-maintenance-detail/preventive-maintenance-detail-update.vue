<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2
          id="cmmsApplicationApp.preventiveMaintenanceDetail.home.createOrEditLabel"
          data-cy="PreventiveMaintenanceDetailCreateUpdateHeading"
        >
          {{ t$('cmmsApplicationApp.preventiveMaintenanceDetail.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="preventiveMaintenanceDetail.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="preventiveMaintenanceDetail.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.baseRuntime')
            }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="baseRuntime"
              id="preventive-maintenance-detail-baseRuntime"
              data-cy="baseRuntime"
              :class="{ valid: !v$.baseRuntime.$invalid, invalid: v$.baseRuntime.$invalid }"
              v-model="v$.baseRuntime.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="preventive-maintenance-detail-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.method')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="method"
              id="preventive-maintenance-detail-method"
              data-cy="method"
              :class="{ valid: !v$.method.$invalid, invalid: v$.method.$invalid }"
              v-model="v$.method.$model"
            />
            <div v-if="v$.method.$anyDirty && v$.method.$invalid">
              <small class="form-text text-danger" v-for="error of v$.method.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.runtimeCycle')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="runtimeCycle"
              id="preventive-maintenance-detail-runtimeCycle"
              data-cy="runtimeCycle"
              :class="{ valid: !v$.runtimeCycle.$invalid, invalid: v$.runtimeCycle.$invalid }"
              v-model.number="v$.runtimeCycle.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.serialNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="serialNumber"
              id="preventive-maintenance-detail-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model.number="v$.serialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.singleCycle')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="singleCycle"
              id="preventive-maintenance-detail-singleCycle"
              data-cy="singleCycle"
              :class="{ valid: !v$.singleCycle.$invalid, invalid: v$.singleCycle.$invalid }"
              v-model.number="v$.singleCycle.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.standard')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="standard"
              id="preventive-maintenance-detail-standard"
              data-cy="standard"
              :class="{ valid: !v$.standard.$invalid, invalid: v$.standard.$invalid }"
              v-model="v$.standard.$model"
            />
            <div v-if="v$.standard.$anyDirty && v$.standard.$invalid">
              <small class="form-text text-danger" v-for="error of v$.standard.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-detail">{{
              t$('cmmsApplicationApp.preventiveMaintenanceDetail.tool')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="tool"
              id="preventive-maintenance-detail-tool"
              data-cy="tool"
              :class="{ valid: !v$.tool.$invalid, invalid: v$.tool.$invalid }"
              v-model="v$.tool.$model"
            />
            <div v-if="v$.tool.$anyDirty && v$.tool.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tool.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./preventive-maintenance-detail-update.component.ts"></script>
