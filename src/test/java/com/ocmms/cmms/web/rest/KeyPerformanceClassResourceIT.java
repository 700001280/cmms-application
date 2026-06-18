package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.KeyPerformanceClassAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.KeyPerformanceClass;
import com.ocmms.cmms.repository.KeyPerformanceClassRepository;
import com.ocmms.cmms.service.dto.KeyPerformanceClassDTO;
import com.ocmms.cmms.service.mapper.KeyPerformanceClassMapper;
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
 * Integration tests for the {@link KeyPerformanceClassResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class KeyPerformanceClassResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/key-performance-classes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private KeyPerformanceClassRepository keyPerformanceClassRepository;

    @Autowired
    private KeyPerformanceClassMapper keyPerformanceClassMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restKeyPerformanceClassMockMvc;

    private KeyPerformanceClass keyPerformanceClass;

    private KeyPerformanceClass insertedKeyPerformanceClass;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static KeyPerformanceClass createEntity() {
        return new KeyPerformanceClass().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION).memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static KeyPerformanceClass createUpdatedEntity() {
        return new KeyPerformanceClass().code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        keyPerformanceClass = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedKeyPerformanceClass != null) {
            keyPerformanceClassRepository.delete(insertedKeyPerformanceClass);
            insertedKeyPerformanceClass = null;
        }
    }

    @Test
    @Transactional
    void createKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);
        var returnedKeyPerformanceClassDTO = om.readValue(
            restKeyPerformanceClassMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceClassDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            KeyPerformanceClassDTO.class
        );

        // Validate the KeyPerformanceClass in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedKeyPerformanceClass = keyPerformanceClassMapper.toEntity(returnedKeyPerformanceClassDTO);
        assertKeyPerformanceClassUpdatableFieldsEquals(
            returnedKeyPerformanceClass,
            getPersistedKeyPerformanceClass(returnedKeyPerformanceClass)
        );

        insertedKeyPerformanceClass = returnedKeyPerformanceClass;
    }

    @Test
    @Transactional
    void createKeyPerformanceClassWithExistingId() throws Exception {
        // Create the KeyPerformanceClass with an existing ID
        keyPerformanceClass.setId(1L);
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restKeyPerformanceClassMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceClassDTO)))
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceClass.setCode(null);

        // Create the KeyPerformanceClass, which fails.
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        restKeyPerformanceClassMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceClassDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceClass.setDescription(null);

        // Create the KeyPerformanceClass, which fails.
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        restKeyPerformanceClassMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceClassDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClasses() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(keyPerformanceClass.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @Test
    @Transactional
    void getKeyPerformanceClass() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get the keyPerformanceClass
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL_ID, keyPerformanceClass.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(keyPerformanceClass.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getKeyPerformanceClassesByIdFiltering() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        Long id = keyPerformanceClass.getId();

        defaultKeyPerformanceClassFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultKeyPerformanceClassFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultKeyPerformanceClassFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where code equals to
        defaultKeyPerformanceClassFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where code in
        defaultKeyPerformanceClassFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where code is not null
        defaultKeyPerformanceClassFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where code contains
        defaultKeyPerformanceClassFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where code does not contain
        defaultKeyPerformanceClassFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where description equals to
        defaultKeyPerformanceClassFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where description in
        defaultKeyPerformanceClassFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where description is not null
        defaultKeyPerformanceClassFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where description contains
        defaultKeyPerformanceClassFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where description does not contain
        defaultKeyPerformanceClassFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where memo equals to
        defaultKeyPerformanceClassFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where memo in
        defaultKeyPerformanceClassFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where memo is not null
        defaultKeyPerformanceClassFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where memo contains
        defaultKeyPerformanceClassFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceClassesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        // Get all the keyPerformanceClassList where memo does not contain
        defaultKeyPerformanceClassFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    private void defaultKeyPerformanceClassFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultKeyPerformanceClassShouldBeFound(shouldBeFound);
        defaultKeyPerformanceClassShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultKeyPerformanceClassShouldBeFound(String filter) throws Exception {
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(keyPerformanceClass.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultKeyPerformanceClassShouldNotBeFound(String filter) throws Exception {
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restKeyPerformanceClassMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingKeyPerformanceClass() throws Exception {
        // Get the keyPerformanceClass
        restKeyPerformanceClassMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingKeyPerformanceClass() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceClass
        KeyPerformanceClass updatedKeyPerformanceClass = keyPerformanceClassRepository.findById(keyPerformanceClass.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedKeyPerformanceClass are not directly saved in db
        em.detach(updatedKeyPerformanceClass);
        updatedKeyPerformanceClass.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(updatedKeyPerformanceClass);

        restKeyPerformanceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, keyPerformanceClassDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedKeyPerformanceClassToMatchAllProperties(updatedKeyPerformanceClass);
    }

    @Test
    @Transactional
    void putNonExistingKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, keyPerformanceClassDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceClassDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateKeyPerformanceClassWithPatch() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceClass using partial update
        KeyPerformanceClass partialUpdatedKeyPerformanceClass = new KeyPerformanceClass();
        partialUpdatedKeyPerformanceClass.setId(keyPerformanceClass.getId());

        partialUpdatedKeyPerformanceClass.code(UPDATED_CODE);

        restKeyPerformanceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedKeyPerformanceClass.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedKeyPerformanceClass))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceClass in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertKeyPerformanceClassUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedKeyPerformanceClass, keyPerformanceClass),
            getPersistedKeyPerformanceClass(keyPerformanceClass)
        );
    }

    @Test
    @Transactional
    void fullUpdateKeyPerformanceClassWithPatch() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceClass using partial update
        KeyPerformanceClass partialUpdatedKeyPerformanceClass = new KeyPerformanceClass();
        partialUpdatedKeyPerformanceClass.setId(keyPerformanceClass.getId());

        partialUpdatedKeyPerformanceClass.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);

        restKeyPerformanceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedKeyPerformanceClass.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedKeyPerformanceClass))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceClass in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertKeyPerformanceClassUpdatableFieldsEquals(
            partialUpdatedKeyPerformanceClass,
            getPersistedKeyPerformanceClass(partialUpdatedKeyPerformanceClass)
        );
    }

    @Test
    @Transactional
    void patchNonExistingKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, keyPerformanceClassDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamKeyPerformanceClass() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceClass.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceClass
        KeyPerformanceClassDTO keyPerformanceClassDTO = keyPerformanceClassMapper.toDto(keyPerformanceClass);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceClassMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(keyPerformanceClassDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the KeyPerformanceClass in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteKeyPerformanceClass() throws Exception {
        // Initialize the database
        insertedKeyPerformanceClass = keyPerformanceClassRepository.saveAndFlush(keyPerformanceClass);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the keyPerformanceClass
        restKeyPerformanceClassMockMvc
            .perform(delete(ENTITY_API_URL_ID, keyPerformanceClass.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return keyPerformanceClassRepository.count();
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

    protected KeyPerformanceClass getPersistedKeyPerformanceClass(KeyPerformanceClass keyPerformanceClass) {
        return keyPerformanceClassRepository.findById(keyPerformanceClass.getId()).orElseThrow();
    }

    protected void assertPersistedKeyPerformanceClassToMatchAllProperties(KeyPerformanceClass expectedKeyPerformanceClass) {
        assertKeyPerformanceClassAllPropertiesEquals(
            expectedKeyPerformanceClass,
            getPersistedKeyPerformanceClass(expectedKeyPerformanceClass)
        );
    }

    protected void assertPersistedKeyPerformanceClassToMatchUpdatableProperties(KeyPerformanceClass expectedKeyPerformanceClass) {
        assertKeyPerformanceClassAllUpdatablePropertiesEquals(
            expectedKeyPerformanceClass,
            getPersistedKeyPerformanceClass(expectedKeyPerformanceClass)
        );
    }
}
