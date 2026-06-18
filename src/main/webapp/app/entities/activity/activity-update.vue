<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="cmmsApplicationApp.activity.home.createOrEditLabel" data-cy="ActivityCreateUpdateHeading">
          {{ t$('cmmsApplicationApp.activity.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="activity.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="activity.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.activityNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="activityNumber"
              id="activity-activityNumber"
              data-cy="activityNumber"
              :class="{ valid: !v$.activityNumber.$invalid, invalid: v$.activityNumber.$invalid }"
              v-model="v$.activityNumber.$model"
              required
            />
            <div v-if="v$.activityNumber.$anyDirty && v$.activityNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.activityNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.actualCompleteDate') }}</label>
            <div class="d-flex">
              <input
                id="activity-actualCompleteDate"
                data-cy="actualCompleteDate"
                type="datetime-local"
                class="form-control"
                name="actualCompleteDate"
                :class="{ valid: !v$.actualCompleteDate.$invalid, invalid: v$.actualCompleteDate.$invalid }"
                :value="convertDateTimeFromServer(v$.actualCompleteDate.$model)"
                @change="updateInstantField('actualCompleteDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.actualStartDate') }}</label>
            <div class="d-flex">
              <input
                id="activity-actualStartDate"
                data-cy="actualStartDate"
                type="datetime-local"
                class="form-control"
                name="actualStartDate"
                :class="{ valid: !v$.actualStartDate.$invalid, invalid: v$.actualStartDate.$invalid }"
                :value="convertDateTimeFromServer(v$.actualStartDate.$model)"
                @change="updateInstantField('actualStartDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.description') }}</label>
            <input
              type="text"
              class="form-control"
              name="description"
              id="activity-description"
              data-cy="description"
              :class="{ valid: !v$.description.$invalid, invalid: v$.description.$invalid }"
              v-model="v$.description.$model"
              required
            />
            <div v-if="v$.description.$anyDirty && v$.description.$invalid">
              <small class="form-text text-danger" v-for="error of v$.description.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.downtimeHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="downtimeHours"
              id="activity-downtimeHours"
              data-cy="downtimeHours"
              :class="{ valid: !v$.downtimeHours.$invalid, invalid: v$.downtimeHours.$invalid }"
              v-model.number="v$.downtimeHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.durationHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="durationHours"
              id="activity-durationHours"
              data-cy="durationHours"
              :class="{ valid: !v$.durationHours.$invalid, invalid: v$.durationHours.$invalid }"
              v-model.number="v$.durationHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.interim') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="interim"
              id="activity-interim"
              data-cy="interim"
              :class="{ valid: !v$.interim.$invalid, invalid: v$.interim.$invalid }"
              v-model="v$.interim.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.laborHours') }}</label>
            <input
              type="number"
              class="form-control"
              name="laborHours"
              id="activity-laborHours"
              data-cy="laborHours"
              :class="{ valid: !v$.laborHours.$invalid, invalid: v$.laborHours.$invalid }"
              v-model.number="v$.laborHours.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.memo') }}</label>
            <input
              type="text"
              class="form-control"
              name="memo"
              id="activity-memo"
              data-cy="memo"
              :class="{ valid: !v$.memo.$invalid, invalid: v$.memo.$invalid }"
              v-model="v$.memo.$model"
            />
            <div v-if="v$.memo.$anyDirty && v$.memo.$invalid">
              <small class="form-text text-danger" v-for="error of v$.memo.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.online') }}</label>
            <input
              type="checkbox"
              class="form-control"
              name="online"
              id="activity-online"
              data-cy="online"
              :class="{ valid: !v$.online.$invalid, invalid: v$.online.$invalid }"
              v-model="v$.online.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.originalPicture') }}</label>
            <input
              type="text"
              class="form-control"
              name="originalPicture"
              id="activity-originalPicture"
              data-cy="originalPicture"
              :class="{ valid: !v$.originalPicture.$invalid, invalid: v$.originalPicture.$invalid }"
              v-model="v$.originalPicture.$model"
            />
            <div v-if="v$.originalPicture.$anyDirty && v$.originalPicture.$invalid">
              <small class="form-text text-danger" v-for="error of v$.originalPicture.$errors" :key="error.$uid">{{
                error.$message
              }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.planCompleteDate') }}</label>
            <div class="d-flex">
              <input
                id="activity-planCompleteDate"
                data-cy="planCompleteDate"
                type="datetime-local"
                class="form-control"
                name="planCompleteDate"
                :class="{ valid: !v$.planCompleteDate.$invalid, invalid: v$.planCompleteDate.$invalid }"
                :value="convertDateTimeFromServer(v$.planCompleteDate.$model)"
                @change="updateInstantField('planCompleteDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.planStartDate') }}</label>
            <div class="d-flex">
              <input
                id="activity-planStartDate"
                data-cy="planStartDate"
                type="datetime-local"
                class="form-control"
                name="planStartDate"
                :class="{ valid: !v$.planStartDate.$invalid, invalid: v$.planStartDate.$invalid }"
                :value="convertDateTimeFromServer(v$.planStartDate.$model)"
                @change="updateInstantField('planStartDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.product') }}</label>
            <input
              type="text"
              class="form-control"
              name="product"
              id="activity-product"
              data-cy="product"
              :class="{ valid: !v$.product.$invalid, invalid: v$.product.$invalid }"
              v-model="v$.product.$model"
            />
            <div v-if="v$.product.$anyDirty && v$.product.$invalid">
              <small class="form-text text-danger" v-for="error of v$.product.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.qualityQuantity') }}</label>
            <input
              type="number"
              class="form-control"
              name="qualityQuantity"
              id="activity-qualityQuantity"
              data-cy="qualityQuantity"
              :class="{ valid: !v$.qualityQuantity.$invalid, invalid: v$.qualityQuantity.$invalid }"
              v-model.number="v$.qualityQuantity.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.resultPicture') }}</label>
            <input
              type="text"
              class="form-control"
              name="resultPicture"
              id="activity-resultPicture"
              data-cy="resultPicture"
              :class="{ valid: !v$.resultPicture.$invalid, invalid: v$.resultPicture.$invalid }"
              v-model="v$.resultPicture.$model"
            />
            <div v-if="v$.resultPicture.$anyDirty && v$.resultPicture.$invalid">
              <small class="form-text text-danger" v-for="error of v$.resultPicture.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.runtime') }}</label>
            <input
              type="number"
              class="form-control"
              name="runtime"
              id="activity-runtime"
              data-cy="runtime"
              :class="{ valid: !v$.runtime.$invalid, invalid: v$.runtime.$invalid }"
              v-model.number="v$.runtime.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.submitDate') }}</label>
            <div class="d-flex">
              <input
                id="activity-submitDate"
                data-cy="submitDate"
                type="datetime-local"
                class="form-control"
                name="submitDate"
                :class="{ valid: !v$.submitDate.$invalid, invalid: v$.submitDate.$invalid }"
                :value="convertDateTimeFromServer(v$.submitDate.$model)"
                @change="updateInstantField('submitDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.userComment') }}</label>
            <input
              type="text"
              class="form-control"
              name="userComment"
              id="activity-userComment"
              data-cy="userComment"
              :class="{ valid: !v$.userComment.$invalid, invalid: v$.userComment.$invalid }"
              v-model="v$.userComment.$model"
            />
            <div v-if="v$.userComment.$anyDirty && v$.userComment.$invalid">
              <small class="form-text text-danger" v-for="error of v$.userComment.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="activity">{{ t$('cmmsApplicationApp.activity.userRate') }}</label>
            <input
              type="number"
              class="form-control"
              name="userRate"
              id="activity-userRate"
              data-cy="userRate"
              :class="{ valid: !v$.userRate.$invalid, invalid: v$.userRate.$invalid }"
              v-model.number="v$.userRate.$model"
            />
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./activity-update.component.ts"></script>
