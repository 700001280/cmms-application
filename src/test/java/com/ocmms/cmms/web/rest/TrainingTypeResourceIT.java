package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TrainingTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TrainingType;
import com.ocmms.cmms.repository.TrainingTypeRepository;
import com.ocmms.cmms.service.dto.TrainingTypeDTO;
import com.ocmms.cmms.service.mapper.TrainingTypeMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link TrainingTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TrainingTypeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/training-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TrainingTypeRepository trainingTypeRepository;

    @Autowired
    private TrainingTypeMapper trainingTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTrainingTypeMockMvc;

    private TrainingType trainingType;

    private TrainingType insertedTrainingType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TrainingType createEntity() {
        return new TrainingType().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TrainingType createUpdatedEntity() {
        return new TrainingType().code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        trainingType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTrainingType != null) {
            trainingTypeRepository.delete(insertedTrainingType);
            insertedTrainingType = null;
        }
    }

    @Test
    @Transactional
    void createTrainingType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);
        var returnedTrainingTypeDTO = om.readValue(
            restTrainingTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trainingTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TrainingTypeDTO.class
        );

        // Validate the TrainingType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTrainingType = trainingTypeMapper.toEntity(returnedTrainingTypeDTO);
        assertTrainingTypeUpdatableFieldsEquals(returnedTrainingType, getPersistedTrainingType(returnedTrainingType));

        insertedTrainingType = returnedTrainingType;
    }

    @Test
    @Transactional
    void createTrainingTypeWithExistingId() throws Exception {
        // Create the TrainingType with an existing ID
        trainingType.setId(1L);
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTrainingTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trainingTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        trainingType.setDescription(null);

        // Create the TrainingType, which fails.
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        restTrainingTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trainingTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTrainingTypes() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(trainingType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getTrainingType() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get the trainingType
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, trainingType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(trainingType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getTrainingTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        Long id = trainingType.getId();

        defaultTrainingTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTrainingTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTrainingTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where code equals to
        defaultTrainingTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where code in
        defaultTrainingTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where code is not null
        defaultTrainingTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllTrainingTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where code contains
        defaultTrainingTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where code does not contain
        defaultTrainingTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where description equals to
        defaultTrainingTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where description in
        defaultTrainingTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTrainingTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where description is not null
        defaultTrainingTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllTrainingTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where description contains
        defaultTrainingTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllTrainingTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        // Get all the trainingTypeList where description does not contain
        defaultTrainingTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    private void defaultTrainingTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTrainingTypeShouldBeFound(shouldBeFound);
        defaultTrainingTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTrainingTypeShouldBeFound(String filter) throws Exception {
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(trainingType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));

        // Check, that the count call also returns 1
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTrainingTypeShouldNotBeFound(String filter) throws Exception {
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTrainingTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTrainingType() throws Exception {
        // Get the trainingType
        restTrainingTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTrainingType() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trainingType
        TrainingType updatedTrainingType = trainingTypeRepository.findById(trainingType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTrainingType are not directly saved in db
        em.detach(updatedTrainingType);
        updatedTrainingType.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(updatedTrainingType);

        restTrainingTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, trainingTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(trainingTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTrainingTypeToMatchAllProperties(updatedTrainingType);
    }

    @Test
    @Transactional
    void putNonExistingTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, trainingTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(trainingTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(trainingTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(trainingTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTrainingTypeWithPatch() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trainingType using partial update
        TrainingType partialUpdatedTrainingType = new TrainingType();
        partialUpdatedTrainingType.setId(trainingType.getId());

        partialUpdatedTrainingType.description(UPDATED_DESCRIPTION);

        restTrainingTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTrainingType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTrainingType))
            )
            .andExpect(status().isOk());

        // Validate the TrainingType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTrainingTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTrainingType, trainingType),
            getPersistedTrainingType(trainingType)
        );
    }

    @Test
    @Transactional
    void fullUpdateTrainingTypeWithPatch() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the trainingType using partial update
        TrainingType partialUpdatedTrainingType = new TrainingType();
        partialUpdatedTrainingType.setId(trainingType.getId());

        partialUpdatedTrainingType.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restTrainingTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTrainingType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTrainingType))
            )
            .andExpect(status().isOk());

        // Validate the TrainingType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTrainingTypeUpdatableFieldsEquals(partialUpdatedTrainingType, getPersistedTrainingType(partialUpdatedTrainingType));
    }

    @Test
    @Transactional
    void patchNonExistingTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, trainingTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(trainingTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(trainingTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTrainingType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        trainingType.setId(longCount.incrementAndGet());

        // Create the TrainingType
        TrainingTypeDTO trainingTypeDTO = trainingTypeMapper.toDto(trainingType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTrainingTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(trainingTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TrainingType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTrainingType() throws Exception {
        // Initialize the database
        insertedTrainingType = trainingTypeRepository.saveAndFlush(trainingType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the trainingType
        restTrainingTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, trainingType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return trainingTypeRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected TrainingType getPersistedTrainingType(TrainingType trainingType) {
        return trainingTypeRepository.findById(trainingType.getId()).orElseThrow();
    }

    protected void assertPersistedTrainingTypeToMatchAllProperties(TrainingType expectedTrainingType) {
        assertTrainingTypeAllPropertiesEquals(expectedTrainingType, getPersistedTrainingType(expectedTrainingType));
    }

    protected void assertPersistedTrainingTypeToMatchUpdatableProperties(TrainingType expectedTrainingType) {
        assertTrainingTypeAllUpdatablePropertiesEquals(expectedTrainingType, getPersistedTrainingType(expectedTrainingType));
    }
}
