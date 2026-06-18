<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="scheduleJobType">
        <h2 class="jh-entity-heading" data-cy="scheduleJobTypeDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.scheduleJobType.detail.title') }}ScheduleJobType</span> {{ scheduleJobType.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.scheduleJobType.description') }}</span>
          </dt>
          <dd>
            <span>{{ scheduleJobType.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.scheduleJobType.type') }}</span>
          </dt>
          <dd>
            <span>{{ scheduleJobType.type }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="scheduleJobType.id"
          :to="{ name: 'ScheduleJobTypeEdit', params: { scheduleJobTypeId: scheduleJobType.id } }"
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

<script lang="ts" src="./schedule-job-type-details.component.ts"></script>
