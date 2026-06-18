<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.billOfMaterial.home.createOrEditLabel" data-cy="BillOfMaterialCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.billOfMaterial.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="billOfMaterial.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="billOfMaterial.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.constTypeMaterial') }}</label>
            <input
              type="text"
              class="form-control"
              name="constTypeMaterial"
              id="bill-of-material-constTypeMaterial"
              data-cy="constTypeMaterial"
              :class="{ valid: !v$.constTypeMaterial.$invalid, invalid: v$.constTypeMaterial.$invalid }"
              v-model="v$.constTypeMaterial.$model"
            />
            <div v-if="v$.constTypeMaterial.$anyDirty && v$.constTypeMaterial.$invalid">
              <small class="form-text text-danger" v-for="error of v$.constTypeMaterial.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="bill-of-material-description"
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
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.dimension') }}</label>
            <input
              type="text"
              class="form-control"
              name="dimension"
              id="bill-of-material-dimension"
              data-cy="dimension"
              :class="{ valid: !v$.dimension.$invalid, invalid: v$.dimension.$invalid }"
              v-model="v$.dimension.$model"
            />
            <div v-if="v$.dimension.$anyDirty && v$.dimension.$invalid">
              <small class="form-text text-danger" v-for="error of v$.dimension.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.drawingNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="drawingNumber"
              id="bill-of-material-drawingNumber"
              data-cy="drawingNumber"
              :class="{ valid: !v$.drawingNumber.$invalid, invalid: v$.drawingNumber.$invalid }"
              v-model="v$.drawingNumber.$model"
            />
            <div v-if="v$.drawingNumber.$anyDirty && v$.drawingNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.drawingNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.ehssCritical') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="ehssCritical"
              id="bill-of-material-ehssCritical"
              data-cy="ehssCritical"
              :class="{ valid: !v$.ehssCritical.$invalid, invalid: v$.ehssCritical.$invalid }"
              v-model="v$.ehssCritical.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.grossWeight') }}</label>
            <input
              type="number"
              class="form-control"
              name="grossWeight"
              id="bill-of-material-grossWeight"
              data-cy="grossWeight"
              :class="{ valid: !v$.grossWeight.$invalid, invalid: v$.grossWeight.$invalid }"
              v-model.number="v$.grossWeight.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.localDescription') }}</label>
            <input
              type="text"
              class="form-control"
              name="localDescription"
              id="bill-of-material-localDescription"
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
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.modelNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="modelNumber"
              id="bill-of-material-modelNumber"
              data-cy="modelNumber"
              :class="{ valid: !v$.modelNumber.$invalid, invalid: v$.modelNumber.$invalid }"
              v-model="v$.modelNumber.$model"
            />
            <div v-if="v$.modelNumber.$anyDirty && v$.modelNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.modelNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.partNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="partNumber"
              id="bill-of-material-partNumber"
              data-cy="partNumber"
              :class="{ valid: !v$.partNumber.$invalid, invalid: v$.partNumber.$invalid }"
              v-model="v$.partNumber.$model"
            />
            <div v-if="v$.partNumber.$anyDirty && v$.partNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.partNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.regulatory') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="regulatory"
              id="bill-of-material-regulatory"
              data-cy="regulatory"
              :class="{ valid: !v$.regulatory.$invalid, invalid: v$.regulatory.$invalid }"
              v-model="v$.regulatory.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.safetyStock') }}</label>
            <input
              type="number"
              class="form-control"
              name="safetyStock"
              id="bill-of-material-safetyStock"
              data-cy="safetyStock"
              :class="{ valid: !v$.safetyStock.$invalid, invalid: v$.safetyStock.$invalid }"
              v-model.number="v$.safetyStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.serialNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="bill-of-material-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
            <div v-if="v$.serialNumber.$anyDirty && v$.serialNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serialNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.setSize') }}</label>
            <input
              type="number"
              class="form-control"
              name="setSize"
              id="bill-of-material-setSize"
              data-cy="setSize"
              :class="{ valid: !v$.setSize.$invalid, invalid: v$.setSize.$invalid }"
              v-model.number="v$.setSize.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="bill-of-material">{{ t$('cmmsApplicationApp.billOfMaterial.tag') }}</label>
            <input
              type="text"
              class="form-control"
              name="tag"
              id="bill-of-material-tag"
              data-cy="tag"
              :class="{ valid: !v$.tag.$invalid, invalid: v$.tag.$invalid }"
              v-model="v$.tag.$model"
            />
            <div v-if="v$.tag.$anyDirty && v$.tag.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tag.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./bill-of-material-update.component.ts"></script>
