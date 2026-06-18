<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.objectFailurePartCode.home.createOrEditLabel" data-cy="ObjectFailurePartCodeCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.objectFailurePartCode.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="objectFailurePartCode.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="objectFailurePartCode.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-part-code">{{
              t$('cmmsApplicationApp.objectFailurePartCode.codegroup')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="codegroup"
              id="object-failure-part-code-codegroup"
              data-cy="codegroup"
              :class="{ valid: !v$.codegroup.$invalid, invalid: v$.codegroup.$invalid }"
              v-model="v$.codegroup.$model"
              required
            />
            <div v-if="v$.codegroup.$anyDirty && v$.codegroup.$invalid">
              <small class="form-text text-danger" v-for="error of v$.codegroup.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-part-code">{{
              t$('cmmsApplicationApp.objectFailurePartCode.codeGroupDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="codeGroupDescription"
              id="object-failure-part-code-codeGroupDescription"
              data-cy="codeGroupDescription"
              :class="{ valid: !v$.codeGroupDescription.$invalid, invalid: v$.codeGroupDescription.$invalid }"
              v-model="v$.codeGroupDescription.$model"
              required
            />
            <div v-if="v$.codeGroupDescription.$anyDirty && v$.codeGroupDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.codeGroupDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-part-code">{{
              t$('cmmsApplicationApp.objectFailurePartCode.partCode')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="partCode"
              id="object-failure-part-code-partCode"
              data-cy="partCode"
              :class="{ valid: !v$.partCode.$invalid, invalid: v$.partCode.$invalid }"
              v-model="v$.partCode.$model"
              required
            />
            <div v-if="v$.partCode.$anyDirty && v$.partCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.partCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-failure-part-code">{{
              t$('cmmsApplicationApp.objectFailurePartCode.partCodeDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="partCodeDescription"
              id="object-failure-part-code-partCodeDescription"
              data-cy="partCodeDescription"
              :class="{ valid: !v$.partCodeDescription.$invalid, invalid: v$.partCodeDescription.$invalid }"
              v-model="v$.partCodeDescription.$model"
              required
            />
            <div v-if="v$.partCodeDescription.$anyDirty && v$.partCodeDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.partCodeDescription.$errors" :key="error.$uid">{{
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
<script lang="ts" src="./object-failure-part-code-update.component.ts"></script>
