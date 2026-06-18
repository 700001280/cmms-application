<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.equipment.home.createOrEditLabel" data-cy="EquipmentCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.equipment.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="equipment.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="equipment.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.acquiredDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-acquiredDate"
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
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.constTypeMaterial') }}</label>
            <input
              type="text"
              class="form-control"
              name="constTypeMaterial"
              id="equipment-constTypeMaterial"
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
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="equipment-description"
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
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.dimension') }}</label>
            <input
              type="text"
              class="form-control"
              name="dimension"
              id="equipment-dimension"
              data-cy="dimension"
              :class="{ valid: !v$.dimension.$invalid, invalid: v$.dimension.$invalid }"
              v-model="v$.dimension.$model"
            />
            <div v-if="v$.dimension.$anyDirty && v$.dimension.$invalid">
              <small class="form-text text-danger" v-for="error of v$.dimension.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.disposedDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-disposedDate"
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
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.drawingNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="drawingNumber"
              id="equipment-drawingNumber"
              data-cy="drawingNumber"
              :class="{ valid: !v$.drawingNumber.$invalid, invalid: v$.drawingNumber.$invalid }"
              v-model="v$.drawingNumber.$model"
            />
            <div v-if="v$.drawingNumber.$anyDirty && v$.drawingNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.drawingNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.ehssCritical') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="ehssCritical"
              id="equipment-ehssCritical"
              data-cy="ehssCritical"
              :class="{ valid: !v$.ehssCritical.$invalid, invalid: v$.ehssCritical.$invalid }"
              v-model="v$.ehssCritical.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.equipmentStatus') }}</label>
            <select
              class="form-control"
              name="equipmentStatus"
              :class="{ valid: !v$.equipmentStatus.$invalid, invalid: v$.equipmentStatus.$invalid }"
              v-model="v$.equipmentStatus.$model"
              id="equipment-equipmentStatus"
              data-cy="equipmentStatus"
            >
              <option
                v-for="equipmentStatus in equipmentStatusValues"
                :key="equipmentStatus"
                :value="equipmentStatus"
                :label="t$('cmmsApplicationApp.EquipmentStatus.' + equipmentStatus)"
              >
                {{ equipmentStatus }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.grossWeight') }}</label>
            <input
              type="number"
              class="form-control"
              name="grossWeight"
              id="equipment-grossWeight"
              data-cy="grossWeight"
              :class="{ valid: !v$.grossWeight.$invalid, invalid: v$.grossWeight.$invalid }"
              v-model.number="v$.grossWeight.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.localDescription') }}</label>
            <input
              type="text"
              class="form-control"
              name="localDescription"
              id="equipment-localDescription"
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
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.maintCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="maintCost"
              id="equipment-maintCost"
              data-cy="maintCost"
              :class="{ valid: !v$.maintCost.$invalid, invalid: v$.maintCost.$invalid }"
              v-model.number="v$.maintCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.maintLaborCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="maintLaborCost"
              id="equipment-maintLaborCost"
              data-cy="maintLaborCost"
              :class="{ valid: !v$.maintLaborCost.$invalid, invalid: v$.maintLaborCost.$invalid }"
              v-model.number="v$.maintLaborCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.maintLaborHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="maintLaborHours"
              id="equipment-maintLaborHours"
              data-cy="maintLaborHours"
              :class="{ valid: !v$.maintLaborHours.$invalid, invalid: v$.maintLaborHours.$invalid }"
              v-model.number="v$.maintLaborHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.maintMaterialCost') }}</label>
            <input
              type="number"
              class="form-control"
              name="maintMaterialCost"
              id="equipment-maintMaterialCost"
              data-cy="maintMaterialCost"
              :class="{ valid: !v$.maintMaterialCost.$invalid, invalid: v$.maintMaterialCost.$invalid }"
              v-model.number="v$.maintMaterialCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.manufactureDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-manufactureDate"
                data-cy="manufactureDate"
                type="datetime-local"
                class="form-control"
                name="manufactureDate"
                :class="{ valid: !v$.manufactureDate.$invalid, invalid: v$.manufactureDate.$invalid }"
                :value="convertDateTimeFromServer(v$.manufactureDate.$model)"
                @change="updateInstantField('manufactureDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="equipment-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.modelNUmber') }}</label>
            <input
              type="text"
              class="form-control"
              name="modelNUmber"
              id="equipment-modelNUmber"
              data-cy="modelNUmber"
              :class="{ valid: !v$.modelNUmber.$invalid, invalid: v$.modelNUmber.$invalid }"
              v-model="v$.modelNUmber.$model"
            />
            <div v-if="v$.modelNUmber.$anyDirty && v$.modelNUmber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.modelNUmber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.onServiceDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-onServiceDate"
                data-cy="onServiceDate"
                type="datetime-local"
                class="form-control"
                name="onServiceDate"
                :class="{ valid: !v$.onServiceDate.$invalid, invalid: v$.onServiceDate.$invalid }"
                :value="convertDateTimeFromServer(v$.onServiceDate.$model)"
                @change="updateInstantField('onServiceDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.partNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="partNumber"
              id="equipment-partNumber"
              data-cy="partNumber"
              :class="{ valid: !v$.partNumber.$invalid, invalid: v$.partNumber.$invalid }"
              v-model="v$.partNumber.$model"
            />
            <div v-if="v$.partNumber.$anyDirty && v$.partNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.partNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.regulatory') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="regulatory"
              id="equipment-regulatory"
              data-cy="regulatory"
              :class="{ valid: !v$.regulatory.$invalid, invalid: v$.regulatory.$invalid }"
              v-model="v$.regulatory.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.rollupCost') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="rollupCost"
              id="equipment-rollupCost"
              data-cy="rollupCost"
              :class="{ valid: !v$.rollupCost.$invalid, invalid: v$.rollupCost.$invalid }"
              v-model="v$.rollupCost.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.safetyStock') }}</label>
            <input
              type="number"
              class="form-control"
              name="safetyStock"
              id="equipment-safetyStock"
              data-cy="safetyStock"
              :class="{ valid: !v$.safetyStock.$invalid, invalid: v$.safetyStock.$invalid }"
              v-model.number="v$.safetyStock.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.serialNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="equipment-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
            <div v-if="v$.serialNumber.$anyDirty && v$.serialNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serialNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.setSize') }}</label>
            <input
              type="number"
              class="form-control"
              name="setSize"
              id="equipment-setSize"
              data-cy="setSize"
              :class="{ valid: !v$.setSize.$invalid, invalid: v$.setSize.$invalid }"
              v-model.number="v$.setSize.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.tag') }}</label>
            <input
              type="text"
              class="form-control"
              name="tag"
              id="equipment-tag"
              data-cy="tag"
              :class="{ valid: !v$.tag.$invalid, invalid: v$.tag.$invalid }"
              v-model="v$.tag.$model"
            />
            <div v-if="v$.tag.$anyDirty && v$.tag.$invalid">
              <small class="form-text text-danger" v-for="error of v$.tag.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.warrantyEndDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-warrantyEndDate"
                data-cy="warrantyEndDate"
                type="datetime-local"
                class="form-control"
                name="warrantyEndDate"
                :class="{ valid: !v$.warrantyEndDate.$invalid, invalid: v$.warrantyEndDate.$invalid }"
                :value="convertDateTimeFromServer(v$.warrantyEndDate.$model)"
                @change="updateInstantField('warrantyEndDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="equipment">{{ t$('cmmsApplicationApp.equipment.warrantyStartDate') }}</label>
            <div class="d-flex">
              <input
                id="equipment-warrantyStartDate"
                data-cy="warrantyStartDate"
                type="datetime-local"
                class="form-control"
                name="warrantyStartDate"
                :class="{ valid: !v$.warrantyStartDate.$invalid, invalid: v$.warrantyStartDate.$invalid }"
                :value="convertDateTimeFromServer(v$.warrantyStartDate.$model)"
                @change="updateInstantField('warrantyStartDate', $event)"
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
<script lang="ts" src="./equipment-update.component.ts"></script>
