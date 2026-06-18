<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2
          id="cmmsApplicationApp.materialInstockInformation.home.createOrEditLabel"
          data-cy="MaterialInstockInformationCreateUpdateHeading"
        >
          {{ t$('cmmsApplicationApp.materialInstockInformation.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="materialInstockInformation.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="materialInstockInformation.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.expirationDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-instock-information-expirationDate"
                data-cy="expirationDate"
                type="datetime-local"
                class="form-control"
                name="expirationDate"
                :class="{ valid: !v$.expirationDate.$invalid, invalid: v$.expirationDate.$invalid }"
                :value="convertDateTimeFromServer(v$.expirationDate.$model)"
                @change="updateInstantField('expirationDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.goodReceiveNumber')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="goodReceiveNumber"
              id="material-instock-information-goodReceiveNumber"
              data-cy="goodReceiveNumber"
              :class="{ valid: !v$.goodReceiveNumber.$invalid, invalid: v$.goodReceiveNumber.$invalid }"
              v-model="v$.goodReceiveNumber.$model"
            />
            <div v-if="v$.goodReceiveNumber.$anyDirty && v$.goodReceiveNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.goodReceiveNumber.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.instockDate')
            }}</label>
            <div class="d-flex">
              <input
                id="material-instock-information-instockDate"
                data-cy="instockDate"
                type="datetime-local"
                class="form-control"
                name="instockDate"
                :class="{ valid: !v$.instockDate.$invalid, invalid: v$.instockDate.$invalid }"
                :value="convertDateTimeFromServer(v$.instockDate.$model)"
                @change="updateInstantField('instockDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.memo')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="material-instock-information-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.outstockedQuantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="outstockedQuantity"
              id="material-instock-information-outstockedQuantity"
              data-cy="outstockedQuantity"
              :class="{ valid: !v$.outstockedQuantity.$invalid, invalid: v$.outstockedQuantity.$invalid }"
              v-model.number="v$.outstockedQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="material-instock-information">{{
              t$('cmmsApplicationApp.materialInstockInformation.quantity')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="quantity"
              id="material-instock-information-quantity"
              data-cy="quantity"
              :class="{ valid: !v$.quantity.$invalid, invalid: v$.quantity.$invalid }"
              v-model.number="v$.quantity.$model"
            />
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
<script lang="ts" src="./material-instock-information-update.component.ts"></script>
