<template>
  <div>
    <h2 id="page-heading" data-cy="OrganizationHeading">
      <span id="organization">{{ t$('cmmsApplicationApp.organization.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.organization.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'OrganizationCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-organization"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.organization.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && organizations?.length === 0">
      <span>{{ t$('cmmsApplicationApp.organization.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="organizations?.length > 0">
      <table class="table table-striped" aria-describedby="organizations">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('active')">
              <span>{{ t$('cmmsApplicationApp.organization.active') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'active'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('cmmsApplicationApp.organization.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'code'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fax')">
              <span>{{ t$('cmmsApplicationApp.organization.fax') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fax'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('mail')">
              <span>{{ t$('cmmsApplicationApp.organization.mail') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'mail'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('organizationName')">
              <span>{{ t$('cmmsApplicationApp.organization.organizationName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'organizationName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('phone')">
              <span>{{ t$('cmmsApplicationApp.organization.phone') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'phone'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('postalCode')">
              <span>{{ t$('cmmsApplicationApp.organization.postalCode') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'postalCode'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('responsibility')">
              <span>{{ t$('cmmsApplicationApp.organization.responsibility') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'responsibility'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('contact')">
              <span>{{ t$('cmmsApplicationApp.organization.contact') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'contact'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('web')">
              <span>{{ t$('cmmsApplicationApp.organization.web') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'web'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="organization in organizations" :key="organization.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.id } }">{{
                organization.id
              }}</router-link>
            </td>
            <td>{{ organization.active }}</td>
            <td>{{ organization.code }}</td>
            <td>{{ organization.fax }}</td>
            <td>{{ organization.mail }}</td>
            <td>{{ organization.organizationName }}</td>
            <td>{{ organization.phone }}</td>
            <td>{{ organization.postalCode }}</td>
            <td>{{ organization.responsibility }}</td>
            <td>{{ organization.contact }}</td>
            <td>{{ organization.web }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'OrganizationView', params: { organizationId: organization.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'OrganizationEdit', params: { organizationId: organization.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(organization)"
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
        <span id="cmmsApplicationApp.organization.delete.question" data-cy="organizationDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-organization-heading">{{ t$('cmmsApplicationApp.organization.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-organization"
            data-cy="entityConfirmDeleteButton"
            @click="removeOrganization"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="organizations?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./organization.component.ts"></script>
