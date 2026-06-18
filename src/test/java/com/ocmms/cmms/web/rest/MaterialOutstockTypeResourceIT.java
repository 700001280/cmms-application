package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialOutstockTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialOutstockType;
import com.ocmms.cmms.repository.MaterialOutstockTypeRepository;
import com.ocmms.cmms.service.dto.MaterialOutstockTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockTypeMapper;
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
 * Integration tests for the {@link MaterialOutstockTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialOutstockTypeResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-outstock-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialOutstockTypeRepository materialOutstockTypeRepository;

    @Autowired
    private MaterialOutstockTypeMapper materialOutstockTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialOutstockTypeMockMvc;

    private MaterialOutstockType materialOutstockType;

    private MaterialOutstockType insertedMaterialOutstockType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialOutstockType createEntity() {
        return new MaterialOutstockType().description(DEFAULT_DESCRIPTION).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialOutstockType createUpdatedEntity() {
        return new MaterialOutstockType().description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        materialOutstockType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialOutstockType != null) {
            materialOutstockTypeRepository.delete(insertedMaterialOutstockType);
            insertedMaterialOutstockType = null;
        }
    }

    @Test
    @Transactional
    void createMaterialOutstockType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);
        var returnedMaterialOutstockTypeDTO = om.readValue(
            restMaterialOutstockTypeMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockTypeDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialOutstockTypeDTO.class
        );

        // Validate the MaterialOutstockType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialOutstockType = materialOutstockTypeMapper.toEntity(returnedMaterialOutstockTypeDTO);
        assertMaterialOutstockTypeUpdatableFieldsEquals(
            returnedMaterialOutstockType,
            getPersistedMaterialOutstockType(returnedMaterialOutstockType)
        );

        insertedMaterialOutstockType = returnedMaterialOutstockType;
    }

    @Test
    @Transactional
    void createMaterialOutstockTypeWithExistingId() throws Exception {
        // Create the MaterialOutstockType with an existing ID
        materialOutstockType.setId(1L);
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialOutstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialOutstockType.setDescription(null);

        // Create the MaterialOutstockType, which fails.
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        restMaterialOutstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialOutstockType.setType(null);

        // Create the MaterialOutstockType, which fails.
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        restMaterialOutstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypes() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialOutstockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getMaterialOutstockType() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get the materialOutstockType
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, materialOutstockType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialOutstockType.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getMaterialOutstockTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        Long id = materialOutstockType.getId();

        defaultMaterialOutstockTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialOutstockTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialOutstockTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where description equals to
        defaultMaterialOutstockTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where description in
        defaultMaterialOutstockTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where description is not null
        defaultMaterialOutstockTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where description contains
        defaultMaterialOutstockTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where description does not contain
        defaultMaterialOutstockTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where type equals to
        defaultMaterialOutstockTypeFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where type in
        defaultMaterialOutstockTypeFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where type is not null
        defaultMaterialOutstockTypeFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where type contains
        defaultMaterialOutstockTypeFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialOutstockTypesByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        // Get all the materialOutstockTypeList where type does not contain
        defaultMaterialOutstockTypeFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultMaterialOutstockTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialOutstockTypeShouldBeFound(shouldBeFound);
        defaultMaterialOutstockTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialOutstockTypeShouldBeFound(String filter) throws Exception {
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialOutstockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialOutstockTypeShouldNotBeFound(String filter) throws Exception {
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialOutstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialOutstockType() throws Exception {
        // Get the materialOutstockType
        restMaterialOutstockTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialOutstockType() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstockType
        MaterialOutstockType updatedMaterialOutstockType = materialOutstockTypeRepository
            .findById(materialOutstockType.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialOutstockType are not directly saved in db
        em.detach(updatedMaterialOutstockType);
        updatedMaterialOutstockType.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(updatedMaterialOutstockType);

        restMaterialOutstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialOutstockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialOutstockTypeToMatchAllProperties(updatedMaterialOutstockType);
    }

    @Test
    @Transactional
    void putNonExistingMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialOutstockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialOutstockTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialOutstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstockType using partial update
        MaterialOutstockType partialUpdatedMaterialOutstockType = new MaterialOutstockType();
        partialUpdatedMaterialOutstockType.setId(materialOutstockType.getId());

        restMaterialOutstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialOutstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialOutstockType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialOutstockTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialOutstockType, materialOutstockType),
            getPersistedMaterialOutstockType(materialOutstockType)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialOutstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialOutstockType using partial update
        MaterialOutstockType partialUpdatedMaterialOutstockType = new MaterialOutstockType();
        partialUpdatedMaterialOutstockType.setId(materialOutstockType.getId());

        partialUpdatedMaterialOutstockType.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);

        restMaterialOutstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialOutstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialOutstockType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialOutstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialOutstockTypeUpdatableFieldsEquals(
            partialUpdatedMaterialOutstockType,
            getPersistedMaterialOutstockType(partialUpdatedMaterialOutstockType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialOutstockTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialOutstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialOutstockType.setId(longCount.incrementAndGet());

        // Create the MaterialOutstockType
        MaterialOutstockTypeDTO materialOutstockTypeDTO = materialOutstockTypeMapper.toDto(materialOutstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialOutstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialOutstockTypeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialOutstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialOutstockType() throws Exception {
        // Initialize the database
        insertedMaterialOutstockType = materialOutstockTypeRepository.saveAndFlush(materialOutstockType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialOutstockType
        restMaterialOutstockTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialOutstockType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialOutstockTypeRepository.count();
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

    protected MaterialOutstockType getPersistedMaterialOutstockType(MaterialOutstockType materialOutstockType) {
        return materialOutstockTypeRepository.findById(materialOutstockType.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialOutstockTypeToMatchAllProperties(MaterialOutstockType expectedMaterialOutstockType) {
        assertMaterialOutstockTypeAllPropertiesEquals(
            expectedMaterialOutstockType,
            getPersistedMaterialOutstockType(expectedMaterialOutstockType)
        );
    }

    protected void assertPersistedMaterialOutstockTypeToMatchUpdatableProperties(MaterialOutstockType expectedMaterialOutstockType) {
        assertMaterialOutstockTypeAllUpdatablePropertiesEquals(
            expectedMaterialOutstockType,
            getPersistedMaterialOutstockType(expectedMaterialOutstockType)
        );
    }
}
