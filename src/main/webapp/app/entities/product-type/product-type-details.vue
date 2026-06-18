<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productType">
        <h2 class="jh-entity-heading" data-cy="productTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.productType.detail.title') }}ProductType</span> {{ productType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.productType.code') }}</span>
          </dt>
          <dd>
            <span>{{ productType.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.productType.description') }}</span>
          </dt>
          <dd>
            <span>{{ productType.description }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productType.id"
          :to="{ name: 'ProductTypeEdit', params: { productTypeId: productType.id } }"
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

<script lang="ts" src="./product-type-details.component.ts"></script>
