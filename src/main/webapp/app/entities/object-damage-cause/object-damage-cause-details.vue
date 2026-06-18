<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="objectDamageCause">
        <h2 class="jh-entity-heading" data-cy="objectDamageCauseDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.objectDamageCause.detail.title') }}ObjectDamageCause</span> {{ objectDamageCause.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.causeCode') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamageCause.causeCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.causeCodeDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamageCause.causeCodeDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.codeGroup') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamageCause.codeGroup }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.codeGroupDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamageCause.codeGroupDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamageCause.explanation') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamageCause.explanation }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="objectDamageCause.id"
          :to="{ name: 'ObjectDamageCauseEdit', params: { objectDamageCauseId: objectDamageCause.id } }"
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

<script lang="ts" src="./object-damage-cause-details.component.ts"></script>
