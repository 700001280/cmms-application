<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.lotoLabelInformation.home.createOrEditLabel" data-cy="LotoLabelInformationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.lotoLabelInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="lotoLabelInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="lotoLabelInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.lastWorkProcess')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastWorkProcess"
              id="loto-label-information-lastWorkProcess"
              data-cy="lastWorkProcess"
              :class="{ valid: !v$.lastWorkProcess.$invalid, invalid: v$.lastWorkProcess.$invalid }"
              v-model="v$.lastWorkProcess.$model"
            />
            <div v-if="v$.lastWorkProcess.$anyDirty && v$.lastWorkProcess.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lastWorkProcess.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.lastWorkProcessComment')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastWorkProcessComment"
              id="loto-label-information-lastWorkProcessComment"
              data-cy="lastWorkProcessComment"
              :class="{ valid: !v$.lastWorkProcessComment.$invalid, invalid: v$.lastWorkProcessComment.$invalid }"
              v-model="v$.lastWorkProcessComment.$model"
            />
            <div v-if="v$.lastWorkProcessComment.$anyDirty && v$.lastWorkProcessComment.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lastWorkProcessComment.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.location')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="location"
              id="loto-label-information-location"
              data-cy="location"
              :class="{ valid: !v$.location.$invalid, invalid: v$.location.$invalid }"
              v-model="v$.location.$model"
            />
            <div v-if="v$.location.$anyDirty && v$.location.$invalid">
              <small class="form-text text-danger" v-for="error of v$.location.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.lotoTag')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lotoTag"
              id="loto-label-information-lotoTag"
              data-cy="lotoTag"
              :class="{ valid: !v$.lotoTag.$invalid, invalid: v$.lotoTag.$invalid }"
              v-model="v$.lotoTag.$model"
            />
            <div v-if="v$.lotoTag.$anyDirty && v$.lotoTag.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lotoTag.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.nextAuditDate')
            }}</label>
            <div class="d-flex">
              <input
                id="loto-label-information-nextAuditDate"
                data-cy="nextAuditDate"
                type="datetime-local"
                class="form-control"
                name="nextAuditDate"
                :class="{ valid: !v$.nextAuditDate.$invalid, invalid: v$.nextAuditDate.$invalid }"
                :value="convertDateTimeFromServer(v$.nextAuditDate.$model)"
                @change="updateInstantField('nextAuditDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{ t$('cmmsApplicationApp.lotoLabelInformation.note') }}</label>
            <input
              type="text"
              class="form-control"
              name="note"
              id="loto-label-information-note"
              data-cy="note"
              :class="{ valid: !v$.note.$invalid, invalid: v$.note.$invalid }"
              v-model="v$.note.$model"
            />
            <div v-if="v$.note.$anyDirty && v$.note.$invalid">
              <small class="form-text text-danger" v-for="error of v$.note.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.oldEquipmentDescription')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="oldEquipmentDescription"
              id="loto-label-information-oldEquipmentDescription"
              data-cy="oldEquipmentDescription"
              :class="{ valid: !v$.oldEquipmentDescription.$invalid, invalid: v$.oldEquipmentDescription.$invalid }"
              v-model="v$.oldEquipmentDescription.$model"
            />
            <div v-if="v$.oldEquipmentDescription.$anyDirty && v$.oldEquipmentDescription.$invalid">
              <small class="form-text text-danger" v-for="error of v$.oldEquipmentDescription.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.oldEquipmentTag')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="oldEquipmentTag"
              id="loto-label-information-oldEquipmentTag"
              data-cy="oldEquipmentTag"
              :class="{ valid: !v$.oldEquipmentTag.$invalid, invalid: v$.oldEquipmentTag.$invalid }"
              v-model="v$.oldEquipmentTag.$model"
            />
            <div v-if="v$.oldEquipmentTag.$anyDirty && v$.oldEquipmentTag.$invalid">
              <small class="form-text text-danger" v-for="error of v$.oldEquipmentTag.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="loto-label-information">{{
              t$('cmmsApplicationApp.lotoLabelInformation.oldLotoTag')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="oldLotoTag"
              id="loto-label-information-oldLotoTag"
              data-cy="oldLotoTag"
              :class="{ valid: !v$.oldLotoTag.$invalid, invalid: v$.oldLotoTag.$invalid }"
              v-model="v$.oldLotoTag.$model"
            />
            <div v-if="v$.oldLotoTag.$anyDirty && v$.oldLotoTag.$invalid">
              <small class="form-text text-danger" v-for="error of v$.oldLotoTag.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./loto-label-information-update.component.ts"></script>
