<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="calculationMethod">
        <h2 class="jh-entity-heading" data-cy="calculationMethodDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.calculationMethod.detail.title') }}CalculationMethod</span> {{ calculationMethod.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.calculationMethod.code') }}</span>
          </dt>
          <dd>
            <span>{{ calculationMethod.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.calculationMethod.description') }}</span>
          </dt>
          <dd>
            <span>{{ calculationMethod.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.calculationMethod.memo') }}</span>
          </dt>
          <dd>
            <span>{{ calculationMethod.memo }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="calculationMethod.id"
          :to="{ name: 'CalculationMethodEdit', params: { calculationMethodId: calculationMethod.id } }"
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

<script lang="ts" src="./calculation-method-details.component.ts"></script>
