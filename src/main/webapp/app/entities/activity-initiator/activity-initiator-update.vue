<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.activityInitiator.home.createOrEditLabel" data-cy="ActivityInitiatorCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.activityInitiator.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="activityInitiator.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="activityInitiator.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity-initiator">{{ t$('cmmsApplicationApp.activityInitiator.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="activity-initiator-code"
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
            <label class="form-control-label" for="activity-initiator">{{ t$('cmmsApplicationApp.activityInitiator.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="activity-initiator-description"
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
            <label class="form-control-label" for="activity-initiator">{{ t$('cmmsApplicationApp.activityInitiator.showEnable') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="showEnable"
              id="activity-initiator-showEnable"
              data-cy="showEnable"
              :class="{ valid: !v$.showEnable.$invalid, invalid: v$.showEnable.$invalid }"
              v-model="v$.showEnable.$model"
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
<script lang="ts" src="./activity-initiator-update.component.ts"></script>
