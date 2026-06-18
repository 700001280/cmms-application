<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.employee.home.createOrEditLabel" data-cy="EmployeeCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.employee.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="employee.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="employee.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.firstName') }}</label>
            <input
              type="text"
              class="form-control"
              name="firstName"
              id="employee-firstName"
              data-cy="firstName"
              :class="{ valid: !v$.firstName.$invalid, invalid: v$.firstName.$invalid }"
              v-model="v$.firstName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.lastName') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastName"
              id="employee-lastName"
              data-cy="lastName"
              :class="{ valid: !v$.lastName.$invalid, invalid: v$.lastName.$invalid }"
              v-model="v$.lastName.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.email') }}</label>
            <input
              type="text"
              class="form-control"
              name="email"
              id="employee-email"
              data-cy="email"
              :class="{ valid: !v$.email.$invalid, invalid: v$.email.$invalid }"
              v-model="v$.email.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.phoneNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="phoneNumber"
              id="employee-phoneNumber"
              data-cy="phoneNumber"
              :class="{ valid: !v$.phoneNumber.$invalid, invalid: v$.phoneNumber.$invalid }"
              v-model="v$.phoneNumber.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.hireDate') }}</label>
            <div class="d-flex">
              <input
                id="employee-hireDate"
                data-cy="hireDate"
                type="datetime-local"
                class="form-control"
                name="hireDate"
                :class="{ valid: !v$.hireDate.$invalid, invalid: v$.hireDate.$invalid }"
                :value="convertDateTimeFromServer(v$.hireDate.$model)"
                @change="updateInstantField('hireDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.salary') }}</label>
            <input
              type="number"
              class="form-control"
              name="salary"
              id="employee-salary"
              data-cy="salary"
              :class="{ valid: !v$.salary.$invalid, invalid: v$.salary.$invalid }"
              v-model.number="v$.salary.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.birthday') }}</label>
            <div class="d-flex">
              <input
                id="employee-birthday"
                data-cy="birthday"
                type="datetime-local"
                class="form-control"
                name="birthday"
                :class="{ valid: !v$.birthday.$invalid, invalid: v$.birthday.$invalid }"
                :value="convertDateTimeFromServer(v$.birthday.$model)"
                @change="updateInstantField('birthday', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.dateOfEnrollment') }}</label>
            <div class="d-flex">
              <input
                id="employee-dateOfEnrollment"
                data-cy="dateOfEnrollment"
                type="datetime-local"
                class="form-control"
                name="dateOfEnrollment"
                :class="{ valid: !v$.dateOfEnrollment.$invalid, invalid: v$.dateOfEnrollment.$invalid }"
                :value="convertDateTimeFromServer(v$.dateOfEnrollment.$model)"
                @change="updateInstantField('dateOfEnrollment', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.fax') }}</label>
            <input
              type="text"
              class="form-control"
              name="fax"
              id="employee-fax"
              data-cy="fax"
              :class="{ valid: !v$.fax.$invalid, invalid: v$.fax.$invalid }"
              v-model="v$.fax.$model"
            />
            <div v-if="v$.fax.$anyDirty && v$.fax.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fax.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.fullName') }}</label>
            <input
              type="text"
              class="form-control"
              name="fullName"
              id="employee-fullName"
              data-cy="fullName"
              :class="{ valid: !v$.fullName.$invalid, invalid: v$.fullName.$invalid }"
              v-model="v$.fullName.$model"
            />
            <div v-if="v$.fullName.$anyDirty && v$.fullName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.fullName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.identificationNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="identificationNumber"
              id="employee-identificationNumber"
              data-cy="identificationNumber"
              :class="{ valid: !v$.identificationNumber.$invalid, invalid: v$.identificationNumber.$invalid }"
              v-model="v$.identificationNumber.$model"
            />
            <div v-if="v$.identificationNumber.$anyDirty && v$.identificationNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.identificationNumber.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="employee">{{ t$('cmmsApplicationApp.employee.sex') }}</label>
            <input
              type="text"
              class="form-control"
              name="sex"
              id="employee-sex"
              data-cy="sex"
              :class="{ valid: !v$.sex.$invalid, invalid: v$.sex.$invalid }"
              v-model="v$.sex.$model"
            />
            <div v-if="v$.sex.$anyDirty && v$.sex.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sex.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./employee-update.component.ts"></script>
