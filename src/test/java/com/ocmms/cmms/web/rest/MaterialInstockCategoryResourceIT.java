package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInstockCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInstockCategory;
import com.ocmms.cmms.repository.MaterialInstockCategoryRepository;
import com.ocmms.cmms.service.dto.MaterialInstockCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockCategoryMapper;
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
 * Integration tests for the {@link MaterialInstockCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialInstockCategoryResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-instock-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInstockCategoryRepository materialInstockCategoryRepository;

    @Autowired
    private MaterialInstockCategoryMapper materialInstockCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInstockCategoryMockMvc;

    private MaterialInstockCategory materialInstockCategory;

    private MaterialInstockCategory insertedMaterialInstockCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockCategory createEntity() {
        return new MaterialInstockCategory().description(DEFAULT_DESCRIPTION).type(DEFAULT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockCategory createUpdatedEntity() {
        return new MaterialInstockCategory().description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
    }

    @BeforeEach
    void initTest() {
        materialInstockCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInstockCategory != null) {
            materialInstockCategoryRepository.delete(insertedMaterialInstockCategory);
            insertedMaterialInstockCategory = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);
        var returnedMaterialInstockCategoryDTO = om.readValue(
            restMaterialInstockCategoryMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockCategoryDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInstockCategoryDTO.class
        );

        // Validate the MaterialInstockCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInstockCategory = materialInstockCategoryMapper.toEntity(returnedMaterialInstockCategoryDTO);
        assertMaterialInstockCategoryUpdatableFieldsEquals(
            returnedMaterialInstockCategory,
            getPersistedMaterialInstockCategory(returnedMaterialInstockCategory)
        );

        insertedMaterialInstockCategory = returnedMaterialInstockCategory;
    }

    @Test
    @Transactional
    void createMaterialInstockCategoryWithExistingId() throws Exception {
        // Create the MaterialInstockCategory with an existing ID
        materialInstockCategory.setId(1L);
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInstockCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInstockCategory.setDescription(null);

        // Create the MaterialInstockCategory, which fails.
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        restMaterialInstockCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialInstockCategory.setType(null);

        // Create the MaterialInstockCategory, which fails.
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        restMaterialInstockCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategories() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));
    }

    @Test
    @Transactional
    void getMaterialInstockCategory() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get the materialInstockCategory
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInstockCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInstockCategory.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE));
    }

    @Test
    @Transactional
    void getMaterialInstockCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        Long id = materialInstockCategory.getId();

        defaultMaterialInstockCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInstockCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInstockCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where description equals to
        defaultMaterialInstockCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where description in
        defaultMaterialInstockCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where description is not null
        defaultMaterialInstockCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where description contains
        defaultMaterialInstockCategoryFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where description does not contain
        defaultMaterialInstockCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where type equals to
        defaultMaterialInstockCategoryFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where type in
        defaultMaterialInstockCategoryFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where type is not null
        defaultMaterialInstockCategoryFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where type contains
        defaultMaterialInstockCategoryFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllMaterialInstockCategoriesByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        // Get all the materialInstockCategoryList where type does not contain
        defaultMaterialInstockCategoryFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    private void defaultMaterialInstockCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInstockCategoryShouldBeFound(shouldBeFound);
        defaultMaterialInstockCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInstockCategoryShouldBeFound(String filter) throws Exception {
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)));

        // Check, that the count call also returns 1
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInstockCategoryShouldNotBeFound(String filter) throws Exception {
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInstockCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInstockCategory() throws Exception {
        // Get the materialInstockCategory
        restMaterialInstockCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInstockCategory() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockCategory
        MaterialInstockCategory updatedMaterialInstockCategory = materialInstockCategoryRepository
            .findById(materialInstockCategory.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInstockCategory are not directly saved in db
        em.detach(updatedMaterialInstockCategory);
        updatedMaterialInstockCategory.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(updatedMaterialInstockCategory);

        restMaterialInstockCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInstockCategoryToMatchAllProperties(updatedMaterialInstockCategory);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInstockCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockCategory using partial update
        MaterialInstockCategory partialUpdatedMaterialInstockCategory = new MaterialInstockCategory();
        partialUpdatedMaterialInstockCategory.setId(materialInstockCategory.getId());

        partialUpdatedMaterialInstockCategory.description(UPDATED_DESCRIPTION);

        restMaterialInstockCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInstockCategory, materialInstockCategory),
            getPersistedMaterialInstockCategory(materialInstockCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInstockCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockCategory using partial update
        MaterialInstockCategory partialUpdatedMaterialInstockCategory = new MaterialInstockCategory();
        partialUpdatedMaterialInstockCategory.setId(materialInstockCategory.getId());

        partialUpdatedMaterialInstockCategory.description(UPDATED_DESCRIPTION).type(UPDATED_TYPE);

        restMaterialInstockCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockCategory))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockCategoryUpdatableFieldsEquals(
            partialUpdatedMaterialInstockCategory,
            getPersistedMaterialInstockCategory(partialUpdatedMaterialInstockCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInstockCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInstockCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockCategory.setId(longCount.incrementAndGet());

        // Create the MaterialInstockCategory
        MaterialInstockCategoryDTO materialInstockCategoryDTO = materialInstockCategoryMapper.toDto(materialInstockCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialInstockCategoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInstockCategory() throws Exception {
        // Initialize the database
        insertedMaterialInstockCategory = materialInstockCategoryRepository.saveAndFlush(materialInstockCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInstockCategory
        restMaterialInstockCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInstockCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInstockCategoryRepository.count();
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

    protected MaterialInstockCategory getPersistedMaterialInstockCategory(MaterialInstockCategory materialInstockCategory) {
        return materialInstockCategoryRepository.findById(materialInstockCategory.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInstockCategoryToMatchAllProperties(MaterialInstockCategory expectedMaterialInstockCategory) {
        assertMaterialInstockCategoryAllPropertiesEquals(
            expectedMaterialInstockCategory,
            getPersistedMaterialInstockCategory(expectedMaterialInstockCategory)
        );
    }

    protected void assertPersistedMaterialInstockCategoryToMatchUpdatableProperties(
        MaterialInstockCategory expectedMaterialInstockCategory
    ) {
        assertMaterialInstockCategoryAllUpdatablePropertiesEquals(
            expectedMaterialInstockCategory,
            getPersistedMaterialInstockCategory(expectedMaterialInstockCategory)
        );
    }
}
