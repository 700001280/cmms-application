<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="permitSafetyCheck">
        <h2 class="jh-entity-heading" data-cy="permitSafetyCheckDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.detail.title') }}PermitSafetyCheck</span> {{ permitSafetyCheck.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.approval') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.approval }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.description') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.memo') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.result') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.result }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.template') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.template }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.permitSafetyCheck.title') }}</span>
          </dt>
          <dd>
            <span>{{ permitSafetyCheck.title }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="permitSafetyCheck.id"
          :to="{ name: 'PermitSafetyCheckEdit', params: { permitSafetyCheckId: permitSafetyCheck.id } }"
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

<script lang="ts" src="./permit-safety-check-details.component.ts"></script>
