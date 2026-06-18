<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="tableConfiguration">
        <h2 class="jh-entity-heading" data-cy="tableConfigurationDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.tableConfiguration.detail.title') }}TableConfiguration</span> {{ tableConfiguration.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.classname') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.classname }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.description') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.displayEnable') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.displayEnable }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.displayField') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.displayField }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldLabel') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.fieldLabel }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldName') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.fieldName }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.fieldOrder') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.fieldOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.formShowCode') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.formShowCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.layout') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.layout }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.roles') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.roles }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.sortEnable') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.sortEnable }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.tableConfiguration.width') }}</span>
          </dt>
          <dd>
            <span>{{ tableConfiguration.width }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="tableConfiguration.id"
          :to="{ name: 'TableConfigurationEdit', params: { tableConfigurationId: tableConfiguration.id } }"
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

<script lang="ts" src="./table-configuration-details.component.ts"></script>
