<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productInformation">
        <h2 class="jh-entity-heading" data-cy="productInformationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.productInformation.detail.title') }}ProductInformation</span> {{ productInformation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.productInformation.color') }}</span>
          </dt>
          <dd>
            <span>{{ productInformation.color }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.productInformation.description') }}</span>
          </dt>
          <dd>
            <span>{{ productInformation.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.productInformation.grade') }}</span>
          </dt>
          <dd>
            <span>{{ productInformation.grade }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.productInformation.materialCode') }}</span>
          </dt>
          <dd>
            <span>{{ productInformation.materialCode }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productInformation.id"
          :to="{ name: 'ProductInformationEdit', params: { productInformationId: productInformation.id } }"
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

<script lang="ts" src="./product-information-details.component.ts"></script>
