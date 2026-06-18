<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="documentation">
        <h2 class="jh-entity-heading" data-cy="documentationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.documentation.detail.title') }}Documentation</span> {{ documentation.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.filename') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.filename }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.filepath') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.filepath }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.filetype') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.filetype }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.length') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.length }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.md5code') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.md5code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.originalFileName') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.originalFileName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.shaValue') }}</span>
          </dt>
          <dd>
            <span>{{ documentation.shaValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.documentation.uploadDate') }}</span>
          </dt>
          <dd>
            <span v-if="documentation.uploadDate">{{ formatDateLong(documentation.uploadDate) }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="documentation.id"
          :to="{ name: 'DocumentationEdit', params: { documentationId: documentation.id } }"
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

<script lang="ts" src="./documentation-details.component.ts"></script>
