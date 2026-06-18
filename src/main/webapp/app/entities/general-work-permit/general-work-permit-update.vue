<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.generalWorkPermit.home.createOrEditLabel" data-cy="GeneralWorkPermitCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.generalWorkPermit.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="generalWorkPermit.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="generalWorkPermit.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{ t$('cmmsApplicationApp.generalWorkPermit.approval') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="approval"
              id="general-work-permit-approval"
              data-cy="approval"
              :class="{ valid: !v$.approval.$invalid, invalid: v$.approval.$invalid }"
              v-model="v$.approval.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{ t$('cmmsApplicationApp.generalWorkPermit.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="general-work-permit-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{ t$('cmmsApplicationApp.generalWorkPermit.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="general-work-permit-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{ t$('cmmsApplicationApp.generalWorkPermit.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="general-work-permit-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{
              t$('cmmsApplicationApp.generalWorkPermit.planFinishTime')
            }}</label>
            <div class="d-flex">
              <input
                id="general-work-permit-planFinishTime"
                data-cy="planFinishTime"
                type="datetime-local"
                class="form-control"
                name="planFinishTime"
                :class="{ valid: !v$.planFinishTime.$invalid, invalid: v$.planFinishTime.$invalid }"
                :value="convertDateTimeFromServer(v$.planFinishTime.$model)"
                @change="updateInstantField('planFinishTime', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="general-work-permit">{{
              t$('cmmsApplicationApp.generalWorkPermit.planStartTime')
            }}</label>
            <div class="d-flex">
              <input
                id="general-work-permit-planStartTime"
                data-cy="planStartTime"
                type="datetime-local"
                class="form-control"
                name="planStartTime"
                :class="{ valid: !v$.planStartTime.$invalid, invalid: v$.planStartTime.$invalid }"
                :value="convertDateTimeFromServer(v$.planStartTime.$model)"
                @change="updateInstantField('planStartTime', $event)"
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
<script lang="ts" src="./general-work-permit-update.component.ts"></script>
