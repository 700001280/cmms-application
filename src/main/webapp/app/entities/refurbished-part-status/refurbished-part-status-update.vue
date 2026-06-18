<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.refurbishedPartStatus.home.createOrEditLabel" data-cy="RefurbishedPartStatusCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.refurbishedPartStatus.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="refurbishedPartStatus.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="refurbishedPartStatus.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="refurbished-part-status">{{
              t$('cmmsApplicationApp.refurbishedPartStatus.bomtype')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="bomtype"
              id="refurbished-part-status-bomtype"
              data-cy="bomtype"
              :class="{ valid: !v$.bomtype.$invalid, invalid: v$.bomtype.$invalid }"
              v-model="v$.bomtype.$model"
            />
            <div v-if="v$.bomtype.$anyDirty && v$.bomtype.$invalid">
              <small class="form-text text-danger" v-for="error of v$.bomtype.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="refurbished-part-status">{{
              t$('cmmsApplicationApp.refurbishedPartStatus.code')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="refurbished-part-status-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="refurbished-part-status">{{
              t$('cmmsApplicationApp.refurbishedPartStatus.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="refurbished-part-status-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="refurbished-part-status">{{
              t$('cmmsApplicationApp.refurbishedPartStatus.memo')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="refurbished-part-status-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./refurbished-part-status-update.component.ts"></script>
