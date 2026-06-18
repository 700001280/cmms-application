<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="materialDictionary">
        <h2 class="jh-entity-heading" data-cy="materialDictionaryDetailsHeading">
          <span>{{ t$('cmmsApplicationApp.materialDictionary.detail.title') }}MaterialDictionary</span> {{ materialDictionary.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.classAbbrivaition') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.classAbbrivaition }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.classDefinition') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.classDefinition }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.directMaterial') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.directMaterial }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.itemRef') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.itemRef }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.mandatoryInd') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.mandatoryInd }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.materialClass') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.materialClass }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.podSeq') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.podSeq }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.property') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.property }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.propertyAbbreviation') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.propertyAbbreviation }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.propertyDefinition') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.propertyDefinition }}</span>
          </dd>
          <dt>
            <span>{{ t$('cmmsApplicationApp.materialDictionary.sfdSeq') }}</span>
          </dt>
          <dd>
            <span>{{ materialDictionary.sfdSeq }}</span>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="materialDictionary.id"
          :to="{ name: 'MaterialDictionaryEdit', params: { materialDictionaryId: materialDictionary.id } }"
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

<script lang="ts" src="./material-dictionary-details.component.ts"></script>
