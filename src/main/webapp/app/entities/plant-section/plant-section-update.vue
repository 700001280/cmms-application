<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.plantSection.home.createOrEditLabel" data-cy="PlantSectionCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.plantSection.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="plantSection.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="plantSection.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section">{{ t$('cmmsApplicationApp.plantSection.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="plant-section-description"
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
            <label class="form-control-label" for="plant-section">{{ t$('cmmsApplicationApp.plantSection.section') }}</label>
            <input
              type="text"
              class="form-control"
              name="section"
              id="plant-section-section"
              data-cy="section"
              :class="{ valid: !v$.section.$invalid, invalid: v$.section.$invalid }"
              v-model="v$.section.$model"
              required
            />
            <div v-if="v$.section.$anyDirty && v$.section.$invalid">
              <small class="form-text text-danger" v-for="error of v$.section.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="plant-section">{{ t$('cmmsApplicationApp.plantSection.sectionPhoneNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="sectionPhoneNumber"
              id="plant-section-sectionPhoneNumber"
              data-cy="sectionPhoneNumber"
              :class="{ valid: !v$.sectionPhoneNumber.$invalid, invalid: v$.sectionPhoneNumber.$invalid }"
              v-model="v$.sectionPhoneNumber.$model"
              required
            />
            <div v-if="v$.sectionPhoneNumber.$anyDirty && v$.sectionPhoneNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sectionPhoneNumber.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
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
<script lang="ts" src="./plant-section-update.component.ts"></script>
