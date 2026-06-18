<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="unspscCode">
        <h2 class="jh-entity-heading" data-cy="unspscCodeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.unspscCode.detail.title') }}UnspscCode</span> {{ unspscCode.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.unspscCode.chineseDescription') }}</span>
          </dt>
          <dd>
            <span>{{ unspscCode.chineseDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.unspscCode.code') }}</span>
          </dt>
          <dd>
            <span>{{ unspscCode.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.unspscCode.englishDescription') }}</span>
          </dt>
          <dd>
            <span>{{ unspscCode.englishDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.unspscCode.memo') }}</span>
          </dt>
          <dd>
            <span>{{ unspscCode.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.unspscCode.root') }}</span>
          </dt>
          <dd>
            <span>{{ unspscCode.root }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="unspscCode.id"
          :to="{ name: 'UnspscCodeEdit', params: { unspscCodeId: unspscCode.id } }"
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

<script lang="ts" src="./unspsc-code-details.component.ts"></script>
