<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.measuringRecord.home.createOrEditLabel" data-cy="MeasuringRecordCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.measuringRecord.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="measuringRecord.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="measuringRecord.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.booleanValue') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="booleanValue"
              id="measuring-record-booleanValue"
              data-cy="booleanValue"
              :class="{ valid: !v$.booleanValue.$invalid, invalid: v$.booleanValue.$invalid }"
              v-model="v$.booleanValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="measuring-record-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.floatValue') }}</label>
            <input
              type="number"
              class="form-control"
              name="floatValue"
              id="measuring-record-floatValue"
              data-cy="floatValue"
              :class="{ valid: !v$.floatValue.$invalid, invalid: v$.floatValue.$invalid }"
              v-model.number="v$.floatValue.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.measuringDate') }}</label>
            <div class="d-flex">
              <input
                id="measuring-record-measuringDate"
                data-cy="measuringDate"
                type="datetime-local"
                class="form-control"
                name="measuringDate"
                :class="{ valid: !v$.measuringDate.$invalid, invalid: v$.measuringDate.$invalid }"
                :value="convertDateTimeFromServer(v$.measuringDate.$model)"
                @change="updateInstantField('measuringDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.newInstrument') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="newInstrument"
              id="measuring-record-newInstrument"
              data-cy="newInstrument"
              :class="{ valid: !v$.newInstrument.$invalid, invalid: v$.newInstrument.$invalid }"
              v-model="v$.newInstrument.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="measuring-record">{{ t$('cmmsApplicationApp.measuringRecord.stringValue') }}</label>
            <input
              type="text"
              class="form-control"
              name="stringValue"
              id="measuring-record-stringValue"
              data-cy="stringValue"
              :class="{ valid: !v$.stringValue.$invalid, invalid: v$.stringValue.$invalid }"
              v-model="v$.stringValue.$model"
            />
            <div v-if="v$.stringValue.$anyDirty && v$.stringValue.$invalid">
              <small class="form-text text-danger" v-for="error of v$.stringValue.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./measuring-record-update.component.ts"></script>
