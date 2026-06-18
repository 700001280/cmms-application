<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.objectFailureInformation.home.createOrEditLabel" data-cy="ObjectFailureInformationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.objectFailureInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="objectFailureInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="objectFailureInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-information">{{
              t$('cmmsApplicationApp.objectFailureInformation.directCause')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="directCause"
              id="object-failure-information-directCause"
              data-cy="directCause"
              :class="{ valid: !v$.directCause.$invalid, invalid: v$.directCause.$invalid }"
              v-model="v$.directCause.$model"
            />
            <div v-if="v$.directCause.$anyDirty && v$.directCause.$invalid">
              <small class="form-text text-danger" v-for="error of v$.directCause.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-information">{{
              t$('cmmsApplicationApp.objectFailureInformation.influence')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="influence"
              id="object-failure-information-influence"
              data-cy="influence"
              :class="{ valid: !v$.influence.$invalid, invalid: v$.influence.$invalid }"
              v-model="v$.influence.$model"
            />
            <div v-if="v$.influence.$anyDirty && v$.influence.$invalid">
              <small class="form-text text-danger" v-for="error of v$.influence.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-information">{{
              t$('cmmsApplicationApp.objectFailureInformation.rootCause')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="rootCause"
              id="object-failure-information-rootCause"
              data-cy="rootCause"
              :class="{ valid: !v$.rootCause.$invalid, invalid: v$.rootCause.$invalid }"
              v-model="v$.rootCause.$model"
            />
            <div v-if="v$.rootCause.$anyDirty && v$.rootCause.$invalid">
              <small class="form-text text-danger" v-for="error of v$.rootCause.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-information">{{
              t$('cmmsApplicationApp.objectFailureInformation.solution')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="solution"
              id="object-failure-information-solution"
              data-cy="solution"
              :class="{ valid: !v$.solution.$invalid, invalid: v$.solution.$invalid }"
              v-model="v$.solution.$model"
            />
            <div v-if="v$.solution.$anyDirty && v$.solution.$invalid">
              <small class="form-text text-danger" v-for="error of v$.solution.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-information">{{
              t$('cmmsApplicationApp.objectFailureInformation.suggestion')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="suggestion"
              id="object-failure-information-suggestion"
              data-cy="suggestion"
              :class="{ valid: !v$.suggestion.$invalid, invalid: v$.suggestion.$invalid }"
              v-model="v$.suggestion.$model"
            />
            <div v-if="v$.suggestion.$anyDirty && v$.suggestion.$invalid">
              <small class="form-text text-danger" v-for="error of v$.suggestion.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./object-failure-information-update.component.ts"></script>
