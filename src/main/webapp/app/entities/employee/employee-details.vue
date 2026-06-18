<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="employee">
        <h2 class="jh-entity-heading" data-cy="employeeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.employee.detail.title') }}Employee</span> {{ employee.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.firstName') }}</span>
          </dt>
          <dd>
            <span>{{ employee.firstName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.lastName') }}</span>
          </dt>
          <dd>
            <span>{{ employee.lastName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.email') }}</span>
          </dt>
          <dd>
            <span>{{ employee.email }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.phoneNumber') }}</span>
          </dt>
          <dd>
            <span>{{ employee.phoneNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.hireDate') }}</span>
          </dt>
          <dd>
            <span v-if="employee.hireDate">{{ formatDateLong(employee.hireDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.salary') }}</span>
          </dt>
          <dd>
            <span>{{ employee.salary }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.birthday') }}</span>
          </dt>
          <dd>
            <span v-if="employee.birthday">{{ formatDateLong(employee.birthday) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.dateOfEnrollment') }}</span>
          </dt>
          <dd>
            <span v-if="employee.dateOfEnrollment">{{ formatDateLong(employee.dateOfEnrollment) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.fax') }}</span>
          </dt>
          <dd>
            <span>{{ employee.fax }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.fullName') }}</span>
          </dt>
          <dd>
            <span>{{ employee.fullName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.identificationNumber') }}</span>
          </dt>
          <dd>
            <span>{{ employee.identificationNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.employee.sex') }}</span>
          </dt>
          <dd>
            <span>{{ employee.sex }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="employee.id" :to="{ name: 'EmployeeEdit', params: { employeeId: employee.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./employee-details.component.ts"></script>
