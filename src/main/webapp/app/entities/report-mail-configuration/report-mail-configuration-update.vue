<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.reportMailConfiguration.home.createOrEditLabel" data-cy="ReportMailConfigurationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.reportMailConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="reportMailConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="reportMailConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.attachReport')
            }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="attachReport"
              id="report-mail-configuration-attachReport"
              data-cy="attachReport"
              :class="{ valid: !v$.attachReport.$invalid, invalid: v$.attachReport.$invalid }"
              v-model="v$.attachReport.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.classname')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="classname"
              id="report-mail-configuration-classname"
              data-cy="classname"
              :class="{ valid: !v$.classname.$invalid, invalid: v$.classname.$invalid }"
              v-model="v$.classname.$model"
              required
            />
            <div v-if="v$.classname.$anyDirty && v$.classname.$invalid">
              <small class="form-text text-danger" v-for="error of v$.classname.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.description')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="report-mail-configuration-description"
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
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.parameters')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="parameters"
              id="report-mail-configuration-parameters"
              data-cy="parameters"
              :class="{ valid: !v$.parameters.$invalid, invalid: v$.parameters.$invalid }"
              v-model="v$.parameters.$model"
            />
            <div v-if="v$.parameters.$anyDirty && v$.parameters.$invalid">
              <small class="form-text text-danger" v-for="error of v$.parameters.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.sqlQuery')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="sqlQuery"
              id="report-mail-configuration-sqlQuery"
              data-cy="sqlQuery"
              :class="{ valid: !v$.sqlQuery.$invalid, invalid: v$.sqlQuery.$invalid }"
              v-model="v$.sqlQuery.$model"
              required
            />
            <div v-if="v$.sqlQuery.$anyDirty && v$.sqlQuery.$invalid">
              <small class="form-text text-danger" v-for="error of v$.sqlQuery.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.subreport')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="subreport"
              id="report-mail-configuration-subreport"
              data-cy="subreport"
              :class="{ valid: !v$.subreport.$invalid, invalid: v$.subreport.$invalid }"
              v-model="v$.subreport.$model"
            />
            <div v-if="v$.subreport.$anyDirty && v$.subreport.$invalid">
              <small class="form-text text-danger" v-for="error of v$.subreport.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.subreportClass')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="subreportClass"
              id="report-mail-configuration-subreportClass"
              data-cy="subreportClass"
              :class="{ valid: !v$.subreportClass.$invalid, invalid: v$.subreportClass.$invalid }"
              v-model="v$.subreportClass.$model"
            />
            <div v-if="v$.subreportClass.$anyDirty && v$.subreportClass.$invalid">
              <small class="form-text text-danger" v-for="error of v$.subreportClass.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.template')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="template"
              id="report-mail-configuration-template"
              data-cy="template"
              :class="{ valid: !v$.template.$invalid, invalid: v$.template.$invalid }"
              v-model="v$.template.$model"
              required
            />
            <div v-if="v$.template.$anyDirty && v$.template.$invalid">
              <small class="form-text text-danger" v-for="error of v$.template.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="report-mail-configuration">{{
              t$('cmmsApplicationApp.reportMailConfiguration.title')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="report-mail-configuration-title"
              data-cy="title"
              :class="{ valid: !v$.title.$invalid, invalid: v$.title.$invalid }"
              v-model="v$.title.$model"
              required
            />
            <div v-if="v$.title.$anyDirty && v$.title.$invalid">
              <small class="form-text text-danger" v-for="error of v$.title.$errors" :key="error.$uid">{{ error.$message }}</small>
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
<script lang="ts" src="./report-mail-configuration-update.component.ts"></script>
