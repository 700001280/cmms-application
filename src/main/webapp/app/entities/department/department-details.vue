<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="department">
        <h2 class="jh-entity-heading" data-cy="departmentDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.department.detail.title') }}Department</span> {{ department.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.code') }}</span>
          </dt>
          <dd>
            <span>{{ department.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.fax') }}</span>
          </dt>
          <dd>
            <span>{{ department.fax }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.mail') }}</span>
          </dt>
          <dd>
            <span>{{ department.mail }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.departmentName') }}</span>
          </dt>
          <dd>
            <span>{{ department.departmentName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.phone') }}</span>
          </dt>
          <dd>
            <span>{{ department.phone }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.postalCode') }}</span>
          </dt>
          <dd>
            <span>{{ department.postalCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.responsibility') }}</span>
          </dt>
          <dd>
            <span>{{ department.responsibility }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.department.web') }}</span>
          </dt>
          <dd>
            <span>{{ department.web }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="department.id"
          :to="{ name: 'DepartmentEdit', params: { departmentId: department.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./department-details.component.ts"></script>
