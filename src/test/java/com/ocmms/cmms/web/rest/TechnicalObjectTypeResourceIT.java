package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TechnicalObjectTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TechnicalObjectType;
import com.ocmms.cmms.repository.TechnicalObjectTypeRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectTypeDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectTypeMapper;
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
 * Integration tests for the {@link TechnicalObjectTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TechnicalObjectTypeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ROOT = false;
    private static final Boolean UPDATED_ROOT = true;

    private static final String ENTITY_API_URL = "/api/technical-object-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TechnicalObjectTypeRepository technicalObjectTypeRepository;

    @Autowired
    private TechnicalObjectTypeMapper technicalObjectTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTechnicalObjectTypeMockMvc;

    private TechnicalObjectType technicalObjectType;

    private TechnicalObjectType insertedTechnicalObjectType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectType createEntity() {
        return new TechnicalObjectType().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION).root(DEFAULT_ROOT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectType createUpdatedEntity() {
        return new TechnicalObjectType().code(UPDATED_CODE).description(UPDATED_DESCRIPTION).root(UPDATED_ROOT);
    }

    @BeforeEach
    void initTest() {
        technicalObjectType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTechnicalObjectType != null) {
            technicalObjectTypeRepository.delete(insertedTechnicalObjectType);
            insertedTechnicalObjectType = null;
        }
    }

    @Test
    @Transactional
    void createTechnicalObjectType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);
        var returnedTechnicalObjectTypeDTO = om.readValue(
            restTechnicalObjectTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TechnicalObjectTypeDTO.class
        );

        // Validate the TechnicalObjectType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTechnicalObjectType = technicalObjectTypeMapper.toEntity(returnedTechnicalObjectTypeDTO);
        assertTechnicalObjectTypeUpdatableFieldsEquals(
            returnedTechnicalObjectType,
            getPersistedTechnicalObjectType(returnedTechnicalObjectType)
        );

        insertedTechnicalObjectType = returnedTechnicalObjectType;
    }

    @Test
    @Transactional
    void createTechnicalObjectTypeWithExistingId() throws Exception {
        // Create the TechnicalObjectType with an existing ID
        technicalObjectType.setId(1L);
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTechnicalObjectTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectType.setCode(null);

        // Create the TechnicalObjectType, which fails.
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        restTechnicalObjectTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectType.setDescription(null);

        // Create the TechnicalObjectType, which fails.
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        restTechnicalObjectTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypes() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)));
    }

    @Test
    @Transactional
    void getTechnicalObjectType() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get the technicalObjectType
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, technicalObjectType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(technicalObjectType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.root").value(DEFAULT_ROOT));
    }

    @Test
    @Transactional
    void getTechnicalObjectTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        Long id = technicalObjectType.getId();

        defaultTechnicalObjectTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTechnicalObjectTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTechnicalObjectTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where code equals to
        defaultTechnicalObjectTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where code in
        defaultTechnicalObjectTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where code is not null
        defaultTechnicalObjectTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where code contains
        defaultTechnicalObjectTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where code does not contain
        defaultTechnicalObjectTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where description equals to
        defaultTechnicalObjectTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where description in
        defaultTechnicalObjectTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where description is not null
        defaultTechnicalObjectTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where description contains
        defaultTechnicalObjectTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where description does not contain
        defaultTechnicalObjectTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where root equals to
        defaultTechnicalObjectTypeFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where root in
        defaultTechnicalObjectTypeFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectTypesByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        // Get all the technicalObjectTypeList where root is not null
        defaultTechnicalObjectTypeFiltering("root.specified=true", "root.specified=false");
    }

    private void defaultTechnicalObjectTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTechnicalObjectTypeShouldBeFound(shouldBeFound);
        defaultTechnicalObjectTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTechnicalObjectTypeShouldBeFound(String filter) throws Exception {
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)));

        // Check, that the count call also returns 1
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTechnicalObjectTypeShouldNotBeFound(String filter) throws Exception {
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTechnicalObjectTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTechnicalObjectType() throws Exception {
        // Get the technicalObjectType
        restTechnicalObjectTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTechnicalObjectType() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectType
        TechnicalObjectType updatedTechnicalObjectType = technicalObjectTypeRepository.findById(technicalObjectType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTechnicalObjectType are not directly saved in db
        em.detach(updatedTechnicalObjectType);
        updatedTechnicalObjectType.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).root(UPDATED_ROOT);
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(updatedTechnicalObjectType);

        restTechnicalObjectTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTechnicalObjectTypeToMatchAllProperties(updatedTechnicalObjectType);
    }

    @Test
    @Transactional
    void putNonExistingTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTechnicalObjectTypeWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectType using partial update
        TechnicalObjectType partialUpdatedTechnicalObjectType = new TechnicalObjectType();
        partialUpdatedTechnicalObjectType.setId(technicalObjectType.getId());

        partialUpdatedTechnicalObjectType.root(UPDATED_ROOT);

        restTechnicalObjectTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectType))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTechnicalObjectType, technicalObjectType),
            getPersistedTechnicalObjectType(technicalObjectType)
        );
    }

    @Test
    @Transactional
    void fullUpdateTechnicalObjectTypeWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectType using partial update
        TechnicalObjectType partialUpdatedTechnicalObjectType = new TechnicalObjectType();
        partialUpdatedTechnicalObjectType.setId(technicalObjectType.getId());

        partialUpdatedTechnicalObjectType.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).root(UPDATED_ROOT);

        restTechnicalObjectTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectType))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectTypeUpdatableFieldsEquals(
            partialUpdatedTechnicalObjectType,
            getPersistedTechnicalObjectType(partialUpdatedTechnicalObjectType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, technicalObjectTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTechnicalObjectType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectType.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectType
        TechnicalObjectTypeDTO technicalObjectTypeDTO = technicalObjectTypeMapper.toDto(technicalObjectType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectTypeMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(technicalObjectTypeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTechnicalObjectType() throws Exception {
        // Initialize the database
        insertedTechnicalObjectType = technicalObjectTypeRepository.saveAndFlush(technicalObjectType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the technicalObjectType
        restTechnicalObjectTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, technicalObjectType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return technicalObjectTypeRepository.count();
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

    protected TechnicalObjectType getPersistedTechnicalObjectType(TechnicalObjectType technicalObjectType) {
        return technicalObjectTypeRepository.findById(technicalObjectType.getId()).orElseThrow();
    }

    protected void assertPersistedTechnicalObjectTypeToMatchAllProperties(TechnicalObjectType expectedTechnicalObjectType) {
        assertTechnicalObjectTypeAllPropertiesEquals(
            expectedTechnicalObjectType,
            getPersistedTechnicalObjectType(expectedTechnicalObjectType)
        );
    }

    protected void assertPersistedTechnicalObjectTypeToMatchUpdatableProperties(TechnicalObjectType expectedTechnicalObjectType) {
        assertTechnicalObjectTypeAllUpdatablePropertiesEquals(
            expectedTechnicalObjectType,
            getPersistedTechnicalObjectType(expectedTechnicalObjectType)
        );
    }
}
