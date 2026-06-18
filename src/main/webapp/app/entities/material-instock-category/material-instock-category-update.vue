<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.materialInstockCategory.home.createOrEditLabel" data-cy="MaterialInstockCategoryCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.materialInstockCategory.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInstockCategory.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInstockCategory.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-category">{{
              t$('cmmsApplicationApp.materialInstockCategory.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="material-instock-category-description"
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
            <label class="form-control-label" for="material-instock-category">{{
              t$('cmmsApplicationApp.materialInstockCategory.type')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="type"
              id="material-instock-category-type"
              data-cy="type"
              :class="{ valid: !v$.type.$invalid, invalid: v$.type.$invalid }"
              v-model="v$.type.$model"
              required
            />
            <div v-if="v$.type.$anyDirty && v$.type.$invalid">
              <small class="form-text text-danger" v-for="error of v$.type.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./material-instock-category-update.component.ts"></script>
