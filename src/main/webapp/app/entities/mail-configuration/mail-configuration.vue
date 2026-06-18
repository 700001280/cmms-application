<template>
  <div>
    <h2 id="page-heading" data-cy="MailConfigurationHeading">
      <span id="mail-configuration">{{ t$('cmmsApplicationApp.mailConfiguration.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.mailConfiguration.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'MailConfigurationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-mail-configuration"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && mailConfigurations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.mailConfiguration.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="mailConfigurations?.length > 0">
      <table class="table table-striped" aria-describedby="mailConfigurations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('description')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.description') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'description'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mailCopyRecipient')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.mailCopyRecipient') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mailCopyRecipient'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mailRecipient')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.mailRecipient') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mailRecipient'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('recipientName')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.recipientName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'recipientName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('template')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.template') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'template'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('cmmsApplicationApp.mailConfiguration.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'title'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="mailConfiguration in mailConfigurations" :key="mailConfiguration.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'MailConfigurationView', params: { mailConfigurationId: mailConfiguration.id } }">{{
                mailConfiguration.id
              }}</router-link>
            </td>
            <td>{{ mailConfiguration.description }}</td>
            <td>{{ mailConfiguration.mailCopyRecipient }}</td>
            <td>{{ mailConfiguration.mailRecipient }}</td>
            <td>{{ mailConfiguration.recipientName }}</td>
            <td>{{ mailConfiguration.template }}</td>
            <td>{{ mailConfiguration.title }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'MailConfigurationView', params: { mailConfigurationId: mailConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'MailConfigurationEdit', params: { mailConfigurationId: mailConfiguration.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(mailConfiguration)"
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
        <span id="cmmsApplicationApp.mailConfiguration.delete.question" data-cy="mailConfigurationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-mailConfiguration-heading">{{ t$('cmmsApplicationApp.mailConfiguration.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-mailConfiguration"
            data-cy="entityConfirmDeleteButton"
            @click="removeMailConfiguration"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="mailConfigurations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./mail-configuration.component.ts"></script>
