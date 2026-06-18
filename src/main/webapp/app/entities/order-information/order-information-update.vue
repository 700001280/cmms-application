<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.orderInformation.home.createOrEditLabel" data-cy="OrderInformationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.orderInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="orderInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="orderInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.barcodeMessage') }}</label>
            <input
              type="text"
              class="form-control"
              name="barcodeMessage"
              id="order-information-barcodeMessage"
              data-cy="barcodeMessage"
              :class="{ valid: !v$.barcodeMessage.$invalid, invalid: v$.barcodeMessage.$invalid }"
              v-model="v$.barcodeMessage.$model"
            />
            <div v-if="v$.barcodeMessage.$anyDirty && v$.barcodeMessage.$invalid">
              <small class="form-text text-danger" v-for="error of v$.barcodeMessage.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.color') }}</label>
            <input
              type="text"
              class="form-control"
              name="color"
              id="order-information-color"
              data-cy="color"
              :class="{ valid: !v$.color.$invalid, invalid: v$.color.$invalid }"
              v-model="v$.color.$model"
            />
            <div v-if="v$.color.$anyDirty && v$.color.$invalid">
              <small class="form-text text-danger" v-for="error of v$.color.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.grade') }}</label>
            <input
              type="text"
              class="form-control"
              name="grade"
              id="order-information-grade"
              data-cy="grade"
              :class="{ valid: !v$.grade.$invalid, invalid: v$.grade.$invalid }"
              v-model="v$.grade.$model"
            />
            <div v-if="v$.grade.$anyDirty && v$.grade.$invalid">
              <small class="form-text text-danger" v-for="error of v$.grade.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.labelTemplate') }}</label>
            <input
              type="text"
              class="form-control"
              name="labelTemplate"
              id="order-information-labelTemplate"
              data-cy="labelTemplate"
              :class="{ valid: !v$.labelTemplate.$invalid, invalid: v$.labelTemplate.$invalid }"
              v-model="v$.labelTemplate.$model"
            />
            <div v-if="v$.labelTemplate.$anyDirty && v$.labelTemplate.$invalid">
              <small class="form-text text-danger" v-for="error of v$.labelTemplate.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.labelUrl') }}</label>
            <input
              type="text"
              class="form-control"
              name="labelUrl"
              id="order-information-labelUrl"
              data-cy="labelUrl"
              :class="{ valid: !v$.labelUrl.$invalid, invalid: v$.labelUrl.$invalid }"
              v-model="v$.labelUrl.$model"
            />
            <div v-if="v$.labelUrl.$anyDirty && v$.labelUrl.$invalid">
              <small class="form-text text-danger" v-for="error of v$.labelUrl.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.mrpController') }}</label>
            <input
              type="text"
              class="form-control"
              name="mrpController"
              id="order-information-mrpController"
              data-cy="mrpController"
              :class="{ valid: !v$.mrpController.$invalid, invalid: v$.mrpController.$invalid }"
              v-model="v$.mrpController.$model"
            />
            <div v-if="v$.mrpController.$anyDirty && v$.mrpController.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mrpController.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.processOrder') }}</label>
            <input
              type="text"
              class="form-control"
              name="processOrder"
              id="order-information-processOrder"
              data-cy="processOrder"
              :class="{ valid: !v$.processOrder.$invalid, invalid: v$.processOrder.$invalid }"
              v-model="v$.processOrder.$model"
            />
            <div v-if="v$.processOrder.$anyDirty && v$.processOrder.$invalid">
              <small class="form-text text-danger" v-for="error of v$.processOrder.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.productBatch') }}</label>
            <input
              type="text"
              class="form-control"
              name="productBatch"
              id="order-information-productBatch"
              data-cy="productBatch"
              :class="{ valid: !v$.productBatch.$invalid, invalid: v$.productBatch.$invalid }"
              v-model="v$.productBatch.$model"
            />
            <div v-if="v$.productBatch.$anyDirty && v$.productBatch.$invalid">
              <small class="form-text text-danger" v-for="error of v$.productBatch.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{
              t$('cmmsApplicationApp.orderInformation.productMaterial')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterial"
              id="order-information-productMaterial"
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
            <label class="form-control-label" for="order-information">{{
              t$('cmmsApplicationApp.orderInformation.productMaterialDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="productMaterialDesc"
              id="order-information-productMaterialDesc"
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
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.quantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="order-information-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.recipeGroup') }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroup"
              id="order-information-recipeGroup"
              data-cy="recipeGroup"
              :class="{ valid: !v$.recipeGroup.$invalid, invalid: v$.recipeGroup.$invalid }"
              v-model="v$.recipeGroup.$model"
            />
            <div v-if="v$.recipeGroup.$anyDirty && v$.recipeGroup.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recipeGroup.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="order-information">{{
              t$('cmmsApplicationApp.orderInformation.recipeGroupDesc')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recipeGroupDesc"
              id="order-information-recipeGroupDesc"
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
            <label class="form-control-label" for="order-information">{{ t$('cmmsApplicationApp.orderInformation.uom') }}</label>
            <input
              type="text"
              class="form-control"
              name="uom"
              id="order-information-uom"
              data-cy="uom"
              :class="{ valid: !v$.uom.$invalid, invalid: v$.uom.$invalid }"
              v-model="v$.uom.$model"
            />
            <div v-if="v$.uom.$anyDirty && v$.uom.$invalid">
              <small class="form-text text-danger" v-for="error of v$.uom.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./order-information-update.component.ts"></script>
