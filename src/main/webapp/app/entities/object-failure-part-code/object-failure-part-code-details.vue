<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="objectFailurePartCode">
        <h2 class="jh-entity-heading" data-cy="objectFailurePartCodeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.detail.title') }}ObjectFailurePartCode</span> {{ objectFailurePartCode.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.codegroup') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailurePartCode.codegroup }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.codeGroupDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailurePartCode.codeGroupDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.partCode') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailurePartCode.partCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectFailurePartCode.partCodeDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectFailurePartCode.partCodeDescription }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="objectFailurePartCode.id"
          :to="{ name: 'ObjectFailurePartCodeEdit', params: { objectFailurePartCodeId: objectFailurePartCode.id } }"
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

<script lang="ts" src="./object-failure-part-code-details.component.ts"></script>
