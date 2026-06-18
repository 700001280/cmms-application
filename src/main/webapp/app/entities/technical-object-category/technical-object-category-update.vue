<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.technicalObjectCategory.home.createOrEditLabel" data-cy="TechnicalObjectCategoryCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.technicalObjectCategory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="technicalObjectCategory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="technicalObjectCategory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-category">{{
              t$('cmmsApplicationApp.technicalObjectCategory.code')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="technical-object-category-code"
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
            <label class="form-control-label" for="technical-object-category">{{
              t$('cmmsApplicationApp.technicalObjectCategory.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="technical-object-category-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
              required
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./technical-object-category-update.component.ts"></script>
