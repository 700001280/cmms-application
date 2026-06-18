package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ObjectDamageAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ObjectDamage;
import com.ocmms.cmms.repository.ObjectDamageRepository;
import com.ocmms.cmms.service.dto.ObjectDamageDTO;
import com.ocmms.cmms.service.mapper.ObjectDamageMapper;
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
 * Integration tests for the {@link ObjectDamageResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ObjectDamageResourceIT {

    private static final String DEFAULT_CODE_GROUP = "AAAAAAAAAA";
    private static final String UPDATED_CODE_GROUP = "BBBBBBBBBB";

    private static final String DEFAULT_CODE_GROUP_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_CODE_GROUP_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_DAMAGE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DAMAGE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DAMAGE_CODE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DAMAGE_CODE_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/object-damages";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ObjectDamageRepository objectDamageRepository;

    @Autowired
    private ObjectDamageMapper objectDamageMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restObjectDamageMockMvc;

    private ObjectDamage objectDamage;

    private ObjectDamage insertedObjectDamage;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectDamage createEntity() {
        return new ObjectDamage()
            .codeGroup(DEFAULT_CODE_GROUP)
            .codeGroupDescription(DEFAULT_CODE_GROUP_DESCRIPTION)
            .damageCode(DEFAULT_DAMAGE_CODE)
            .damageCodeDescription(DEFAULT_DAMAGE_CODE_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectDamage createUpdatedEntity() {
        return new ObjectDamage()
            .codeGroup(UPDATED_CODE_GROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .damageCode(UPDATED_DAMAGE_CODE)
            .damageCodeDescription(UPDATED_DAMAGE_CODE_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        objectDamage = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedObjectDamage != null) {
            objectDamageRepository.delete(insertedObjectDamage);
            insertedObjectDamage = null;
        }
    }

    @Test
    @Transactional
    void createObjectDamage() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);
        var returnedObjectDamageDTO = om.readValue(
            restObjectDamageMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ObjectDamageDTO.class
        );

        // Validate the ObjectDamage in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedObjectDamage = objectDamageMapper.toEntity(returnedObjectDamageDTO);
        assertObjectDamageUpdatableFieldsEquals(returnedObjectDamage, getPersistedObjectDamage(returnedObjectDamage));

        insertedObjectDamage = returnedObjectDamage;
    }

    @Test
    @Transactional
    void createObjectDamageWithExistingId() throws Exception {
        // Create the ObjectDamage with an existing ID
        objectDamage.setId(1L);
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restObjectDamageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeGroupIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectDamage.setCodeGroup(null);

        // Create the ObjectDamage, which fails.
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        restObjectDamageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCodeGroupDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectDamage.setCodeGroupDescription(null);

        // Create the ObjectDamage, which fails.
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        restObjectDamageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDamageCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectDamage.setDamageCode(null);

        // Create the ObjectDamage, which fails.
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        restObjectDamageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDamageCodeDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectDamage.setDamageCodeDescription(null);

        // Create the ObjectDamage, which fails.
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        restObjectDamageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllObjectDamages() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectDamage.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeGroup").value(hasItem(DEFAULT_CODE_GROUP)))
            .andExpect(jsonPath("$.[*].codeGroupDescription").value(hasItem(DEFAULT_CODE_GROUP_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].damageCode").value(hasItem(DEFAULT_DAMAGE_CODE)))
            .andExpect(jsonPath("$.[*].damageCodeDescription").value(hasItem(DEFAULT_DAMAGE_CODE_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getObjectDamage() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get the objectDamage
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL_ID, objectDamage.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(objectDamage.getId().intValue()))
            .andExpect(jsonPath("$.codeGroup").value(DEFAULT_CODE_GROUP))
            .andExpect(jsonPath("$.codeGroupDescription").value(DEFAULT_CODE_GROUP_DESCRIPTION))
            .andExpect(jsonPath("$.damageCode").value(DEFAULT_DAMAGE_CODE))
            .andExpect(jsonPath("$.damageCodeDescription").value(DEFAULT_DAMAGE_CODE_DESCRIPTION));
    }

    @Test
    @Transactional
    void getObjectDamagesByIdFiltering() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        Long id = objectDamage.getId();

        defaultObjectDamageFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultObjectDamageFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultObjectDamageFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroup equals to
        defaultObjectDamageFiltering("codeGroup.equals=" + DEFAULT_CODE_GROUP, "codeGroup.equals=" + UPDATED_CODE_GROUP);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroup in
        defaultObjectDamageFiltering("codeGroup.in=" + DEFAULT_CODE_GROUP + "," + UPDATED_CODE_GROUP, "codeGroup.in=" + UPDATED_CODE_GROUP);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroup is not null
        defaultObjectDamageFiltering("codeGroup.specified=true", "codeGroup.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroup contains
        defaultObjectDamageFiltering("codeGroup.contains=" + DEFAULT_CODE_GROUP, "codeGroup.contains=" + UPDATED_CODE_GROUP);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroup does not contain
        defaultObjectDamageFiltering("codeGroup.doesNotContain=" + UPDATED_CODE_GROUP, "codeGroup.doesNotContain=" + DEFAULT_CODE_GROUP);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroupDescription equals to
        defaultObjectDamageFiltering(
            "codeGroupDescription.equals=" + DEFAULT_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.equals=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroupDescription in
        defaultObjectDamageFiltering(
            "codeGroupDescription.in=" + DEFAULT_CODE_GROUP_DESCRIPTION + "," + UPDATED_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.in=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroupDescription is not null
        defaultObjectDamageFiltering("codeGroupDescription.specified=true", "codeGroupDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroupDescription contains
        defaultObjectDamageFiltering(
            "codeGroupDescription.contains=" + DEFAULT_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.contains=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByCodeGroupDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where codeGroupDescription does not contain
        defaultObjectDamageFiltering(
            "codeGroupDescription.doesNotContain=" + UPDATED_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.doesNotContain=" + DEFAULT_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCode equals to
        defaultObjectDamageFiltering("damageCode.equals=" + DEFAULT_DAMAGE_CODE, "damageCode.equals=" + UPDATED_DAMAGE_CODE);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCode in
        defaultObjectDamageFiltering(
            "damageCode.in=" + DEFAULT_DAMAGE_CODE + "," + UPDATED_DAMAGE_CODE,
            "damageCode.in=" + UPDATED_DAMAGE_CODE
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCode is not null
        defaultObjectDamageFiltering("damageCode.specified=true", "damageCode.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCode contains
        defaultObjectDamageFiltering("damageCode.contains=" + DEFAULT_DAMAGE_CODE, "damageCode.contains=" + UPDATED_DAMAGE_CODE);
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCode does not contain
        defaultObjectDamageFiltering(
            "damageCode.doesNotContain=" + UPDATED_DAMAGE_CODE,
            "damageCode.doesNotContain=" + DEFAULT_DAMAGE_CODE
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCodeDescription equals to
        defaultObjectDamageFiltering(
            "damageCodeDescription.equals=" + DEFAULT_DAMAGE_CODE_DESCRIPTION,
            "damageCodeDescription.equals=" + UPDATED_DAMAGE_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCodeDescription in
        defaultObjectDamageFiltering(
            "damageCodeDescription.in=" + DEFAULT_DAMAGE_CODE_DESCRIPTION + "," + UPDATED_DAMAGE_CODE_DESCRIPTION,
            "damageCodeDescription.in=" + UPDATED_DAMAGE_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCodeDescription is not null
        defaultObjectDamageFiltering("damageCodeDescription.specified=true", "damageCodeDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCodeDescription contains
        defaultObjectDamageFiltering(
            "damageCodeDescription.contains=" + DEFAULT_DAMAGE_CODE_DESCRIPTION,
            "damageCodeDescription.contains=" + UPDATED_DAMAGE_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectDamagesByDamageCodeDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        // Get all the objectDamageList where damageCodeDescription does not contain
        defaultObjectDamageFiltering(
            "damageCodeDescription.doesNotContain=" + UPDATED_DAMAGE_CODE_DESCRIPTION,
            "damageCodeDescription.doesNotContain=" + DEFAULT_DAMAGE_CODE_DESCRIPTION
        );
    }

    private void defaultObjectDamageFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultObjectDamageShouldBeFound(shouldBeFound);
        defaultObjectDamageShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultObjectDamageShouldBeFound(String filter) throws Exception {
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectDamage.getId().intValue())))
            .andExpect(jsonPath("$.[*].codeGroup").value(hasItem(DEFAULT_CODE_GROUP)))
            .andExpect(jsonPath("$.[*].codeGroupDescription").value(hasItem(DEFAULT_CODE_GROUP_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].damageCode").value(hasItem(DEFAULT_DAMAGE_CODE)))
            .andExpect(jsonPath("$.[*].damageCodeDescription").value(hasItem(DEFAULT_DAMAGE_CODE_DESCRIPTION)));

        // Check, that the count call also returns 1
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultObjectDamageShouldNotBeFound(String filter) throws Exception {
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restObjectDamageMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingObjectDamage() throws Exception {
        // Get the objectDamage
        restObjectDamageMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingObjectDamage() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectDamage
        ObjectDamage updatedObjectDamage = objectDamageRepository.findById(objectDamage.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedObjectDamage are not directly saved in db
        em.detach(updatedObjectDamage);
        updatedObjectDamage
            .codeGroup(UPDATED_CODE_GROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .damageCode(UPDATED_DAMAGE_CODE)
            .damageCodeDescription(UPDATED_DAMAGE_CODE_DESCRIPTION);
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(updatedObjectDamage);

        restObjectDamageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectDamageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectDamageDTO))
            )
            .andExpect(status().isOk());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedObjectDamageToMatchAllProperties(updatedObjectDamage);
    }

    @Test
    @Transactional
    void putNonExistingObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectDamageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectDamageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectDamageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateObjectDamageWithPatch() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectDamage using partial update
        ObjectDamage partialUpdatedObjectDamage = new ObjectDamage();
        partialUpdatedObjectDamage.setId(objectDamage.getId());

        restObjectDamageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectDamage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectDamage))
            )
            .andExpect(status().isOk());

        // Validate the ObjectDamage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectDamageUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedObjectDamage, objectDamage),
            getPersistedObjectDamage(objectDamage)
        );
    }

    @Test
    @Transactional
    void fullUpdateObjectDamageWithPatch() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectDamage using partial update
        ObjectDamage partialUpdatedObjectDamage = new ObjectDamage();
        partialUpdatedObjectDamage.setId(objectDamage.getId());

        partialUpdatedObjectDamage
            .codeGroup(UPDATED_CODE_GROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .damageCode(UPDATED_DAMAGE_CODE)
            .damageCodeDescription(UPDATED_DAMAGE_CODE_DESCRIPTION);

        restObjectDamageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectDamage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectDamage))
            )
            .andExpect(status().isOk());

        // Validate the ObjectDamage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectDamageUpdatableFieldsEquals(partialUpdatedObjectDamage, getPersistedObjectDamage(partialUpdatedObjectDamage));
    }

    @Test
    @Transactional
    void patchNonExistingObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, objectDamageDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectDamageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectDamageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamObjectDamage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectDamage.setId(longCount.incrementAndGet());

        // Create the ObjectDamage
        ObjectDamageDTO objectDamageDTO = objectDamageMapper.toDto(objectDamage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectDamageMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(objectDamageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectDamage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteObjectDamage() throws Exception {
        // Initialize the database
        insertedObjectDamage = objectDamageRepository.saveAndFlush(objectDamage);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the objectDamage
        restObjectDamageMockMvc
            .perform(delete(ENTITY_API_URL_ID, objectDamage.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return objectDamageRepository.count();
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

    protected ObjectDamage getPersistedObjectDamage(ObjectDamage objectDamage) {
        return objectDamageRepository.findById(objectDamage.getId()).orElseThrow();
    }

    protected void assertPersistedObjectDamageToMatchAllProperties(ObjectDamage expectedObjectDamage) {
        assertObjectDamageAllPropertiesEquals(expectedObjectDamage, getPersistedObjectDamage(expectedObjectDamage));
    }

    protected void assertPersistedObjectDamageToMatchUpdatableProperties(ObjectDamage expectedObjectDamage) {
        assertObjectDamageAllUpdatablePropertiesEquals(expectedObjectDamage, getPersistedObjectDamage(expectedObjectDamage));
    }
}
