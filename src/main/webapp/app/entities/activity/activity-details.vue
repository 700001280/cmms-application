<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="activity">
        <h2 class="jh-entity-heading" data-cy="activityDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.activity.detail.title') }}Activity</span> {{ activity.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.activityNumber') }}</span>
          </dt>
          <dd>
            <span>{{ activity.activityNumber }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.actualCompleteDate') }}</span>
          </dt>
          <dd>
            <span v-if="activity.actualCompleteDate">{{ formatDateLong(activity.actualCompleteDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.actualStartDate') }}</span>
          </dt>
          <dd>
            <span v-if="activity.actualStartDate">{{ formatDateLong(activity.actualStartDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.description') }}</span>
          </dt>
          <dd>
            <span>{{ activity.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.downtimeHours') }}</span>
          </dt>
          <dd>
            <span>{{ activity.downtimeHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.durationHours') }}</span>
          </dt>
          <dd>
            <span>{{ activity.durationHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.interim') }}</span>
          </dt>
          <dd>
            <span>{{ activity.interim }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.laborHours') }}</span>
          </dt>
          <dd>
            <span>{{ activity.laborHours }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.memo') }}</span>
          </dt>
          <dd>
            <span>{{ activity.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.online') }}</span>
          </dt>
          <dd>
            <span>{{ activity.online }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.originalPicture') }}</span>
          </dt>
          <dd>
            <span>{{ activity.originalPicture }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.planCompleteDate') }}</span>
          </dt>
          <dd>
            <span v-if="activity.planCompleteDate">{{ formatDateLong(activity.planCompleteDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.planStartDate') }}</span>
          </dt>
          <dd>
            <span v-if="activity.planStartDate">{{ formatDateLong(activity.planStartDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.product') }}</span>
          </dt>
          <dd>
            <span>{{ activity.product }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.qualityQuantity') }}</span>
          </dt>
          <dd>
            <span>{{ activity.qualityQuantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.resultPicture') }}</span>
          </dt>
          <dd>
            <span>{{ activity.resultPicture }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.runtime') }}</span>
          </dt>
          <dd>
            <span>{{ activity.runtime }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.submitDate') }}</span>
          </dt>
          <dd>
            <span v-if="activity.submitDate">{{ formatDateLong(activity.submitDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.userComment') }}</span>
          </dt>
          <dd>
            <span>{{ activity.userComment }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.activity.userRate') }}</span>
          </dt>
          <dd>
            <span>{{ activity.userRate }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link v-if="activity.id" :to="{ name: 'ActivityEdit', params: { activityId: activity.id } }" custom v-slot="{ navigate }">
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./activity-details.component.ts"></script>
