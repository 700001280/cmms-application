<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.abcIndicator.home.createOrEditLabel" data-cy="AbcIndicatorCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.abcIndicator.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="abcIndicator.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="abcIndicator.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator">{{ t$('cmmsApplicationApp.abcIndicator.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="abc-indicator-description"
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
            <label class="form-control-label" for="abc-indicator">{{ t$('cmmsApplicationApp.abcIndicator.indicator') }}</label>
            <input
              type="text"
              class="form-control"
              name="indicator"
              id="abc-indicator-indicator"
              data-cy="indicator"
              :class="{ valid: !v$.indicator.$invalid, invalid: v$.indicator.$invalid }"
              v-model="v$.indicator.$model"
              required
            />
            <div v-if="v$.indicator.$anyDirty && v$.indicator.$invalid">
              <small class="form-text text-danger" v-for="error of v$.indicator.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator">{{ t$('cmmsApplicationApp.abcIndicator.risklevel') }}</label>
            <input
              type="text"
              class="form-control"
              name="risklevel"
              id="abc-indicator-risklevel"
              data-cy="risklevel"
              :class="{ valid: !v$.risklevel.$invalid, invalid: v$.risklevel.$invalid }"
              v-model="v$.risklevel.$model"
              required
            />
            <div v-if="v$.risklevel.$anyDirty && v$.risklevel.$invalid">
              <small class="form-text text-danger" v-for="error of v$.risklevel.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="abc-indicator">{{ t$('cmmsApplicationApp.abcIndicator.status') }}</label>
            <input
              type="text"
              class="form-control"
              name="status"
              id="abc-indicator-status"
              data-cy="status"
              :class="{ valid: !v$.status.$invalid, invalid: v$.status.$invalid }"
              v-model="v$.status.$model"
              required
            />
            <div v-if="v$.status.$anyDirty && v$.status.$invalid">
              <small class="form-text text-danger" v-for="error of v$.status.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./abc-indicator-update.component.ts"></script>
