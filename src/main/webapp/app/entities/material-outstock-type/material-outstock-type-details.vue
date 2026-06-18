<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialOutstockType">
        <h2 class="jh-entity-heading" data-cy="materialOutstockTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.materialOutstockType.detail.title') }}MaterialOutstockType</span> {{ materialOutstockType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialOutstockType.description') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstockType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialOutstockType.type') }}</span>
          </dt>
          <dd>
            <span>{{ materialOutstockType.type }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialOutstockType.id"
          :to="{ name: 'MaterialOutstockTypeEdit', params: { materialOutstockTypeId: materialOutstockType.id } }"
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

<script lang="ts" src="./material-outstock-type-details.component.ts"></script>
