<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.materialDictionary.home.createOrEditLabel" data-cy="MaterialDictionaryCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.materialDictionary.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialDictionary.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialDictionary.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.classAbbrivaition')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="classAbbrivaition"
              id="material-dictionary-classAbbrivaition"
              data-cy="classAbbrivaition"
              :class="{ valid: !v$.classAbbrivaition.$invalid, invalid: v$.classAbbrivaition.$invalid }"
              v-model="v$.classAbbrivaition.$model"
            />
            <div v-if="v$.classAbbrivaition.$anyDirty && v$.classAbbrivaition.$invalid">
              <small class="form-text text-danger" v-for="error of v$.classAbbrivaition.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.classDefinition')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="classDefinition"
              id="material-dictionary-classDefinition"
              data-cy="classDefinition"
              :class="{ valid: !v$.classDefinition.$invalid, invalid: v$.classDefinition.$invalid }"
              v-model="v$.classDefinition.$model"
            />
            <div v-if="v$.classDefinition.$anyDirty && v$.classDefinition.$invalid">
              <small class="form-text text-danger" v-for="error of v$.classDefinition.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.directMaterial')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="directMaterial"
              id="material-dictionary-directMaterial"
              data-cy="directMaterial"
              :class="{ valid: !v$.directMaterial.$invalid, invalid: v$.directMaterial.$invalid }"
              v-model="v$.directMaterial.$model"
            />
            <div v-if="v$.directMaterial.$anyDirty && v$.directMaterial.$invalid">
              <small class="form-text text-danger" v-for="error of v$.directMaterial.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{ t$('cmmsApplicationApp.materialDictionary.itemRef') }}</label>
            <input
              type="text"
              class="form-control"
              name="itemRef"
              id="material-dictionary-itemRef"
              data-cy="itemRef"
              :class="{ valid: !v$.itemRef.$invalid, invalid: v$.itemRef.$invalid }"
              v-model="v$.itemRef.$model"
            />
            <div v-if="v$.itemRef.$anyDirty && v$.itemRef.$invalid">
              <small class="form-text text-danger" v-for="error of v$.itemRef.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.mandatoryInd')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="mandatoryInd"
              id="material-dictionary-mandatoryInd"
              data-cy="mandatoryInd"
              :class="{ valid: !v$.mandatoryInd.$invalid, invalid: v$.mandatoryInd.$invalid }"
              v-model="v$.mandatoryInd.$model"
            />
            <div v-if="v$.mandatoryInd.$anyDirty && v$.mandatoryInd.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mandatoryInd.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.materialClass')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="materialClass"
              id="material-dictionary-materialClass"
              data-cy="materialClass"
              :class="{ valid: !v$.materialClass.$invalid, invalid: v$.materialClass.$invalid }"
              v-model="v$.materialClass.$model"
            />
            <div v-if="v$.materialClass.$anyDirty && v$.materialClass.$invalid">
              <small class="form-text text-danger" v-for="error of v$.materialClass.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{ t$('cmmsApplicationApp.materialDictionary.podSeq') }}</label>
            <input
              type="text"
              class="form-control"
              name="podSeq"
              id="material-dictionary-podSeq"
              data-cy="podSeq"
              :class="{ valid: !v$.podSeq.$invalid, invalid: v$.podSeq.$invalid }"
              v-model="v$.podSeq.$model"
            />
            <div v-if="v$.podSeq.$anyDirty && v$.podSeq.$invalid">
              <small class="form-text text-danger" v-for="error of v$.podSeq.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{ t$('cmmsApplicationApp.materialDictionary.property') }}</label>
            <input
              type="text"
              class="form-control"
              name="property"
              id="material-dictionary-property"
              data-cy="property"
              :class="{ valid: !v$.property.$invalid, invalid: v$.property.$invalid }"
              v-model="v$.property.$model"
            />
            <div v-if="v$.property.$anyDirty && v$.property.$invalid">
              <small class="form-text text-danger" v-for="error of v$.property.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.propertyAbbreviation')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="propertyAbbreviation"
              id="material-dictionary-propertyAbbreviation"
              data-cy="propertyAbbreviation"
              :class="{ valid: !v$.propertyAbbreviation.$invalid, invalid: v$.propertyAbbreviation.$invalid }"
              v-model="v$.propertyAbbreviation.$model"
            />
            <div v-if="v$.propertyAbbreviation.$anyDirty && v$.propertyAbbreviation.$invalid">
              <small class="form-text text-danger" v-for="error of v$.propertyAbbreviation.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{
              t$('cmmsApplicationApp.materialDictionary.propertyDefinition')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="propertyDefinition"
              id="material-dictionary-propertyDefinition"
              data-cy="propertyDefinition"
              :class="{ valid: !v$.propertyDefinition.$invalid, invalid: v$.propertyDefinition.$invalid }"
              v-model="v$.propertyDefinition.$model"
            />
            <div v-if="v$.propertyDefinition.$anyDirty && v$.propertyDefinition.$invalid">
              <small class="form-text text-danger" v-for="error of v$.propertyDefinition.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-dictionary">{{ t$('cmmsApplicationApp.materialDictionary.sfdSeq') }}</label>
            <input
              type="text"
              class="form-control"
              name="sfdSeq"
              id="material-dictionary-sfdSeq"
              data-cy="sfdSeq"
              :class="{ valid: !v$.sfdSeq.$invalid, invalid: v$.sfdSeq.$invalid }"
              v-model="v$.sfdSeq.$model"
            />
            <div v-if="v$.sfdSeq.$anyDirty && v$.sfdSeq.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sfdSeq.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./material-dictionary-update.component.ts"></script>
