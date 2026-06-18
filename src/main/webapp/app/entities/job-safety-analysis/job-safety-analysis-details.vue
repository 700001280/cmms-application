<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="jobSafetyAnalysis">
        <h2 class="jh-entity-heading" data-cy="jobSafetyAnalysisDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.detail.title') }}JobSafetyAnalysis</span> {{ jobSafetyAnalysis.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.approval') }}</span>
          </dt>
          <dd>
            <span>{{ jobSafetyAnalysis.approval }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.code') }}</span>
          </dt>
          <dd>
            <span>{{ jobSafetyAnalysis.code }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.memo') }}</span>
          </dt>
          <dd>
            <span>{{ jobSafetyAnalysis.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.stepDescription') }}</span>
          </dt>
          <dd>
            <span>{{ jobSafetyAnalysis.stepDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.jobSafetyAnalysis.template') }}</span>
          </dt>
          <dd>
            <span>{{ jobSafetyAnalysis.template }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="jobSafetyAnalysis.id"
          :to="{ name: 'JobSafetyAnalysisEdit', params: { jobSafetyAnalysisId: jobSafetyAnalysis.id } }"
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

<script lang="ts" src="./job-safety-analysis-details.component.ts"></script>
