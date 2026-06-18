<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.mailConfiguration.home.createOrEditLabel" data-cy="MailConfigurationCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.mailConfiguration.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="mailConfiguration.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="mailConfiguration.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-configuration">{{ t$('cmmsApplicationApp.mailConfiguration.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="mail-configuration-description"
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
            <label class="form-control-label" for="mail-configuration">{{
              t$('cmmsApplicationApp.mailConfiguration.mailCopyRecipient')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="mailCopyRecipient"
              id="mail-configuration-mailCopyRecipient"
              data-cy="mailCopyRecipient"
              :class="{ valid: !v$.mailCopyRecipient.$invalid, invalid: v$.mailCopyRecipient.$invalid }"
              v-model="v$.mailCopyRecipient.$model"
              required
            />
            <div v-if="v$.mailCopyRecipient.$anyDirty && v$.mailCopyRecipient.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mailCopyRecipient.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-configuration">{{
              t$('cmmsApplicationApp.mailConfiguration.mailRecipient')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="mailRecipient"
              id="mail-configuration-mailRecipient"
              data-cy="mailRecipient"
              :class="{ valid: !v$.mailRecipient.$invalid, invalid: v$.mailRecipient.$invalid }"
              v-model="v$.mailRecipient.$model"
              required
            />
            <div v-if="v$.mailRecipient.$anyDirty && v$.mailRecipient.$invalid">
              <small class="form-text text-danger" v-for="error of v$.mailRecipient.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-configuration">{{
              t$('cmmsApplicationApp.mailConfiguration.recipientName')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="recipientName"
              id="mail-configuration-recipientName"
              data-cy="recipientName"
              :class="{ valid: !v$.recipientName.$invalid, invalid: v$.recipientName.$invalid }"
              v-model="v$.recipientName.$model"
            />
            <div v-if="v$.recipientName.$anyDirty && v$.recipientName.$invalid">
              <small class="form-text text-danger" v-for="error of v$.recipientName.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="mail-configuration">{{ t$('cmmsApplicationApp.mailConfiguration.template') }}</label>
            <input
              type="text"
              class="form-control"
              name="template"
              id="mail-configuration-template"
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
            <label class="form-control-label" for="mail-configuration">{{ t$('cmmsApplicationApp.mailConfiguration.title') }}</label>
            <input
              type="text"
              class="form-control"
              name="title"
              id="mail-configuration-title"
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
<script lang="ts" src="./mail-configuration-update.component.ts"></script>
