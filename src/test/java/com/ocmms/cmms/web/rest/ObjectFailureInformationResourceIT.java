package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ObjectFailureInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ObjectFailureInformation;
import com.ocmms.cmms.repository.ObjectFailureInformationRepository;
import com.ocmms.cmms.service.dto.ObjectFailureInformationDTO;
import com.ocmms.cmms.service.mapper.ObjectFailureInformationMapper;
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
 * Integration tests for the {@link ObjectFailureInformationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ObjectFailureInformationResourceIT {

    private static final String DEFAULT_DIRECT_CAUSE = "AAAAAAAAAA";
    private static final String UPDATED_DIRECT_CAUSE = "BBBBBBBBBB";

    private static final String DEFAULT_INFLUENCE = "AAAAAAAAAA";
    private static final String UPDATED_INFLUENCE = "BBBBBBBBBB";

    private static final String DEFAULT_ROOT_CAUSE = "AAAAAAAAAA";
    private static final String UPDATED_ROOT_CAUSE = "BBBBBBBBBB";

    private static final String DEFAULT_SOLUTION = "AAAAAAAAAA";
    private static final String UPDATED_SOLUTION = "BBBBBBBBBB";

    private static final String DEFAULT_SUGGESTION = "AAAAAAAAAA";
    private static final String UPDATED_SUGGESTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/object-failure-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ObjectFailureInformationRepository objectFailureInformationRepository;

    @Autowired
    private ObjectFailureInformationMapper objectFailureInformationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restObjectFailureInformationMockMvc;

    private ObjectFailureInformation objectFailureInformation;

    private ObjectFailureInformation insertedObjectFailureInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectFailureInformation createEntity() {
        return new ObjectFailureInformation()
            .directCause(DEFAULT_DIRECT_CAUSE)
            .influence(DEFAULT_INFLUENCE)
            .rootCause(DEFAULT_ROOT_CAUSE)
            .solution(DEFAULT_SOLUTION)
            .suggestion(DEFAULT_SUGGESTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectFailureInformation createUpdatedEntity() {
        return new ObjectFailureInformation()
            .directCause(UPDATED_DIRECT_CAUSE)
            .influence(UPDATED_INFLUENCE)
            .rootCause(UPDATED_ROOT_CAUSE)
            .solution(UPDATED_SOLUTION)
            .suggestion(UPDATED_SUGGESTION);
    }

    @BeforeEach
    void initTest() {
        objectFailureInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedObjectFailureInformation != null) {
            objectFailureInformationRepository.delete(insertedObjectFailureInformation);
            insertedObjectFailureInformation = null;
        }
    }

    @Test
    @Transactional
    void createObjectFailureInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);
        var returnedObjectFailureInformationDTO = om.readValue(
            restObjectFailureInformationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailureInformationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ObjectFailureInformationDTO.class
        );

        // Validate the ObjectFailureInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedObjectFailureInformation = objectFailureInformationMapper.toEntity(returnedObjectFailureInformationDTO);
        assertObjectFailureInformationUpdatableFieldsEquals(
            returnedObjectFailureInformation,
            getPersistedObjectFailureInformation(returnedObjectFailureInformation)
        );

        insertedObjectFailureInformation = returnedObjectFailureInformation;
    }

    @Test
    @Transactional
    void createObjectFailureInformationWithExistingId() throws Exception {
        // Create the ObjectFailureInformation with an existing ID
        objectFailureInformation.setId(1L);
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restObjectFailureInformationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformations() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectFailureInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].directCause").value(hasItem(DEFAULT_DIRECT_CAUSE)))
            .andExpect(jsonPath("$.[*].influence").value(hasItem(DEFAULT_INFLUENCE)))
            .andExpect(jsonPath("$.[*].rootCause").value(hasItem(DEFAULT_ROOT_CAUSE)))
            .andExpect(jsonPath("$.[*].solution").value(hasItem(DEFAULT_SOLUTION)))
            .andExpect(jsonPath("$.[*].suggestion").value(hasItem(DEFAULT_SUGGESTION)));
    }

    @Test
    @Transactional
    void getObjectFailureInformation() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get the objectFailureInformation
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, objectFailureInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(objectFailureInformation.getId().intValue()))
            .andExpect(jsonPath("$.directCause").value(DEFAULT_DIRECT_CAUSE))
            .andExpect(jsonPath("$.influence").value(DEFAULT_INFLUENCE))
            .andExpect(jsonPath("$.rootCause").value(DEFAULT_ROOT_CAUSE))
            .andExpect(jsonPath("$.solution").value(DEFAULT_SOLUTION))
            .andExpect(jsonPath("$.suggestion").value(DEFAULT_SUGGESTION));
    }

    @Test
    @Transactional
    void getObjectFailureInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        Long id = objectFailureInformation.getId();

        defaultObjectFailureInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultObjectFailureInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultObjectFailureInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByDirectCauseIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where directCause equals to
        defaultObjectFailureInformationFiltering(
            "directCause.equals=" + DEFAULT_DIRECT_CAUSE,
            "directCause.equals=" + UPDATED_DIRECT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByDirectCauseIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where directCause in
        defaultObjectFailureInformationFiltering(
            "directCause.in=" + DEFAULT_DIRECT_CAUSE + "," + UPDATED_DIRECT_CAUSE,
            "directCause.in=" + UPDATED_DIRECT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByDirectCauseIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where directCause is not null
        defaultObjectFailureInformationFiltering("directCause.specified=true", "directCause.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByDirectCauseContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where directCause contains
        defaultObjectFailureInformationFiltering(
            "directCause.contains=" + DEFAULT_DIRECT_CAUSE,
            "directCause.contains=" + UPDATED_DIRECT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByDirectCauseNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where directCause does not contain
        defaultObjectFailureInformationFiltering(
            "directCause.doesNotContain=" + UPDATED_DIRECT_CAUSE,
            "directCause.doesNotContain=" + DEFAULT_DIRECT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByInfluenceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where influence equals to
        defaultObjectFailureInformationFiltering("influence.equals=" + DEFAULT_INFLUENCE, "influence.equals=" + UPDATED_INFLUENCE);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByInfluenceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where influence in
        defaultObjectFailureInformationFiltering(
            "influence.in=" + DEFAULT_INFLUENCE + "," + UPDATED_INFLUENCE,
            "influence.in=" + UPDATED_INFLUENCE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByInfluenceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where influence is not null
        defaultObjectFailureInformationFiltering("influence.specified=true", "influence.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByInfluenceContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where influence contains
        defaultObjectFailureInformationFiltering("influence.contains=" + DEFAULT_INFLUENCE, "influence.contains=" + UPDATED_INFLUENCE);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByInfluenceNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where influence does not contain
        defaultObjectFailureInformationFiltering(
            "influence.doesNotContain=" + UPDATED_INFLUENCE,
            "influence.doesNotContain=" + DEFAULT_INFLUENCE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByRootCauseIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where rootCause equals to
        defaultObjectFailureInformationFiltering("rootCause.equals=" + DEFAULT_ROOT_CAUSE, "rootCause.equals=" + UPDATED_ROOT_CAUSE);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByRootCauseIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where rootCause in
        defaultObjectFailureInformationFiltering(
            "rootCause.in=" + DEFAULT_ROOT_CAUSE + "," + UPDATED_ROOT_CAUSE,
            "rootCause.in=" + UPDATED_ROOT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByRootCauseIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where rootCause is not null
        defaultObjectFailureInformationFiltering("rootCause.specified=true", "rootCause.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByRootCauseContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where rootCause contains
        defaultObjectFailureInformationFiltering("rootCause.contains=" + DEFAULT_ROOT_CAUSE, "rootCause.contains=" + UPDATED_ROOT_CAUSE);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsByRootCauseNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where rootCause does not contain
        defaultObjectFailureInformationFiltering(
            "rootCause.doesNotContain=" + UPDATED_ROOT_CAUSE,
            "rootCause.doesNotContain=" + DEFAULT_ROOT_CAUSE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySolutionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where solution equals to
        defaultObjectFailureInformationFiltering("solution.equals=" + DEFAULT_SOLUTION, "solution.equals=" + UPDATED_SOLUTION);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySolutionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where solution in
        defaultObjectFailureInformationFiltering(
            "solution.in=" + DEFAULT_SOLUTION + "," + UPDATED_SOLUTION,
            "solution.in=" + UPDATED_SOLUTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySolutionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where solution is not null
        defaultObjectFailureInformationFiltering("solution.specified=true", "solution.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySolutionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where solution contains
        defaultObjectFailureInformationFiltering("solution.contains=" + DEFAULT_SOLUTION, "solution.contains=" + UPDATED_SOLUTION);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySolutionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where solution does not contain
        defaultObjectFailureInformationFiltering(
            "solution.doesNotContain=" + UPDATED_SOLUTION,
            "solution.doesNotContain=" + DEFAULT_SOLUTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySuggestionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where suggestion equals to
        defaultObjectFailureInformationFiltering("suggestion.equals=" + DEFAULT_SUGGESTION, "suggestion.equals=" + UPDATED_SUGGESTION);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySuggestionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where suggestion in
        defaultObjectFailureInformationFiltering(
            "suggestion.in=" + DEFAULT_SUGGESTION + "," + UPDATED_SUGGESTION,
            "suggestion.in=" + UPDATED_SUGGESTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySuggestionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where suggestion is not null
        defaultObjectFailureInformationFiltering("suggestion.specified=true", "suggestion.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySuggestionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where suggestion contains
        defaultObjectFailureInformationFiltering("suggestion.contains=" + DEFAULT_SUGGESTION, "suggestion.contains=" + UPDATED_SUGGESTION);
    }

    @Test
    @Transactional
    void getAllObjectFailureInformationsBySuggestionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        // Get all the objectFailureInformationList where suggestion does not contain
        defaultObjectFailureInformationFiltering(
            "suggestion.doesNotContain=" + UPDATED_SUGGESTION,
            "suggestion.doesNotContain=" + DEFAULT_SUGGESTION
        );
    }

    private void defaultObjectFailureInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultObjectFailureInformationShouldBeFound(shouldBeFound);
        defaultObjectFailureInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultObjectFailureInformationShouldBeFound(String filter) throws Exception {
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectFailureInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].directCause").value(hasItem(DEFAULT_DIRECT_CAUSE)))
            .andExpect(jsonPath("$.[*].influence").value(hasItem(DEFAULT_INFLUENCE)))
            .andExpect(jsonPath("$.[*].rootCause").value(hasItem(DEFAULT_ROOT_CAUSE)))
            .andExpect(jsonPath("$.[*].solution").value(hasItem(DEFAULT_SOLUTION)))
            .andExpect(jsonPath("$.[*].suggestion").value(hasItem(DEFAULT_SUGGESTION)));

        // Check, that the count call also returns 1
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultObjectFailureInformationShouldNotBeFound(String filter) throws Exception {
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restObjectFailureInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingObjectFailureInformation() throws Exception {
        // Get the objectFailureInformation
        restObjectFailureInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingObjectFailureInformation() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailureInformation
        ObjectFailureInformation updatedObjectFailureInformation = objectFailureInformationRepository
            .findById(objectFailureInformation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedObjectFailureInformation are not directly saved in db
        em.detach(updatedObjectFailureInformation);
        updatedObjectFailureInformation
            .directCause(UPDATED_DIRECT_CAUSE)
            .influence(UPDATED_INFLUENCE)
            .rootCause(UPDATED_ROOT_CAUSE)
            .solution(UPDATED_SOLUTION)
            .suggestion(UPDATED_SUGGESTION);
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(updatedObjectFailureInformation);

        restObjectFailureInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectFailureInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedObjectFailureInformationToMatchAllProperties(updatedObjectFailureInformation);
    }

    @Test
    @Transactional
    void putNonExistingObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectFailureInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailureInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateObjectFailureInformationWithPatch() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailureInformation using partial update
        ObjectFailureInformation partialUpdatedObjectFailureInformation = new ObjectFailureInformation();
        partialUpdatedObjectFailureInformation.setId(objectFailureInformation.getId());

        partialUpdatedObjectFailureInformation.directCause(UPDATED_DIRECT_CAUSE).solution(UPDATED_SOLUTION).suggestion(UPDATED_SUGGESTION);

        restObjectFailureInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectFailureInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectFailureInformation))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailureInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectFailureInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedObjectFailureInformation, objectFailureInformation),
            getPersistedObjectFailureInformation(objectFailureInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateObjectFailureInformationWithPatch() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailureInformation using partial update
        ObjectFailureInformation partialUpdatedObjectFailureInformation = new ObjectFailureInformation();
        partialUpdatedObjectFailureInformation.setId(objectFailureInformation.getId());

        partialUpdatedObjectFailureInformation
            .directCause(UPDATED_DIRECT_CAUSE)
            .influence(UPDATED_INFLUENCE)
            .rootCause(UPDATED_ROOT_CAUSE)
            .solution(UPDATED_SOLUTION)
            .suggestion(UPDATED_SUGGESTION);

        restObjectFailureInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectFailureInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectFailureInformation))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailureInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectFailureInformationUpdatableFieldsEquals(
            partialUpdatedObjectFailureInformation,
            getPersistedObjectFailureInformation(partialUpdatedObjectFailureInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, objectFailureInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamObjectFailureInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailureInformation.setId(longCount.incrementAndGet());

        // Create the ObjectFailureInformation
        ObjectFailureInformationDTO objectFailureInformationDTO = objectFailureInformationMapper.toDto(objectFailureInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailureInformationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(objectFailureInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectFailureInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteObjectFailureInformation() throws Exception {
        // Initialize the database
        insertedObjectFailureInformation = objectFailureInformationRepository.saveAndFlush(objectFailureInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the objectFailureInformation
        restObjectFailureInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, objectFailureInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return objectFailureInformationRepository.count();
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

    protected ObjectFailureInformation getPersistedObjectFailureInformation(ObjectFailureInformation objectFailureInformation) {
        return objectFailureInformationRepository.findById(objectFailureInformation.getId()).orElseThrow();
    }

    protected void assertPersistedObjectFailureInformationToMatchAllProperties(ObjectFailureInformation expectedObjectFailureInformation) {
        assertObjectFailureInformationAllPropertiesEquals(
            expectedObjectFailureInformation,
            getPersistedObjectFailureInformation(expectedObjectFailureInformation)
        );
    }

    protected void assertPersistedObjectFailureInformationToMatchUpdatableProperties(
        ObjectFailureInformation expectedObjectFailureInformation
    ) {
        assertObjectFailureInformationAllUpdatablePropertiesEquals(
            expectedObjectFailureInformation,
            getPersistedObjectFailureInformation(expectedObjectFailureInformation)
        );
    }
}
