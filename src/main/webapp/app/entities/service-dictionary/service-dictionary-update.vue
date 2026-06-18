<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.serviceDictionary.home.createOrEditLabel" data-cy="ServiceDictionaryCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.serviceDictionary.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="serviceDictionary.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="serviceDictionary.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{ t$('cmmsApplicationApp.serviceDictionary.category') }}</label>
            <input
              type="text"
              class="form-control"
              name="category"
              id="service-dictionary-category"
              data-cy="category"
              :class="{ valid: !v$.category.$invalid, invalid: v$.category.$invalid }"
              v-model="v$.category.$model"
            />
            <div v-if="v$.category.$anyDirty && v$.category.$invalid">
              <small class="form-text text-danger" v-for="error of v$.category.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{
              t$('cmmsApplicationApp.serviceDictionary.isicActivityTitle')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="isicActivityTitle"
              id="service-dictionary-isicActivityTitle"
              data-cy="isicActivityTitle"
              :class="{ valid: !v$.isicActivityTitle.$invalid, invalid: v$.isicActivityTitle.$invalid }"
              v-model="v$.isicActivityTitle.$model"
            />
            <div v-if="v$.isicActivityTitle.$anyDirty && v$.isicActivityTitle.$invalid">
              <small class="form-text text-danger" v-for="error of v$.isicActivityTitle.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{ t$('cmmsApplicationApp.serviceDictionary.isicCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="isicCode"
              id="service-dictionary-isicCode"
              data-cy="isicCode"
              :class="{ valid: !v$.isicCode.$invalid, invalid: v$.isicCode.$invalid }"
              v-model="v$.isicCode.$model"
            />
            <div v-if="v$.isicCode.$anyDirty && v$.isicCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.isicCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{ t$('cmmsApplicationApp.serviceDictionary.sapCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="sapCode"
              id="service-dictionary-sapCode"
              data-cy="sapCode"
              :class="{ valid: !v$.sapCode.$invalid, invalid: v$.sapCode.$invalid }"
              v-model="v$.sapCode.$model"
            />
            <div v-if="v$.sapCode.$anyDirty && v$.sapCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sapCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{
              t$('cmmsApplicationApp.serviceDictionary.serviceAction')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="serviceAction"
              id="service-dictionary-serviceAction"
              data-cy="serviceAction"
              :class="{ valid: !v$.serviceAction.$invalid, invalid: v$.serviceAction.$invalid }"
              v-model="v$.serviceAction.$model"
            />
            <div v-if="v$.serviceAction.$anyDirty && v$.serviceAction.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serviceAction.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{
              t$('cmmsApplicationApp.serviceDictionary.serviceMaster')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="serviceMaster"
              id="service-dictionary-serviceMaster"
              data-cy="serviceMaster"
              :class="{ valid: !v$.serviceMaster.$invalid, invalid: v$.serviceMaster.$invalid }"
              v-model="v$.serviceMaster.$model"
            />
            <div v-if="v$.serviceMaster.$anyDirty && v$.serviceMaster.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serviceMaster.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{
              t$('cmmsApplicationApp.serviceDictionary.serviceMasterDefinition')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="serviceMasterDefinition"
              id="service-dictionary-serviceMasterDefinition"
              data-cy="serviceMasterDefinition"
              :class="{ valid: !v$.serviceMasterDefinition.$invalid, invalid: v$.serviceMasterDefinition.$invalid }"
              v-model="v$.serviceMasterDefinition.$model"
            />
            <div v-if="v$.serviceMasterDefinition.$anyDirty && v$.serviceMasterDefinition.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serviceMasterDefinition.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="service-dictionary">{{ t$('cmmsApplicationApp.serviceDictionary.subCategory') }}</label>
            <input
              type="text"
              class="form-control"
              name="subCategory"
              id="service-dictionary-subCategory"
              data-cy="subCategory"
              :class="{ valid: !v$.subCategory.$invalid, invalid: v$.subCategory.$invalid }"
              v-model="v$.subCategory.$model"
            />
            <div v-if="v$.subCategory.$anyDirty && v$.subCategory.$invalid">
              <small class="form-text text-danger" v-for="error of v$.subCategory.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./service-dictionary-update.component.ts"></script>
