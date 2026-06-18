<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="operationRelationship">
        <h2 class="jh-entity-heading" data-cy="operationRelationshipDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.operationRelationship.detail.title') }}OperationRelationship</span> {{ operationRelationship.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.operationRelationship.description') }}</span>
          </dt>
          <dd>
            <span>{{ operationRelationship.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.operationRelationship.type') }}</span>
          </dt>
          <dd>
            <span>{{ operationRelationship.type }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="operationRelationship.id"
          :to="{ name: 'OperationRelationshipEdit', params: { operationRelationshipId: operationRelationship.id } }"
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

<script lang="ts" src="./operation-relationship-details.component.ts"></script>
