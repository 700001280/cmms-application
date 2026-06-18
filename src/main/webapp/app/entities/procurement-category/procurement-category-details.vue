<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="procurementCategory">
        <h2 class="jh-entity-heading" data-cy="procurementCategoryDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.procurementCategory.detail.title') }}ProcurementCategory</span> {{ procurementCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.procurementCategory.code') }}</span>
          </dt>
          <dd>
            <span>{{ procurementCategory.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.procurementCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ procurementCategory.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="procurementCategory.id"
          :to="{ name: 'ProcurementCategoryEdit', params: { procurementCategoryId: procurementCategory.id } }"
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

<script lang="ts" src="./procurement-category-details.component.ts"></script>
