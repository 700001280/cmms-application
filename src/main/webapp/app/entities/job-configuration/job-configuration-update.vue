<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.jobConfiguration.home.createOrEditLabel" data-cy="JobConfigurationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.jobConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="jobConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="jobConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.cron') }}</label>
            <input
              type="text"
              class="form-control"
              name="cron"
              id="job-configuration-cron"
              data-cy="cron"
              :class="{ valid: !v$.cron.$invalid, invalid: v$.cron.$invalid }"
              v-model="v$.cron.$model"
              required
            />
            <div v-if="v$.cron.$anyDirty && v$.cron.$invalid">
              <small class="form-text text-danger" v-for="error of v$.cron.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="job-configuration-description"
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
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.enable') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="enable"
              id="job-configuration-enable"
              data-cy="enable"
              :class="{ valid: !v$.enable.$invalid, invalid: v$.enable.$invalid }"
              v-model="v$.enable.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.endDate') }}</label>
            <div class="d-flex">
              <input
                id="job-configuration-endDate"
                data-cy="endDate"
                type="datetime-local"
                class="form-control"
                name="endDate"
                :class="{ valid: !v$.endDate.$invalid, invalid: v$.endDate.$invalid }"
                :value="convertDateTimeFromServer(v$.endDate.$model)"
                @change="updateInstantField('endDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.jobGroup') }}</label>
            <input
              type="text"
              class="form-control"
              name="jobGroup"
              id="job-configuration-jobGroup"
              data-cy="jobGroup"
              :class="{ valid: !v$.jobGroup.$invalid, invalid: v$.jobGroup.$invalid }"
              v-model="v$.jobGroup.$model"
              required
            />
            <div v-if="v$.jobGroup.$anyDirty && v$.jobGroup.$invalid">
              <small class="form-text text-danger" v-for="error of v$.jobGroup.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.jobName') }}</label>
            <input
              type="text"
              class="form-control"
              name="jobName"
              id="job-configuration-jobName"
              data-cy="jobName"
              :class="{ valid: !v$.jobName.$invalid, invalid: v$.jobName.$invalid }"
              v-model="v$.jobName.$model"
              required
            />
            <div v-if="v$.jobName.$anyDirty && v$.jobName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.jobName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.jobType') }}</label>
            <input
              type="text"
              class="form-control"
              name="jobType"
              id="job-configuration-jobType"
              data-cy="jobType"
              :class="{ valid: !v$.jobType.$invalid, invalid: v$.jobType.$invalid }"
              v-model="v$.jobType.$model"
              required
            />
            <div v-if="v$.jobType.$anyDirty && v$.jobType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.jobType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="job-configuration">{{ t$('cmmsApplicationApp.jobConfiguration.startDate') }}</label>
            <div class="d-flex">
              <input
                id="job-configuration-startDate"
                data-cy="startDate"
                type="datetime-local"
                class="form-control"
                name="startDate"
                :class="{ valid: !v$.startDate.$invalid, invalid: v$.startDate.$invalid }"
                :value="convertDateTimeFromServer(v$.startDate.$model)"
                @change="updateInstantField('startDate', $event)"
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
<script lang="ts" src="./job-configuration-update.component.ts"></script>
