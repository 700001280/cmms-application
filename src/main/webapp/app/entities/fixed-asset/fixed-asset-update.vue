<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.fixedAsset.home.createOrEditLabel" data-cy="FixedAssetCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.fixedAsset.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="fixedAsset.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="fixedAsset.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.acquiredDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-acquiredDate"
                data-cy="acquiredDate"
                type="datetime-local"
                class="form-control"
                name="acquiredDate"
                :class="{ valid: !v$.acquiredDate.$invalid, invalid: v$.acquiredDate.$invalid }"
                :value="convertDateTimeFromServer(v$.acquiredDate.$model)"
                @change="updateInstantField('acquiredDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.assetCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="assetCode"
              id="fixed-asset-assetCode"
              data-cy="assetCode"
              :class="{ valid: !v$.assetCode.$invalid, invalid: v$.assetCode.$invalid }"
              v-model="v$.assetCode.$model"
            />
            <div v-if="v$.assetCode.$anyDirty && v$.assetCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.assetCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.capitalizedDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-capitalizedDate"
                data-cy="capitalizedDate"
                type="datetime-local"
                class="form-control"
                name="capitalizedDate"
                :class="{ valid: !v$.capitalizedDate.$invalid, invalid: v$.capitalizedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.capitalizedDate.$model)"
                @change="updateInstantField('capitalizedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.capitalizedValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="capitalizedValue"
              id="fixed-asset-capitalizedValue"
              data-cy="capitalizedValue"
              :class="{ valid: !v$.capitalizedValue.$invalid, invalid: v$.capitalizedValue.$invalid }"
              v-model.number="v$.capitalizedValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.depreciationRate') }}</label>
            <input
              type="number"
              class="form-control"
              name="depreciationRate"
              id="fixed-asset-depreciationRate"
              data-cy="depreciationRate"
              :class="{ valid: !v$.depreciationRate.$invalid, invalid: v$.depreciationRate.$invalid }"
              v-model.number="v$.depreciationRate.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.depreciationStartDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-depreciationStartDate"
                data-cy="depreciationStartDate"
                type="datetime-local"
                class="form-control"
                name="depreciationStartDate"
                :class="{ valid: !v$.depreciationStartDate.$invalid, invalid: v$.depreciationStartDate.$invalid }"
                :value="convertDateTimeFromServer(v$.depreciationStartDate.$model)"
                @change="updateInstantField('depreciationStartDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.depreciationYear') }}</label>
            <input
              type="number"
              class="form-control"
              name="depreciationYear"
              id="fixed-asset-depreciationYear"
              data-cy="depreciationYear"
              :class="{ valid: !v$.depreciationYear.$invalid, invalid: v$.depreciationYear.$invalid }"
              v-model.number="v$.depreciationYear.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="fixed-asset-description"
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
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.disposedDate') }}</label>
            <div class="d-flex">
              <input
                id="fixed-asset-disposedDate"
                data-cy="disposedDate"
                type="datetime-local"
                class="form-control"
                name="disposedDate"
                :class="{ valid: !v$.disposedDate.$invalid, invalid: v$.disposedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.disposedDate.$model)"
                @change="updateInstantField('disposedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.localDescription') }}</label>
            <input
              type="text"
              class="form-control"
              name="localDescription"
              id="fixed-asset-localDescription"
              data-cy="localDescription"
              :class="{ valid: !v$.localDescription.$invalid, invalid: v$.localDescription.$invalid }"
              v-model="v$.localDescription.$model"
            />
            <div v-if="v$.localDescription.$anyDirty && v$.localDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.localDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="fixed-asset-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="fixed-asset">{{ t$('cmmsApplicationApp.fixedAsset.projectNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="projectNumber"
              id="fixed-asset-projectNumber"
              data-cy="projectNumber"
              :class="{ valid: !v$.projectNumber.$invalid, invalid: v$.projectNumber.$invalid }"
              v-model="v$.projectNumber.$model"
            />
            <div v-if="v$.projectNumber.$anyDirty && v$.projectNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.projectNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./fixed-asset-update.component.ts"></script>
