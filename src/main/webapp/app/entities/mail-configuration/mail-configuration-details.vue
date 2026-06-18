<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="mailConfiguration">
        <h2 class="jh-entity-heading" data-cy="mailConfigurationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.mailConfiguration.detail.title') }}MailConfiguration</span> {{ mailConfiguration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.description') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.mailCopyRecipient') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.mailCopyRecipient }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.mailRecipient') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.mailRecipient }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.recipientName') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.recipientName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.template') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.template }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.mailConfiguration.title') }}</span>
          </dt>
          <dd>
            <span>{{ mailConfiguration.title }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="mailConfiguration.id"
          :to="{ name: 'MailConfigurationEdit', params: { mailConfigurationId: mailConfiguration.id } }"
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

<script lang="ts" src="./mail-configuration-details.component.ts"></script>
