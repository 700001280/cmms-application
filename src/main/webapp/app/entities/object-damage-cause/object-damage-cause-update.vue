<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.objectDamageCause.home.createOrEditLabel" data-cy="ObjectDamageCauseCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.objectDamageCause.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="objectDamageCause.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="objectDamageCause.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-damage-cause">{{ t$('cmmsApplicationApp.objectDamageCause.causeCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="causeCode"
              id="object-damage-cause-causeCode"
              data-cy="causeCode"
              :class="{ valid: !v$.causeCode.$invalid, invalid: v$.causeCode.$invalid }"
              v-model="v$.causeCode.$model"
              required
            />
            <div v-if="v$.causeCode.$anyDirty && v$.causeCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.causeCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-damage-cause">{{
              t$('cmmsApplicationApp.objectDamageCause.causeCodeDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="causeCodeDescription"
              id="object-damage-cause-causeCodeDescription"
              data-cy="causeCodeDescription"
              :class="{ valid: !v$.causeCodeDescription.$invalid, invalid: v$.causeCodeDescription.$invalid }"
              v-model="v$.causeCodeDescription.$model"
              required
            />
            <div v-if="v$.causeCodeDescription.$anyDirty && v$.causeCodeDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.causeCodeDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-damage-cause">{{ t$('cmmsApplicationApp.objectDamageCause.codeGroup') }}</label>
            <input
              type="text"
              class="form-control"
              name="codeGroup"
              id="object-damage-cause-codeGroup"
              data-cy="codeGroup"
              :class="{ valid: !v$.codeGroup.$invalid, invalid: v$.codeGroup.$invalid }"
              v-model="v$.codeGroup.$model"
              required
            />
            <div v-if="v$.codeGroup.$anyDirty && v$.codeGroup.$invalid">
              <small class="form-text text-danger" v-for="error of v$.codeGroup.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="object-damage-cause">{{
              t$('cmmsApplicationApp.objectDamageCause.codeGroupDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="codeGroupDescription"
              id="object-damage-cause-codeGroupDescription"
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
            <label class="form-control-label" for="object-damage-cause">{{ t$('cmmsApplicationApp.objectDamageCause.explanation') }}</label>
            <input
              type="text"
              class="form-control"
              name="explanation"
              id="object-damage-cause-explanation"
              data-cy="explanation"
              :class="{ valid: !v$.explanation.$invalid, invalid: v$.explanation.$invalid }"
              v-model="v$.explanation.$model"
              required
            />
            <div v-if="v$.explanation.$anyDirty && v$.explanation.$invalid">
              <small class="form-text text-danger" v-for="error of v$.explanation.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./object-damage-cause-update.component.ts"></script>
