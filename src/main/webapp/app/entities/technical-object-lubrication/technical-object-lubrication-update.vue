<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2
          id="cmmsApplicationApp.technicalObjectLubrication.home.createOrEditLabel"
          data-cy="TechnicalObjectLubricationCreateUpdateHeading"
        >
          {{ t$('cmmsApplicationApp.technicalObjectLubrication.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="technicalObjectLubrication.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="technicalObjectLubrication.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-lubrication">{{
              t$('cmmsApplicationApp.technicalObjectLubrication.cycleOfInterval')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="cycleOfInterval"
              id="technical-object-lubrication-cycleOfInterval"
              data-cy="cycleOfInterval"
              :class="{ valid: !v$.cycleOfInterval.$invalid, invalid: v$.cycleOfInterval.$invalid }"
              v-model.number="v$.cycleOfInterval.$model"
              required
            />
            <div v-if="v$.cycleOfInterval.$anyDirty && v$.cycleOfInterval.$invalid">
              <small class="form-text text-danger" v-for="error of v$.cycleOfInterval.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-lubrication">{{
              t$('cmmsApplicationApp.technicalObjectLubrication.cycleOfRuntime')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="cycleOfRuntime"
              id="technical-object-lubrication-cycleOfRuntime"
              data-cy="cycleOfRuntime"
              :class="{ valid: !v$.cycleOfRuntime.$invalid, invalid: v$.cycleOfRuntime.$invalid }"
              v-model.number="v$.cycleOfRuntime.$model"
              required
            />
            <div v-if="v$.cycleOfRuntime.$anyDirty && v$.cycleOfRuntime.$invalid">
              <small class="form-text text-danger" v-for="error of v$.cycleOfRuntime.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-lubrication">{{
              t$('cmmsApplicationApp.technicalObjectLubrication.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="technical-object-lubrication-description"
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
            <label class="form-control-label" for="technical-object-lubrication">{{
              t$('cmmsApplicationApp.technicalObjectLubrication.fillINGQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="fillINGQuantity"
              id="technical-object-lubrication-fillINGQuantity"
              data-cy="fillINGQuantity"
              :class="{ valid: !v$.fillINGQuantity.$invalid, invalid: v$.fillINGQuantity.$invalid }"
              v-model.number="v$.fillINGQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="technical-object-lubrication">{{
              t$('cmmsApplicationApp.technicalObjectLubrication.lubricationPoint')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lubricationPoint"
              id="technical-object-lubrication-lubricationPoint"
              data-cy="lubricationPoint"
              :class="{ valid: !v$.lubricationPoint.$invalid, invalid: v$.lubricationPoint.$invalid }"
              v-model="v$.lubricationPoint.$model"
              required
            />
            <div v-if="v$.lubricationPoint.$anyDirty && v$.lubricationPoint.$invalid">
              <small class="form-text text-danger" v-for="error of v$.lubricationPoint.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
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
<script lang="ts" src="./technical-object-lubrication-update.component.ts"></script>
