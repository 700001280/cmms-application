<template>
  <div>
    <h2 id="page-heading" data-cy="DocumentationLibraryHeading">
      <span id="documentation-library">{{ t$('cmmsApplicationApp.documentationLibrary.home.title') }}</span>
      <div class="d-flex justify-content-end">
        <button class="btn btn-info me-2" @click="handleSyncList" :disabled="isFetching">
          <font-awesome-icon icon="sync" :spin="isFetching"></font-awesome-icon>
          <span>{{ t$('cmmsApplicationApp.documentationLibrary.home.refreshListLabel') }}</span>
        </button>
        <router-link :to="{ name: 'DocumentationLibraryCreate' }" custom v-slot="{ navigate }">
          <button
            @click="navigate"
            id="jh-create-entity"
            data-cy="entityCreateButton"
            class="btn btn-primary jh-create-entity create-documentation-library"
          >
            <font-awesome-icon icon="plus"></font-awesome-icon>
            <span>{{ t$('cmmsApplicationApp.documentationLibrary.home.createLabel') }}</span>
          </button>
        </router-link>
      </div>
    </h2>
    <br />
    <div class="alert alert-warning" v-if="!isFetching && documentationLibraries?.length === 0">
      <span>{{ t$('cmmsApplicationApp.documentationLibrary.home.notFound') }}</span>
    </div>
    <div class="table-responsive" v-if="documentationLibraries?.length > 0">
      <table class="table table-striped" aria-describedby="documentationLibraries">
        <thead>
          <tr>
            <th scope="col" @click="changeOrder('id')">
              <span>{{ t$('global.field.id') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'id'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('author')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.author') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'author'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('code')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'code'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('copyQuantity')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.copyQuantity') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'copyQuantity'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('edition')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.edition') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'edition'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('editionDate')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.editionDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'editionDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('expirationDate')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.expirationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'expirationDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('filename')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.filename') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'filename'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('filepath')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.filepath') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'filepath'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('filetype')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.filetype') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'filetype'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('isbn')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.isbn') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'isbn'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('lastModified')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.lastModified') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'lastModified'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('length')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.length') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'length'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('location')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.location') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'location'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('md5code')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.md5code') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'md5code'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('nextAuditDate')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.nextAuditDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'nextAuditDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('originalFileName')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.originalFileName') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'originalFileName'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('publisher')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.publisher') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'publisher'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('registrationDate')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.registrationDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'registrationDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('shaValue')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.shaValue') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'shaValue'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subSeriesNumber')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.subSeriesNumber') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'subSeriesNumber'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subSeriesTitle')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.subSeriesTitle') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'subSeriesTitle'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('subTitle')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.subTitle') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'subTitle'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('title')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.title') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'title'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('uploadDate')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.uploadDate') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'uploadDate'"></jhi-sort-indicator>
            </th>
            <th scope="col" @click="changeOrder('url')">
              <span>{{ t$('cmmsApplicationApp.documentationLibrary.url') }}</span>
              <jhi-sort-indicator :current-order="propOrder" :reverse="reverse" :field-name="'url'"></jhi-sort-indicator>
            </th>
            <th scope="col"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="documentationLibrary in documentationLibraries" :key="documentationLibrary.id" data-cy="entityTable">
            <td>
              <router-link :to="{ name: 'DocumentationLibraryView', params: { documentationLibraryId: documentationLibrary.id } }">{{
                documentationLibrary.id
              }}</router-link>
            </td>
            <td>{{ documentationLibrary.author }}</td>
            <td>{{ documentationLibrary.code }}</td>
            <td>{{ documentationLibrary.copyQuantity }}</td>
            <td>{{ documentationLibrary.edition }}</td>
            <td>{{ formatDateShort(documentationLibrary.editionDate) || '' }}</td>
            <td>{{ formatDateShort(documentationLibrary.expirationDate) || '' }}</td>
            <td>{{ documentationLibrary.filename }}</td>
            <td>{{ documentationLibrary.filepath }}</td>
            <td>{{ documentationLibrary.filetype }}</td>
            <td>{{ documentationLibrary.isbn }}</td>
            <td>{{ formatDateShort(documentationLibrary.lastModified) || '' }}</td>
            <td>{{ documentationLibrary.length }}</td>
            <td>{{ documentationLibrary.location }}</td>
            <td>{{ documentationLibrary.md5code }}</td>
            <td>{{ formatDateShort(documentationLibrary.nextAuditDate) || '' }}</td>
            <td>{{ documentationLibrary.originalFileName }}</td>
            <td>{{ documentationLibrary.publisher }}</td>
            <td>{{ formatDateShort(documentationLibrary.registrationDate) || '' }}</td>
            <td>{{ documentationLibrary.shaValue }}</td>
            <td>{{ documentationLibrary.subSeriesNumber }}</td>
            <td>{{ documentationLibrary.subSeriesTitle }}</td>
            <td>{{ documentationLibrary.subTitle }}</td>
            <td>{{ documentationLibrary.title }}</td>
            <td>{{ formatDateShort(documentationLibrary.uploadDate) || '' }}</td>
            <td>{{ documentationLibrary.url }}</td>
            <td class="text-end">
              <div class="btn-group">
                <router-link
                  :to="{ name: 'DocumentationLibraryView', params: { documentationLibraryId: documentationLibrary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-info btn-sm details" data-cy="entityDetailsButton">
                    <font-awesome-icon icon="eye"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.view') }}</span>
                  </button>
                </router-link>
                <router-link
                  :to="{ name: 'DocumentationLibraryEdit', params: { documentationLibraryId: documentationLibrary.id } }"
                  custom
                  v-slot="{ navigate }"
                >
                  <button @click="navigate" class="btn btn-primary btn-sm edit" data-cy="entityEditButton">
                    <font-awesome-icon icon="pencil-alt"></font-awesome-icon>
                    <span class="d-none d-md-inline">{{ t$('entity.action.edit') }}</span>
                  </button>
                </router-link>
                <b-button
                  @click="prepareRemove(documentationLibrary)"
                  variant="danger"
                  class="btn btn-sm"
                  data-cy="entityDeleteButton"
                  v-b-modal.removeEntity
                >
                  <font-awesome-icon icon="times"></font-awesome-icon>
                  <span class="d-none d-md-inline">{{ t$('entity.action.delete') }}</span>
                </b-button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <b-modal ref="removeEntity" id="removeEntity">
      <template #title>
        <span id="cmmsApplicationApp.documentationLibrary.delete.question" data-cy="documentationLibraryDeleteDialogHeading">{{
          t$('entity.delete.title')
        }}</span>
      </template>
      <div class="modal-body">
        <p id="jhi-delete-documentationLibrary-heading">
          {{ t$('cmmsApplicationApp.documentationLibrary.delete.question', { id: removeId }) }}
        </p>
      </div>
      <template #footer>
        <div>
          <button type="button" class="btn btn-secondary" @click="closeDialog()">{{ t$('entity.action.cancel') }}</button>
          <button
            type="button"
            class="btn btn-primary"
            id="jhi-confirm-delete-documentationLibrary"
            data-cy="entityConfirmDeleteButton"
            @click="removeDocumentationLibrary"
          >
            {{ t$('entity.action.delete') }}
          </button>
        </div>
      </template>
    </b-modal>
    <div v-show="documentationLibraries?.length > 0">
      <div class="d-flex justify-content-center">
        <jhi-item-count :page="page" :total="queryCount" :items-per-page="itemsPerPage"></jhi-item-count>
      </div>
      <div class="d-flex justify-content-center">
        <b-pagination size="md" :total-rows="totalItems" v-model="page" :per-page="itemsPerPage"></b-pagination>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./documentation-library.component.ts"></script>
