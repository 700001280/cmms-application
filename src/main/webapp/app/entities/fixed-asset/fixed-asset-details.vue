<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="fixedAsset">
        <h2 class="jh-entity-heading" data-cy="fixedAssetDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.fixedAsset.detail.title') }}FixedAsset</span> {{ fixedAsset.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.acquiredDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.acquiredDate">{{ formatDateLong(fixedAsset.acquiredDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.assetCode') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.assetCode }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.capitalizedDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.capitalizedDate">{{ formatDateLong(fixedAsset.capitalizedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.capitalizedValue') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.capitalizedValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.depreciationRate') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.depreciationRate }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.depreciationStartDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.depreciationStartDate">{{ formatDateLong(fixedAsset.depreciationStartDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.depreciationYear') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.depreciationYear }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.description') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.description }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.disposedDate') }}</span>
          </dt>
          <dd>
            <span v-if="fixedAsset.disposedDate">{{ formatDateLong(fixedAsset.disposedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.localDescription') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.localDescription }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.memo') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.fixedAsset.projectNumber') }}</span>
          </dt>
          <dd>
            <span>{{ fixedAsset.projectNumber }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="fixedAsset.id"
          :to="{ name: 'FixedAssetEdit', params: { fixedAssetId: fixedAsset.id } }"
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

<script lang="ts" src="./fixed-asset-details.component.ts"></script>
