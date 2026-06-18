<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.documentation.home.createOrEditLabel" data-cy="DocumentationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.documentation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="documentation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="documentation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.filename') }}</label>
            <input
              type="text"
              class="form-control"
              name="filename"
              id="documentation-filename"
              data-cy="filename"
              :class="{ valid: !v$.filename.$invalid, invalid: v$.filename.$invalid }"
              v-model="v$.filename.$model"
              required
            />
            <div v-if="v$.filename.$anyDirty && v$.filename.$invalid">
              <small class="form-text text-danger" v-for="error of v$.filename.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.filepath') }}</label>
            <input
              type="text"
              class="form-control"
              name="filepath"
              id="documentation-filepath"
              data-cy="filepath"
              :class="{ valid: !v$.filepath.$invalid, invalid: v$.filepath.$invalid }"
              v-model="v$.filepath.$model"
            />
            <div v-if="v$.filepath.$anyDirty && v$.filepath.$invalid">
              <small class="form-text text-danger" v-for="error of v$.filepath.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.filetype') }}</label>
            <input
              type="text"
              class="form-control"
              name="filetype"
              id="documentation-filetype"
              data-cy="filetype"
              :class="{ valid: !v$.filetype.$invalid, invalid: v$.filetype.$invalid }"
              v-model="v$.filetype.$model"
            />
            <div v-if="v$.filetype.$anyDirty && v$.filetype.$invalid">
              <small class="form-text text-danger" v-for="error of v$.filetype.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.length') }}</label>
            <input
              type="number"
              class="form-control"
              name="length"
              id="documentation-length"
              data-cy="length"
              :class="{ valid: !v$.length.$invalid, invalid: v$.length.$invalid }"
              v-model.number="v$.length.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.md5code') }}</label>
            <input
              type="text"
              class="form-control"
              name="md5code"
              id="documentation-md5code"
              data-cy="md5code"
              :class="{ valid: !v$.md5code.$invalid, invalid: v$.md5code.$invalid }"
              v-model="v$.md5code.$model"
            />
            <div v-if="v$.md5code.$anyDirty && v$.md5code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.md5code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.originalFileName') }}</label>
            <input
              type="text"
              class="form-control"
              name="originalFileName"
              id="documentation-originalFileName"
              data-cy="originalFileName"
              :class="{ valid: !v$.originalFileName.$invalid, invalid: v$.originalFileName.$invalid }"
              v-model="v$.originalFileName.$model"
              required
            />
            <div v-if="v$.originalFileName.$anyDirty && v$.originalFileName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.originalFileName.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.shaValue') }}</label>
            <input
              type="text"
              class="form-control"
              name="shaValue"
              id="documentation-shaValue"
              data-cy="shaValue"
              :class="{ valid: !v$.shaValue.$invalid, invalid: v$.shaValue.$invalid }"
              v-model="v$.shaValue.$model"
            />
            <div v-if="v$.shaValue.$anyDirty && v$.shaValue.$invalid">
              <small class="form-text text-danger" v-for="error of v$.shaValue.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="documentation">{{ t$('cmmsApplicationApp.documentation.uploadDate') }}</label>
            <div class="d-flex">
              <input
                id="documentation-uploadDate"
                data-cy="uploadDate"
                type="datetime-local"
                class="form-control"
                name="uploadDate"
                :class="{ valid: !v$.uploadDate.$invalid, invalid: v$.uploadDate.$invalid }"
                :value="convertDateTimeFromServer(v$.uploadDate.$model)"
                @change="updateInstantField('uploadDate', $event)"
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
<script lang="ts" src="./documentation-update.component.ts"></script>
