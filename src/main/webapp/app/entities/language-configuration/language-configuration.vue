<template>
  <div>
    <h2 id="page-heading" data-cy="LanguageConfigurationHeading">
      <span id="language-configuration">{{ t$('cmmsApplicationApp.languageConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.languageConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'LanguageConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-language-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.languageConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && languageConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.languageConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="languageConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="languageConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('en')">
              <span>{{ t$('cmmsApplicationApp.languageConfiguration.en') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'en'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('label')">
              <span>{{ t$('cmmsApplicationApp.languageConfiguration.label') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'label'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('zh')">
              <span>{{ t$('cmmsApplicationApp.languageConfiguration.zh') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'zh'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="languageConfiguration in languageConfigurations" :key="languageConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'LanguageConfigurationView', params: { languageConfigurationId: languageConfiguration.id } }">{{
                languageConfiguration.id
              }}</router-link>
            </td>
            <td>{{ languageConfiguration.en }}</td>
            <td>{{ languageConfiguration.label }}</td>
            <td>{{ languageConfiguration.zh }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'LanguageConfigurationView', params: { languageConfigurationId: languageConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'LanguageConfigurationEdit', params: { languageConfigurationId: languageConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(languageConfiguration)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                  v-b-modal.removeEntity
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="cmmsApplicationApp.languageConfiguration.delete.question" data-cy="languageConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-languageConfiguration-heading">
          {{ t$('cmmsApplicationApp.languageConfiguration.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-languageConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeLanguageConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="languageConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./language-configuration.component.ts"></script>
