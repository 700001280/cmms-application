package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.repository.MaterialCategoryRepository;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialCategoryMapper;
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
 * Integration tests for the {@link MaterialCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialCategoryResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialCategoryRepository materialCategoryRepository;

    @Autowired
    private MaterialCategoryMapper materialCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialCategoryMockMvc;

    private MaterialCategory materialCategory;

    private MaterialCategory insertedMaterialCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialCategory createEntity() {
        return new MaterialCategory().description(DEFAULT_DESCRIPTION).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialCategory createUpdatedEntity() {
        return new MaterialCategory().description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        materialCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialCategory != null) {
            materialCategoryRepository.delete(insertedMaterialCategory);
            insertedMaterialCategory = null;
        }
    }

    @Test
    @Transactional
    void createMaterialCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);
        var returnedMaterialCategoryDTO = om.readValue(
            restMaterialCategoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialCategoryDTO.class
        );

        // Validate the MaterialCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialCategory = materialCategoryMapper.toEntity(returnedMaterialCategoryDTO);
        assertMaterialCategoryUpdatableFieldsEquals(returnedMaterialCategory, getPersistedMaterialCategory(returnedMaterialCategory));

        insertedMaterialCategory = returnedMaterialCategory;
    }

    @Test
    @Transactional
    void createMaterialCategoryWithExistingId() throws Exception {
        // Create the MaterialCategory with an existing ID
        materialCategory.setId(1L);
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialCategory.setDescription(null);

        // Create the MaterialCategory, which fails.
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        restMaterialCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialCategory.setType(null);

        // Create the MaterialCategory, which fails.
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        restMaterialCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialCategories() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get the materialCategory
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, materialCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialCategory.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getMaterialCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        Long id = materialCategory.getId();

        defaultMaterialCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description equals to
        defaultMaterialCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description in
        defaultMaterialCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description is not null
        defaultMaterialCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description contains
        defaultMaterialCategoryFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where description does not contain
        defaultMaterialCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where type equals to
        defaultMaterialCategoryFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where type in
        defaultMaterialCategoryFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where type is not null
        defaultMaterialCategoryFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where type contains
        defaultMaterialCategoryFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialCategoriesByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        // Get all the materialCategoryList where type does not contain
        defaultMaterialCategoryFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultMaterialCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialCategoryShouldBeFound(shouldBeFound);
        defaultMaterialCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialCategoryShouldBeFound(String filter) throws Exception {
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialCategoryShouldNotBeFound(String filter) throws Exception {
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialCategory() throws Exception {
        // Get the materialCategory
        restMaterialCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory
        MaterialCategory updatedMaterialCategory = materialCategoryRepository.findById(materialCategory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialCategory are not directly saved in db
        em.detach(updatedMaterialCategory);
        updatedMaterialCategory.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(updatedMaterialCategory);

        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialCategoryToMatchAllProperties(updatedMaterialCategory);
    }

    @Test
    @Transactional
    void putNonExistingMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory using partial update
        MaterialCategory partialUpdatedMaterialCategory = new MaterialCategory();
        partialUpdatedMaterialCategory.setId(materialCategory.getId());

        partialUpdatedMaterialCategory.type(UPDATED_TYPE);

        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialCategory, materialCategory),
            getPersistedMaterialCategory(materialCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialCategory using partial update
        MaterialCategory partialUpdatedMaterialCategory = new MaterialCategory();
        partialUpdatedMaterialCategory.setId(materialCategory.getId());

        partialUpdatedMaterialCategory.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);

        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialCategoryUpdatableFieldsEquals(
            partialUpdatedMaterialCategory,
            getPersistedMaterialCategory(partialUpdatedMaterialCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialCategory.setId(longCount.incrementAndGet());

        // Create the MaterialCategory
        MaterialCategoryDTO materialCategoryDTO = materialCategoryMapper.toDto(materialCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialCategoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialCategory() throws Exception {
        // Initialize the database
        insertedMaterialCategory = materialCategoryRepository.saveAndFlush(materialCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialCategory
        restMaterialCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialCategoryRepository.count();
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

    protected MaterialCategory getPersistedMaterialCategory(MaterialCategory materialCategory) {
        return materialCategoryRepository.findById(materialCategory.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialCategoryToMatchAllProperties(MaterialCategory expectedMaterialCategory) {
        assertMaterialCategoryAllPropertiesEquals(expectedMaterialCategory, getPersistedMaterialCategory(expectedMaterialCategory));
    }

    protected void assertPersistedMaterialCategoryToMatchUpdatableProperties(MaterialCategory expectedMaterialCategory) {
        assertMaterialCategoryAllUpdatablePropertiesEquals(
            expectedMaterialCategory,
            getPersistedMaterialCategory(expectedMaterialCategory)
        );
    }
}
