<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.subsystemConfiguration.home.createOrEditLabel" data-cy="SubsystemConfigurationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.subsystemConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="subsystemConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="subsystemConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.code')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="subsystem-configuration-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="subsystem-configuration-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.orderBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="orderBy"
              id="subsystem-configuration-orderBy"
              data-cy="orderBy"
              :class="{ valid: !v$.orderBy.$invalid, invalid: v$.orderBy.$invalid }"
              v-model="v$.orderBy.$model"
            />
            <div v-if="v$.orderBy.$anyDirty && v$.orderBy.$invalid">
              <small class="form-text text-danger" v-for="error of v$.orderBy.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.remark')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="remark"
              id="subsystem-configuration-remark"
              data-cy="remark"
              :class="{ valid: !v$.remark.$invalid, invalid: v$.remark.$invalid }"
              v-model="v$.remark.$model"
            />
            <div v-if="v$.remark.$anyDirty && v$.remark.$invalid">
              <small class="form-text text-danger" v-for="error of v$.remark.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.state')
            }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="state"
              id="subsystem-configuration-state"
              data-cy="state"
              :class="{ valid: !v$.state.$invalid, invalid: v$.state.$invalid }"
              v-model="v$.state.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="subsystem-configuration">{{
              t$('cmmsApplicationApp.subsystemConfiguration.url')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="url"
              id="subsystem-configuration-url"
              data-cy="url"
              :class="{ valid: !v$.url.$invalid, invalid: v$.url.$invalid }"
              v-model="v$.url.$model"
            />
            <div v-if="v$.url.$anyDirty && v$.url.$invalid">
              <small class="form-text text-danger" v-for="error of v$.url.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./subsystem-configuration-update.component.ts"></script>
