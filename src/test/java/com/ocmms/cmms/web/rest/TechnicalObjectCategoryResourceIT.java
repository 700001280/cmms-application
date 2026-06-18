package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TechnicalObjectCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TechnicalObjectCategory;
import com.ocmms.cmms.repository.TechnicalObjectCategoryRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectCategoryDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectCategoryMapper;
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
 * Integration tests for the {@link TechnicalObjectCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TechnicalObjectCategoryResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/technical-object-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TechnicalObjectCategoryRepository technicalObjectCategoryRepository;

    @Autowired
    private TechnicalObjectCategoryMapper technicalObjectCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTechnicalObjectCategoryMockMvc;

    private TechnicalObjectCategory technicalObjectCategory;

    private TechnicalObjectCategory insertedTechnicalObjectCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectCategory createEntity() {
        return new TechnicalObjectCategory().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectCategory createUpdatedEntity() {
        return new TechnicalObjectCategory().code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        technicalObjectCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTechnicalObjectCategory != null) {
            technicalObjectCategoryRepository.delete(insertedTechnicalObjectCategory);
            insertedTechnicalObjectCategory = null;
        }
    }

    @Test
    @Transactional
    void createTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);
        var returnedTechnicalObjectCategoryDTO = om.readValue(
            restTechnicalObjectCategoryMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectCategoryDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TechnicalObjectCategoryDTO.class
        );

        // Validate the TechnicalObjectCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTechnicalObjectCategory = technicalObjectCategoryMapper.toEntity(returnedTechnicalObjectCategoryDTO);
        assertTechnicalObjectCategoryUpdatableFieldsEquals(
            returnedTechnicalObjectCategory,
            getPersistedTechnicalObjectCategory(returnedTechnicalObjectCategory)
        );

        insertedTechnicalObjectCategory = returnedTechnicalObjectCategory;
    }

    @Test
    @Transactional
    void createTechnicalObjectCategoryWithExistingId() throws Exception {
        // Create the TechnicalObjectCategory with an existing ID
        technicalObjectCategory.setId(1L);
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTechnicalObjectCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectCategory.setCode(null);

        // Create the TechnicalObjectCategory, which fails.
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        restTechnicalObjectCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectCategory.setDescription(null);

        // Create the TechnicalObjectCategory, which fails.
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        restTechnicalObjectCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectCategoryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategories() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getTechnicalObjectCategory() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get the technicalObjectCategory
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, technicalObjectCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(technicalObjectCategory.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getTechnicalObjectCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        Long id = technicalObjectCategory.getId();

        defaultTechnicalObjectCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTechnicalObjectCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTechnicalObjectCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where code equals to
        defaultTechnicalObjectCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where code in
        defaultTechnicalObjectCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where code is not null
        defaultTechnicalObjectCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where code contains
        defaultTechnicalObjectCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where code does not contain
        defaultTechnicalObjectCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where description equals to
        defaultTechnicalObjectCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where description in
        defaultTechnicalObjectCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where description is not null
        defaultTechnicalObjectCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where description contains
        defaultTechnicalObjectCategoryFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        // Get all the technicalObjectCategoryList where description does not contain
        defaultTechnicalObjectCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    private void defaultTechnicalObjectCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTechnicalObjectCategoryShouldBeFound(shouldBeFound);
        defaultTechnicalObjectCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTechnicalObjectCategoryShouldBeFound(String filter) throws Exception {
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));

        // Check, that the count call also returns 1
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTechnicalObjectCategoryShouldNotBeFound(String filter) throws Exception {
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTechnicalObjectCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTechnicalObjectCategory() throws Exception {
        // Get the technicalObjectCategory
        restTechnicalObjectCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTechnicalObjectCategory() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectCategory
        TechnicalObjectCategory updatedTechnicalObjectCategory = technicalObjectCategoryRepository
            .findById(technicalObjectCategory.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedTechnicalObjectCategory are not directly saved in db
        em.detach(updatedTechnicalObjectCategory);
        updatedTechnicalObjectCategory.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(updatedTechnicalObjectCategory);

        restTechnicalObjectCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTechnicalObjectCategoryToMatchAllProperties(updatedTechnicalObjectCategory);
    }

    @Test
    @Transactional
    void putNonExistingTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTechnicalObjectCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectCategory using partial update
        TechnicalObjectCategory partialUpdatedTechnicalObjectCategory = new TechnicalObjectCategory();
        partialUpdatedTechnicalObjectCategory.setId(technicalObjectCategory.getId());

        partialUpdatedTechnicalObjectCategory.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restTechnicalObjectCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectCategory))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTechnicalObjectCategory, technicalObjectCategory),
            getPersistedTechnicalObjectCategory(technicalObjectCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateTechnicalObjectCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectCategory using partial update
        TechnicalObjectCategory partialUpdatedTechnicalObjectCategory = new TechnicalObjectCategory();
        partialUpdatedTechnicalObjectCategory.setId(technicalObjectCategory.getId());

        partialUpdatedTechnicalObjectCategory.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restTechnicalObjectCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectCategory))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectCategoryUpdatableFieldsEquals(
            partialUpdatedTechnicalObjectCategory,
            getPersistedTechnicalObjectCategory(partialUpdatedTechnicalObjectCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, technicalObjectCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTechnicalObjectCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectCategory.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectCategory
        TechnicalObjectCategoryDTO technicalObjectCategoryDTO = technicalObjectCategoryMapper.toDto(technicalObjectCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(technicalObjectCategoryDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTechnicalObjectCategory() throws Exception {
        // Initialize the database
        insertedTechnicalObjectCategory = technicalObjectCategoryRepository.saveAndFlush(technicalObjectCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the technicalObjectCategory
        restTechnicalObjectCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, technicalObjectCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return technicalObjectCategoryRepository.count();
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

    protected TechnicalObjectCategory getPersistedTechnicalObjectCategory(TechnicalObjectCategory technicalObjectCategory) {
        return technicalObjectCategoryRepository.findById(technicalObjectCategory.getId()).orElseThrow();
    }

    protected void assertPersistedTechnicalObjectCategoryToMatchAllProperties(TechnicalObjectCategory expectedTechnicalObjectCategory) {
        assertTechnicalObjectCategoryAllPropertiesEquals(
            expectedTechnicalObjectCategory,
            getPersistedTechnicalObjectCategory(expectedTechnicalObjectCategory)
        );
    }

    protected void assertPersistedTechnicalObjectCategoryToMatchUpdatableProperties(
        TechnicalObjectCategory expectedTechnicalObjectCategory
    ) {
        assertTechnicalObjectCategoryAllUpdatablePropertiesEquals(
            expectedTechnicalObjectCategory,
            getPersistedTechnicalObjectCategory(expectedTechnicalObjectCategory)
        );
    }
}
