<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.permitSafetyCheck.home.createOrEditLabel" data-cy="PermitSafetyCheckCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.permitSafetyCheck.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="permitSafetyCheck.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="permitSafetyCheck.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.approval') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="approval"
              id="permit-safety-check-approval"
              data-cy="approval"
              :class="{ valid: !v$.approval.$invalid, invalid: v$.approval.$invalid }"
              v-model="v$.approval.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="permit-safety-check-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="permit-safety-check-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.result') }}</label>
            <input
              type="text"
              class="form-control"
              name="result"
              id="permit-safety-check-result"
              data-cy="result"
              :class="{ valid: !v$.result.$invalid, invalid: v$.result.$invalid }"
              v-model="v$.result.$model"
            />
            <div v-if="v$.result.$anyDirty && v$.result.$invalid">
              <small class="form-text text-danger" v-for="error of v$.result.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.template') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="template"
              id="permit-safety-check-template"
              data-cy="template"
              :class="{ valid: !v$.template.$invalid, invalid: v$.template.$invalid }"
              v-model="v$.template.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="permit-safety-check">{{ t$('cmmsApplicationApp.permitSafetyCheck.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="permit-safety-check-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
              required
            />
            <div v-if="v$.title.$anyDirty && v$.title.$invalid">
              <small class="form-text text-danger" v-for="error of v$.title.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./permit-safety-check-update.component.ts"></script>
