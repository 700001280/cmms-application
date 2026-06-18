package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TechnicalObjectParameterAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TechnicalObjectParameter;
import com.ocmms.cmms.repository.TechnicalObjectParameterRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectParameterDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectParameterMapper;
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
 * Integration tests for the {@link TechnicalObjectParameterResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TechnicalObjectParameterResourceIT {

    private static final String DEFAULT_PARAMETER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PARAMETER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PARAMETER_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_PARAMETER_VALUE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/technical-object-parameters";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TechnicalObjectParameterRepository technicalObjectParameterRepository;

    @Autowired
    private TechnicalObjectParameterMapper technicalObjectParameterMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTechnicalObjectParameterMockMvc;

    private TechnicalObjectParameter technicalObjectParameter;

    private TechnicalObjectParameter insertedTechnicalObjectParameter;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectParameter createEntity() {
        return new TechnicalObjectParameter().parameterName(DEFAULT_PARAMETER_NAME).parameterValue(DEFAULT_PARAMETER_VALUE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectParameter createUpdatedEntity() {
        return new TechnicalObjectParameter().parameterName(UPDATED_PARAMETER_NAME).parameterValue(UPDATED_PARAMETER_VALUE);
    }

    @BeforeEach
    void initTest() {
        technicalObjectParameter = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTechnicalObjectParameter != null) {
            technicalObjectParameterRepository.delete(insertedTechnicalObjectParameter);
            insertedTechnicalObjectParameter = null;
        }
    }

    @Test
    @Transactional
    void createTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);
        var returnedTechnicalObjectParameterDTO = om.readValue(
            restTechnicalObjectParameterMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectParameterDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TechnicalObjectParameterDTO.class
        );

        // Validate the TechnicalObjectParameter in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTechnicalObjectParameter = technicalObjectParameterMapper.toEntity(returnedTechnicalObjectParameterDTO);
        assertTechnicalObjectParameterUpdatableFieldsEquals(
            returnedTechnicalObjectParameter,
            getPersistedTechnicalObjectParameter(returnedTechnicalObjectParameter)
        );

        insertedTechnicalObjectParameter = returnedTechnicalObjectParameter;
    }

    @Test
    @Transactional
    void createTechnicalObjectParameterWithExistingId() throws Exception {
        // Create the TechnicalObjectParameter with an existing ID
        technicalObjectParameter.setId(1L);
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTechnicalObjectParameterMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkParameterNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectParameter.setParameterName(null);

        // Create the TechnicalObjectParameter, which fails.
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        restTechnicalObjectParameterMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkParameterValueIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectParameter.setParameterValue(null);

        // Create the TechnicalObjectParameter, which fails.
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        restTechnicalObjectParameterMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParameters() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectParameter.getId().intValue())))
            .andExpect(jsonPath("$.[*].parameterName").value(hasItem(DEFAULT_PARAMETER_NAME)))
            .andExpect(jsonPath("$.[*].parameterValue").value(hasItem(DEFAULT_PARAMETER_VALUE)));
    }

    @Test
    @Transactional
    void getTechnicalObjectParameter() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get the technicalObjectParameter
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL_ID, technicalObjectParameter.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(technicalObjectParameter.getId().intValue()))
            .andExpect(jsonPath("$.parameterName").value(DEFAULT_PARAMETER_NAME))
            .andExpect(jsonPath("$.parameterValue").value(DEFAULT_PARAMETER_VALUE));
    }

    @Test
    @Transactional
    void getTechnicalObjectParametersByIdFiltering() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        Long id = technicalObjectParameter.getId();

        defaultTechnicalObjectParameterFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTechnicalObjectParameterFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTechnicalObjectParameterFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterName equals to
        defaultTechnicalObjectParameterFiltering(
            "parameterName.equals=" + DEFAULT_PARAMETER_NAME,
            "parameterName.equals=" + UPDATED_PARAMETER_NAME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterName in
        defaultTechnicalObjectParameterFiltering(
            "parameterName.in=" + DEFAULT_PARAMETER_NAME + "," + UPDATED_PARAMETER_NAME,
            "parameterName.in=" + UPDATED_PARAMETER_NAME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterName is not null
        defaultTechnicalObjectParameterFiltering("parameterName.specified=true", "parameterName.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterName contains
        defaultTechnicalObjectParameterFiltering(
            "parameterName.contains=" + DEFAULT_PARAMETER_NAME,
            "parameterName.contains=" + UPDATED_PARAMETER_NAME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterName does not contain
        defaultTechnicalObjectParameterFiltering(
            "parameterName.doesNotContain=" + UPDATED_PARAMETER_NAME,
            "parameterName.doesNotContain=" + DEFAULT_PARAMETER_NAME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterValue equals to
        defaultTechnicalObjectParameterFiltering(
            "parameterValue.equals=" + DEFAULT_PARAMETER_VALUE,
            "parameterValue.equals=" + UPDATED_PARAMETER_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterValue in
        defaultTechnicalObjectParameterFiltering(
            "parameterValue.in=" + DEFAULT_PARAMETER_VALUE + "," + UPDATED_PARAMETER_VALUE,
            "parameterValue.in=" + UPDATED_PARAMETER_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterValue is not null
        defaultTechnicalObjectParameterFiltering("parameterValue.specified=true", "parameterValue.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterValueContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterValue contains
        defaultTechnicalObjectParameterFiltering(
            "parameterValue.contains=" + DEFAULT_PARAMETER_VALUE,
            "parameterValue.contains=" + UPDATED_PARAMETER_VALUE
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectParametersByParameterValueNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        // Get all the technicalObjectParameterList where parameterValue does not contain
        defaultTechnicalObjectParameterFiltering(
            "parameterValue.doesNotContain=" + UPDATED_PARAMETER_VALUE,
            "parameterValue.doesNotContain=" + DEFAULT_PARAMETER_VALUE
        );
    }

    private void defaultTechnicalObjectParameterFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTechnicalObjectParameterShouldBeFound(shouldBeFound);
        defaultTechnicalObjectParameterShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTechnicalObjectParameterShouldBeFound(String filter) throws Exception {
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectParameter.getId().intValue())))
            .andExpect(jsonPath("$.[*].parameterName").value(hasItem(DEFAULT_PARAMETER_NAME)))
            .andExpect(jsonPath("$.[*].parameterValue").value(hasItem(DEFAULT_PARAMETER_VALUE)));

        // Check, that the count call also returns 1
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTechnicalObjectParameterShouldNotBeFound(String filter) throws Exception {
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTechnicalObjectParameterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTechnicalObjectParameter() throws Exception {
        // Get the technicalObjectParameter
        restTechnicalObjectParameterMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTechnicalObjectParameter() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectParameter
        TechnicalObjectParameter updatedTechnicalObjectParameter = technicalObjectParameterRepository
            .findById(technicalObjectParameter.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedTechnicalObjectParameter are not directly saved in db
        em.detach(updatedTechnicalObjectParameter);
        updatedTechnicalObjectParameter.parameterName(UPDATED_PARAMETER_NAME).parameterValue(UPDATED_PARAMETER_VALUE);
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(updatedTechnicalObjectParameter);

        restTechnicalObjectParameterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectParameterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTechnicalObjectParameterToMatchAllProperties(updatedTechnicalObjectParameter);
    }

    @Test
    @Transactional
    void putNonExistingTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectParameterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectParameterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTechnicalObjectParameterWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectParameter using partial update
        TechnicalObjectParameter partialUpdatedTechnicalObjectParameter = new TechnicalObjectParameter();
        partialUpdatedTechnicalObjectParameter.setId(technicalObjectParameter.getId());

        partialUpdatedTechnicalObjectParameter.parameterName(UPDATED_PARAMETER_NAME);

        restTechnicalObjectParameterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectParameter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectParameter))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectParameter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectParameterUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTechnicalObjectParameter, technicalObjectParameter),
            getPersistedTechnicalObjectParameter(technicalObjectParameter)
        );
    }

    @Test
    @Transactional
    void fullUpdateTechnicalObjectParameterWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectParameter using partial update
        TechnicalObjectParameter partialUpdatedTechnicalObjectParameter = new TechnicalObjectParameter();
        partialUpdatedTechnicalObjectParameter.setId(technicalObjectParameter.getId());

        partialUpdatedTechnicalObjectParameter.parameterName(UPDATED_PARAMETER_NAME).parameterValue(UPDATED_PARAMETER_VALUE);

        restTechnicalObjectParameterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectParameter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectParameter))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectParameter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectParameterUpdatableFieldsEquals(
            partialUpdatedTechnicalObjectParameter,
            getPersistedTechnicalObjectParameter(partialUpdatedTechnicalObjectParameter)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, technicalObjectParameterDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTechnicalObjectParameter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectParameter.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectParameter
        TechnicalObjectParameterDTO technicalObjectParameterDTO = technicalObjectParameterMapper.toDto(technicalObjectParameter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectParameterMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(technicalObjectParameterDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectParameter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTechnicalObjectParameter() throws Exception {
        // Initialize the database
        insertedTechnicalObjectParameter = technicalObjectParameterRepository.saveAndFlush(technicalObjectParameter);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the technicalObjectParameter
        restTechnicalObjectParameterMockMvc
            .perform(delete(ENTITY_API_URL_ID, technicalObjectParameter.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return technicalObjectParameterRepository.count();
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

    protected TechnicalObjectParameter getPersistedTechnicalObjectParameter(TechnicalObjectParameter technicalObjectParameter) {
        return technicalObjectParameterRepository.findById(technicalObjectParameter.getId()).orElseThrow();
    }

    protected void assertPersistedTechnicalObjectParameterToMatchAllProperties(TechnicalObjectParameter expectedTechnicalObjectParameter) {
        assertTechnicalObjectParameterAllPropertiesEquals(
            expectedTechnicalObjectParameter,
            getPersistedTechnicalObjectParameter(expectedTechnicalObjectParameter)
        );
    }

    protected void assertPersistedTechnicalObjectParameterToMatchUpdatableProperties(
        TechnicalObjectParameter expectedTechnicalObjectParameter
    ) {
        assertTechnicalObjectParameterAllUpdatablePropertiesEquals(
            expectedTechnicalObjectParameter,
            getPersistedTechnicalObjectParameter(expectedTechnicalObjectParameter)
        );
    }
}
