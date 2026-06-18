package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInstockTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInstockType;
import com.ocmms.cmms.repository.MaterialInstockTypeRepository;
import com.ocmms.cmms.service.dto.MaterialInstockTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockTypeMapper;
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
 * Integration tests for the {@link MaterialInstockTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialInstockTypeResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-instock-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInstockTypeRepository materialInstockTypeRepository;

    @Autowired
    private MaterialInstockTypeMapper materialInstockTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInstockTypeMockMvc;

    private MaterialInstockType materialInstockType;

    private MaterialInstockType insertedMaterialInstockType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockType createEntity() {
        return new MaterialInstockType().description(DEFAULT_DESCRIPTION).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockType createUpdatedEntity() {
        return new MaterialInstockType().description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        materialInstockType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInstockType != null) {
            materialInstockTypeRepository.delete(insertedMaterialInstockType);
            insertedMaterialInstockType = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInstockType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);
        var returnedMaterialInstockTypeDTO = om.readValue(
            restMaterialInstockTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInstockTypeDTO.class
        );

        // Validate the MaterialInstockType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInstockType = materialInstockTypeMapper.toEntity(returnedMaterialInstockTypeDTO);
        assertMaterialInstockTypeUpdatableFieldsEquals(
            returnedMaterialInstockType,
            getPersistedMaterialInstockType(returnedMaterialInstockType)
        );

        insertedMaterialInstockType = returnedMaterialInstockType;
    }

    @Test
    @Transactional
    void createMaterialInstockTypeWithExistingId() throws Exception {
        // Create the MaterialInstockType with an existing ID
        materialInstockType.setId(1L);
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInstockType.setDescription(null);

        // Create the MaterialInstockType, which fails.
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        restMaterialInstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInstockType.setType(null);

        // Create the MaterialInstockType, which fails.
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        restMaterialInstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypes() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getMaterialInstockType() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get the materialInstockType
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInstockType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInstockType.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getMaterialInstockTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        Long id = materialInstockType.getId();

        defaultMaterialInstockTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInstockTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInstockTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where description equals to
        defaultMaterialInstockTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where description in
        defaultMaterialInstockTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where description is not null
        defaultMaterialInstockTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where description contains
        defaultMaterialInstockTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where description does not contain
        defaultMaterialInstockTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where type equals to
        defaultMaterialInstockTypeFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where type in
        defaultMaterialInstockTypeFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where type is not null
        defaultMaterialInstockTypeFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where type contains
        defaultMaterialInstockTypeFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockTypesByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        // Get all the materialInstockTypeList where type does not contain
        defaultMaterialInstockTypeFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultMaterialInstockTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInstockTypeShouldBeFound(shouldBeFound);
        defaultMaterialInstockTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInstockTypeShouldBeFound(String filter) throws Exception {
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInstockTypeShouldNotBeFound(String filter) throws Exception {
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInstockType() throws Exception {
        // Get the materialInstockType
        restMaterialInstockTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInstockType() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockType
        MaterialInstockType updatedMaterialInstockType = materialInstockTypeRepository.findById(materialInstockType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInstockType are not directly saved in db
        em.detach(updatedMaterialInstockType);
        updatedMaterialInstockType.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(updatedMaterialInstockType);

        restMaterialInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInstockTypeToMatchAllProperties(updatedMaterialInstockType);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockType using partial update
        MaterialInstockType partialUpdatedMaterialInstockType = new MaterialInstockType();
        partialUpdatedMaterialInstockType.setId(materialInstockType.getId());

        partialUpdatedMaterialInstockType.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);

        restMaterialInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInstockType, materialInstockType),
            getPersistedMaterialInstockType(materialInstockType)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockType using partial update
        MaterialInstockType partialUpdatedMaterialInstockType = new MaterialInstockType();
        partialUpdatedMaterialInstockType.setId(materialInstockType.getId());

        partialUpdatedMaterialInstockType.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);

        restMaterialInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockType))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockTypeUpdatableFieldsEquals(
            partialUpdatedMaterialInstockType,
            getPersistedMaterialInstockType(partialUpdatedMaterialInstockType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInstockTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockType.setId(longCount.incrementAndGet());

        // Create the MaterialInstockType
        MaterialInstockTypeDTO materialInstockTypeDTO = materialInstockTypeMapper.toDto(materialInstockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialInstockTypeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInstockType() throws Exception {
        // Initialize the database
        insertedMaterialInstockType = materialInstockTypeRepository.saveAndFlush(materialInstockType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInstockType
        restMaterialInstockTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInstockType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInstockTypeRepository.count();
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

    protected MaterialInstockType getPersistedMaterialInstockType(MaterialInstockType materialInstockType) {
        return materialInstockTypeRepository.findById(materialInstockType.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInstockTypeToMatchAllProperties(MaterialInstockType expectedMaterialInstockType) {
        assertMaterialInstockTypeAllPropertiesEquals(
            expectedMaterialInstockType,
            getPersistedMaterialInstockType(expectedMaterialInstockType)
        );
    }

    protected void assertPersistedMaterialInstockTypeToMatchUpdatableProperties(MaterialInstockType expectedMaterialInstockType) {
        assertMaterialInstockTypeAllUpdatablePropertiesEquals(
            expectedMaterialInstockType,
            getPersistedMaterialInstockType(expectedMaterialInstockType)
        );
    }
}
