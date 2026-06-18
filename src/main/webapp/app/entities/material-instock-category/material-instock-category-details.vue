<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialInstockCategory">
        <h2 class="jh-entity-heading" data-cy="materialInstockCategoryDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.materialInstockCategory.detail.title') }}MaterialInstockCategory</span>
          {{ materialInstockCategory.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialInstockCategory.description') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstockCategory.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialInstockCategory.type') }}</span>
          </dt>
          <dd>
            <span>{{ materialInstockCategory.type }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialInstockCategory.id"
          :to="{ name: 'MaterialInstockCategoryEdit', params: { materialInstockCategoryId: materialInstockCategory.id } }"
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

<script lang="ts" src="./material-instock-category-details.component.ts"></script>
