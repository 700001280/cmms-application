<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.preventiveMaintenancePlan.home.createOrEditLabel" data-cy="PreventiveMaintenancePlanCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.preventiveMaintenancePlan.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="preventiveMaintenancePlan.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="preventiveMaintenancePlan.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-plan">{{
              t$('cmmsApplicationApp.preventiveMaintenancePlan.baseRuntime')
            }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="baseRuntime"
              id="preventive-maintenance-plan-baseRuntime"
              data-cy="baseRuntime"
              :class="{ valid: !v$.baseRuntime.$invalid, invalid: v$.baseRuntime.$invalid }"
              v-model="v$.baseRuntime.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-plan">{{
              t$('cmmsApplicationApp.preventiveMaintenancePlan.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="preventive-maintenance-plan-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-plan">{{
              t$('cmmsApplicationApp.preventiveMaintenancePlan.serialNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="serialNumber"
              id="preventive-maintenance-plan-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model.number="v$.serialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="preventive-maintenance-plan">{{
              t$('cmmsApplicationApp.preventiveMaintenancePlan.startDate')
            }}</label>
            <div class="d-flex">
              <input
                id="preventive-maintenance-plan-startDate"
                data-cy="startDate"
                type="datetime-local"
                class="form-control"
                name="startDate"
                :class="{ valid: !v$.startDate.$invalid, invalid: v$.startDate.$invalid }"
                :value="convertDateTimeFromServer(v$.startDate.$model)"
                @change="updateInstantField('startDate', $event)"
              />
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
<script lang="ts" src="./preventive-maintenance-plan-update.component.ts"></script>
