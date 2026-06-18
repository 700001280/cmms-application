<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.organization.home.createOrEditLabel" data-cy="OrganizationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.organization.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="organization.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="organization.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.active') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="active"
              id="organization-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.code') }}</label>
            <input
              type="text"
              class="form-control"
              name="code"
              id="organization-code"
              data-cy="code"
              :class="{ valid: !v$.code.$invalid, invalid: v$.code.$invalid }"
              v-model="v$.code.$model"
              required
            />
            <div v-if="v$.code.$anyDirty && v$.code.$invalid">
              <small class="form-text text-danger" v-for="error of v$.code.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.fax') }}</label>
            <input
              type="text"
              class="form-control"
              name="fax"
              id="organization-fax"
              data-cy="fax"
              :class="{ valid: !v$.fax.$invalid, invalid: v$.fax.$invalid }"
              v-model="v$.fax.$model"
            />
            <div v-if="v$.fax.$anyDirty && v$.fax.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fax.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.mail') }}</label>
            <input
              type="text"
              class="form-control"
              name="mail"
              id="organization-mail"
              data-cy="mail"
              :class="{ valid: !v$.mail.$invalid, invalid: v$.mail.$invalid }"
              v-model="v$.mail.$model"
            />
            <div v-if="v$.mail.$anyDirty && v$.mail.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mail.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.organizationName') }}</label>
            <input
              type="text"
              class="form-control"
              name="organizationName"
              id="organization-organizationName"
              data-cy="organizationName"
              :class="{ valid: !v$.organizationName.$invalid, invalid: v$.organizationName.$invalid }"
              v-model="v$.organizationName.$model"
              required
            />
            <div v-if="v$.organizationName.$anyDirty && v$.organizationName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.organizationName.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.phone') }}</label>
            <input
              type="text"
              class="form-control"
              name="phone"
              id="organization-phone"
              data-cy="phone"
              :class="{ valid: !v$.phone.$invalid, invalid: v$.phone.$invalid }"
              v-model="v$.phone.$model"
            />
            <div v-if="v$.phone.$anyDirty && v$.phone.$invalid">
              <small class="form-text text-danger" v-for="error of v$.phone.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.postalCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="postalCode"
              id="organization-postalCode"
              data-cy="postalCode"
              :class="{ valid: !v$.postalCode.$invalid, invalid: v$.postalCode.$invalid }"
              v-model="v$.postalCode.$model"
            />
            <div v-if="v$.postalCode.$anyDirty && v$.postalCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.postalCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.responsibility') }}</label>
            <input
              type="text"
              class="form-control"
              name="responsibility"
              id="organization-responsibility"
              data-cy="responsibility"
              :class="{ valid: !v$.responsibility.$invalid, invalid: v$.responsibility.$invalid }"
              v-model="v$.responsibility.$model"
              required
            />
            <div v-if="v$.responsibility.$anyDirty && v$.responsibility.$invalid">
              <small class="form-text text-danger" v-for="error of v$.responsibility.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.contact') }}</label>
            <input
              type="text"
              class="form-control"
              name="contact"
              id="organization-contact"
              data-cy="contact"
              :class="{ valid: !v$.contact.$invalid, invalid: v$.contact.$invalid }"
              v-model="v$.contact.$model"
              required
            />
            <div v-if="v$.contact.$anyDirty && v$.contact.$invalid">
              <small class="form-text text-danger" v-for="error of v$.contact.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="organization">{{ t$('cmmsApplicationApp.organization.web') }}</label>
            <input
              type="text"
              class="form-control"
              name="web"
              id="organization-web"
              data-cy="web"
              :class="{ valid: !v$.web.$invalid, invalid: v$.web.$invalid }"
              v-model="v$.web.$model"
            />
            <div v-if="v$.web.$anyDirty && v$.web.$invalid">
              <small class="form-text text-danger" v-for="error of v$.web.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./organization-update.component.ts"></script>
