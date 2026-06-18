<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="objectDamage">
        <h2 class="jh-entity-heading" data-cy="objectDamageDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.objectDamage.detail.title') }}ObjectDamage</span> {{ objectDamage.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamage.codeGroup') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamage.codeGroup }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamage.codeGroupDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamage.codeGroupDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamage.damageCode') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamage.damageCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.objectDamage.damageCodeDescription') }}</span>
          </dt>
          <dd>
            <span>{{ objectDamage.damageCodeDescription }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="objectDamage.id"
          :to="{ name: 'ObjectDamageEdit', params: { objectDamageId: objectDamage.id } }"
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

<script lang="ts" src="./object-damage-details.component.ts"></script>
