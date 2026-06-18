<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.labelPrintHistorical.home.createOrEditLabel" data-cy="LabelPrintHistoricalCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.labelPrintHistorical.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="labelPrintHistorical.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="labelPrintHistorical.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.mrpController')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="mrpController"
              id="label-print-historical-mrpController"
              data-cy="mrpController"
              :class="{ valid: !v$.mrpController.$invalid, invalid: v$.mrpController.$invalid }"
              v-model="v$.mrpController.$model"
            />
            <div v-if="v$.mrpController.$anyDirty && v$.mrpController.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mrpController.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.barcodeMessage')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="barcodeMessage"
              id="label-print-historical-barcodeMessage"
              data-cy="barcodeMessage"
              :class="{ valid: !v$.barcodeMessage.$invalid, invalid: v$.barcodeMessage.$invalid }"
              v-model="v$.barcodeMessage.$model"
            />
            <div v-if="v$.barcodeMessage.$anyDirty && v$.barcodeMessage.$invalid">
              <small class="form-text text-danger" v-for="error of v$.barcodeMessage.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{ t$('cmmsApplicationApp.labelPrintHistorical.color') }}</label>
            <input
              type="text"
              class="form-control"
              name="color"
              id="label-print-historical-color"
              data-cy="color"
              :class="{ valid: !v$.color.$invalid, invalid: v$.color.$invalid }"
              v-model="v$.color.$model"
            />
            <div v-if="v$.color.$anyDirty && v$.color.$invalid">
              <small class="form-text text-danger" v-for="error of v$.color.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.createdBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="label-print-historical-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
            <div v-if="v$.createdBy.$anyDirty && v$.createdBy.$invalid">
              <small class="form-text text-danger" v-for="error of v$.createdBy.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="label-print-historical-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{ t$('cmmsApplicationApp.labelPrintHistorical.grade') }}</label>
            <input
              type="text"
              class="form-control"
              name="grade"
              id="label-print-historical-grade"
              data-cy="grade"
              :class="{ valid: !v$.grade.$invalid, invalid: v$.grade.$invalid }"
              v-model="v$.grade.$model"
            />
            <div v-if="v$.grade.$anyDirty && v$.grade.$invalid">
              <small class="form-text text-danger" v-for="error of v$.grade.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.labelText')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="labelText"
              id="label-print-historical-labelText"
              data-cy="labelText"
              :class="{ valid: !v$.labelText.$invalid, invalid: v$.labelText.$invalid }"
              v-model="v$.labelText.$model"
            />
            <div v-if="v$.labelText.$anyDirty && v$.labelText.$invalid">
              <small class="form-text text-danger" v-for="error of v$.labelText.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="label-print-historical-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
            <div v-if="v$.lastModifiedBy.$anyDirty && v$.lastModifiedBy.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lastModifiedBy.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="label-print-historical-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.processOrder')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="processOrder"
              id="label-print-historical-processOrder"
              data-cy="processOrder"
              :class="{ valid: !v$.processOrder.$invalid, invalid: v$.processOrder.$invalid }"
              v-model="v$.processOrder.$model"
            />
            <div v-if="v$.processOrder.$anyDirty && v$.processOrder.$invalid">
              <small class="form-text text-danger" v-for="error of v$.processOrder.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.productBatch')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productBatch"
              id="label-print-historical-productBatch"
              data-cy="productBatch"
              :class="{ valid: !v$.productBatch.$invalid, invalid: v$.productBatch.$invalid }"
              v-model="v$.productBatch.$model"
            />
            <div v-if="v$.productBatch.$anyDirty && v$.productBatch.$invalid">
              <small class="form-text text-danger" v-for="error of v$.productBatch.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.productMaterial')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterial"
              id="label-print-historical-productMaterial"
              data-cy="productMaterial"
              :class="{ valid: !v$.productMaterial.$invalid, invalid: v$.productMaterial.$invalid }"
              v-model="v$.productMaterial.$model"
            />
            <div v-if="v$.productMaterial.$anyDirty && v$.productMaterial.$invalid">
              <small class="form-text text-danger" v-for="error of v$.productMaterial.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.productMaterialDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterialDesc"
              id="label-print-historical-productMaterialDesc"
              data-cy="productMaterialDesc"
              :class="{ valid: !v$.productMaterialDesc.$invalid, invalid: v$.productMaterialDesc.$invalid }"
              v-model="v$.productMaterialDesc.$model"
            />
            <div v-if="v$.productMaterialDesc.$anyDirty && v$.productMaterialDesc.$invalid">
              <small class="form-text text-danger" v-for="error of v$.productMaterialDesc.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.recipeGroup')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroup"
              id="label-print-historical-recipeGroup"
              data-cy="recipeGroup"
              :class="{ valid: !v$.recipeGroup.$invalid, invalid: v$.recipeGroup.$invalid }"
              v-model="v$.recipeGroup.$model"
            />
            <div v-if="v$.recipeGroup.$anyDirty && v$.recipeGroup.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recipeGroup.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.recipeGroupDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroupDesc"
              id="label-print-historical-recipeGroupDesc"
              data-cy="recipeGroupDesc"
              :class="{ valid: !v$.recipeGroupDesc.$invalid, invalid: v$.recipeGroupDesc.$invalid }"
              v-model="v$.recipeGroupDesc.$model"
            />
            <div v-if="v$.recipeGroupDesc.$anyDirty && v$.recipeGroupDesc.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recipeGroupDesc.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.serialNumber')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="serialNumber"
              id="label-print-historical-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model.number="v$.serialNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="label-print-historical">{{
              t$('cmmsApplicationApp.labelPrintHistorical.sublotNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="sublotNumber"
              id="label-print-historical-sublotNumber"
              data-cy="sublotNumber"
              :class="{ valid: !v$.sublotNumber.$invalid, invalid: v$.sublotNumber.$invalid }"
              v-model="v$.sublotNumber.$model"
            />
            <div v-if="v$.sublotNumber.$anyDirty && v$.sublotNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sublotNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./label-print-historical-update.component.ts"></script>
