<template>
  <div>
    <h2 id="page-heading" data-cy="EmployeeHeading">
      <span id="employee">{{ t$('cmmsApplicationApp.employee.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.employee.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'EmployeeCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-employee"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.employee.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && employees?.length === 0">
      <span>{{ t$('cmmsApplicationApp.employee.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="employees?.length > 0">
      <table class="table table-striped" aria-describedby="employees">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('firstName')">
              <span>{{ t$('cmmsApplicationApp.employee.firstName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'firstName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastName')">
              <span>{{ t$('cmmsApplicationApp.employee.lastName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('email')">
              <span>{{ t$('cmmsApplicationApp.employee.email') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'email'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('phoneNumber')">
              <span>{{ t$('cmmsApplicationApp.employee.phoneNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'phoneNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('hireDate')">
              <span>{{ t$('cmmsApplicationApp.employee.hireDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'hireDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('salary')">
              <span>{{ t$('cmmsApplicationApp.employee.salary') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'salary'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('birthday')">
              <span>{{ t$('cmmsApplicationApp.employee.birthday') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'birthday'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('dateOfEnrollment')">
              <span>{{ t$('cmmsApplicationApp.employee.dateOfEnrollment') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'dateOfEnrollment'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fax')">
              <span>{{ t$('cmmsApplicationApp.employee.fax') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fax'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('fullName')">
              <span>{{ t$('cmmsApplicationApp.employee.fullName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'fullName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('identificationNumber')">
              <span>{{ t$('cmmsApplicationApp.employee.identificationNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'identificationNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('sex')">
              <span>{{ t$('cmmsApplicationApp.employee.sex') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'sex'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="employee in employees" :key="employee.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'EmployeeView', params: { employeeId: employee.id } }">{{ employee.id }}</router-link>
            </td>
            <td>{{ employee.firstName }}</td>
            <td>{{ employee.lastName }}</td>
            <td>{{ employee.email }}</td>
            <td>{{ employee.phoneNumber }}</td>
            <td>{{ formatDateShort(employee.hireDate) || '' }}</td>
            <td>{{ employee.salary }}</td>
            <td>{{ formatDateShort(employee.birthday) || '' }}</td>
            <td>{{ formatDateShort(employee.dateOfEnrollment) || '' }}</td>
            <td>{{ employee.fax }}</td>
            <td>{{ employee.fullName }}</td>
            <td>{{ employee.identificationNumber }}</td>
            <td>{{ employee.sex }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link :to="{ name: 'EmployeeView', params: { employeeId: employee.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link :to="{ name: 'EmployeeEdit', params: { employeeId: employee.id } }" custom v-slot="{ navigate }">
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(employee)"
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
        <span id="cmmsApplicationApp.employee.delete.question" data-cy="employeeDeleteDialogHeading">{{ t$('entity.delete.title') }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-employee-heading">{{ t$('cmmsApplicationApp.employee.delete.question', { id: removeId }) }}</p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-employee"
            data-cy="entityConfirmDeleteButton"
            @click="removeEmployee"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="employees?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./employee.component.ts"></script>
