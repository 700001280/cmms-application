<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2
          id="cmmsApplicationApp.technicalObjectRegulatoryType.home.createOrEditLabel"
          data-cy="TechnicalObjectRegulatoryTypeCreateUpdateHeading"
        >
          {{ t$('cmmsApplicationApp.technicalObjectRegulatoryType.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="technicalObjectRegulatoryType.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="technicalObjectRegulatoryType.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-regulatory-type">{{
              t$('cmmsApplicationApp.technicalObjectRegulatoryType.code')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="technical-object-regulatory-type-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
              required
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-regulatory-type">{{
              t$('cmmsApplicationApp.technicalObjectRegulatoryType.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="technical-object-regulatory-type-description"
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
            <label class="form-control-label" for="technical-object-regulatory-type">{{
              t$('cmmsApplicationApp.technicalObjectRegulatoryType.memo')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="technical-object-regulatory-type-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-regulatory-type">{{
              t$('cmmsApplicationApp.technicalObjectRegulatoryType.root')
            }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="root"
              id="technical-object-regulatory-type-root"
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
<script lang="ts" src="./technical-object-regulatory-type-update.component.ts"></script>
