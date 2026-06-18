package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ObjectFailurePartCodeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ObjectFailurePartCode;
import com.ocmms.cmms.repository.ObjectFailurePartCodeRepository;
import com.ocmms.cmms.service.dto.ObjectFailurePartCodeDTO;
import com.ocmms.cmms.service.mapper.ObjectFailurePartCodeMapper;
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
 * Integration tests for the {@link ObjectFailurePartCodeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ObjectFailurePartCodeResourceIT {

    private static final String DEFAULT_CODEGROUP = "AAAAAAAAAA";
    private static final String UPDATED_CODEGROUP = "BBBBBBBBBB";

    private static final String DEFAULT_CODE_GROUP_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_CODE_GROUP_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_PART_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PART_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_PART_CODE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_PART_CODE_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/object-failure-part-codes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ObjectFailurePartCodeRepository objectFailurePartCodeRepository;

    @Autowired
    private ObjectFailurePartCodeMapper objectFailurePartCodeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restObjectFailurePartCodeMockMvc;

    private ObjectFailurePartCode objectFailurePartCode;

    private ObjectFailurePartCode insertedObjectFailurePartCode;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectFailurePartCode createEntity() {
        return new ObjectFailurePartCode()
            .codegroup(DEFAULT_CODEGROUP)
            .codeGroupDescription(DEFAULT_CODE_GROUP_DESCRIPTION)
            .partCode(DEFAULT_PART_CODE)
            .partCodeDescription(DEFAULT_PART_CODE_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObjectFailurePartCode createUpdatedEntity() {
        return new ObjectFailurePartCode()
            .codegroup(UPDATED_CODEGROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .partCode(UPDATED_PART_CODE)
            .partCodeDescription(UPDATED_PART_CODE_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        objectFailurePartCode = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedObjectFailurePartCode != null) {
            objectFailurePartCodeRepository.delete(insertedObjectFailurePartCode);
            insertedObjectFailurePartCode = null;
        }
    }

    @Test
    @Transactional
    void createObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);
        var returnedObjectFailurePartCodeDTO = om.readValue(
            restObjectFailurePartCodeMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ObjectFailurePartCodeDTO.class
        );

        // Validate the ObjectFailurePartCode in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedObjectFailurePartCode = objectFailurePartCodeMapper.toEntity(returnedObjectFailurePartCodeDTO);
        assertObjectFailurePartCodeUpdatableFieldsEquals(
            returnedObjectFailurePartCode,
            getPersistedObjectFailurePartCode(returnedObjectFailurePartCode)
        );

        insertedObjectFailurePartCode = returnedObjectFailurePartCode;
    }

    @Test
    @Transactional
    void createObjectFailurePartCodeWithExistingId() throws Exception {
        // Create the ObjectFailurePartCode with an existing ID
        objectFailurePartCode.setId(1L);
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restObjectFailurePartCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodegroupIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectFailurePartCode.setCodegroup(null);

        // Create the ObjectFailurePartCode, which fails.
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        restObjectFailurePartCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCodeGroupDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectFailurePartCode.setCodeGroupDescription(null);

        // Create the ObjectFailurePartCode, which fails.
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        restObjectFailurePartCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPartCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectFailurePartCode.setPartCode(null);

        // Create the ObjectFailurePartCode, which fails.
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        restObjectFailurePartCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPartCodeDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        objectFailurePartCode.setPartCodeDescription(null);

        // Create the ObjectFailurePartCode, which fails.
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        restObjectFailurePartCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodes() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectFailurePartCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].codegroup").value(hasItem(DEFAULT_CODEGROUP)))
            .andExpect(jsonPath("$.[*].codeGroupDescription").value(hasItem(DEFAULT_CODE_GROUP_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].partCode").value(hasItem(DEFAULT_PART_CODE)))
            .andExpect(jsonPath("$.[*].partCodeDescription").value(hasItem(DEFAULT_PART_CODE_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getObjectFailurePartCode() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get the objectFailurePartCode
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL_ID, objectFailurePartCode.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(objectFailurePartCode.getId().intValue()))
            .andExpect(jsonPath("$.codegroup").value(DEFAULT_CODEGROUP))
            .andExpect(jsonPath("$.codeGroupDescription").value(DEFAULT_CODE_GROUP_DESCRIPTION))
            .andExpect(jsonPath("$.partCode").value(DEFAULT_PART_CODE))
            .andExpect(jsonPath("$.partCodeDescription").value(DEFAULT_PART_CODE_DESCRIPTION));
    }

    @Test
    @Transactional
    void getObjectFailurePartCodesByIdFiltering() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        Long id = objectFailurePartCode.getId();

        defaultObjectFailurePartCodeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultObjectFailurePartCodeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultObjectFailurePartCodeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodegroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codegroup equals to
        defaultObjectFailurePartCodeFiltering("codegroup.equals=" + DEFAULT_CODEGROUP, "codegroup.equals=" + UPDATED_CODEGROUP);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodegroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codegroup in
        defaultObjectFailurePartCodeFiltering(
            "codegroup.in=" + DEFAULT_CODEGROUP + "," + UPDATED_CODEGROUP,
            "codegroup.in=" + UPDATED_CODEGROUP
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodegroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codegroup is not null
        defaultObjectFailurePartCodeFiltering("codegroup.specified=true", "codegroup.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodegroupContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codegroup contains
        defaultObjectFailurePartCodeFiltering("codegroup.contains=" + DEFAULT_CODEGROUP, "codegroup.contains=" + UPDATED_CODEGROUP);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodegroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codegroup does not contain
        defaultObjectFailurePartCodeFiltering(
            "codegroup.doesNotContain=" + UPDATED_CODEGROUP,
            "codegroup.doesNotContain=" + DEFAULT_CODEGROUP
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodeGroupDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codeGroupDescription equals to
        defaultObjectFailurePartCodeFiltering(
            "codeGroupDescription.equals=" + DEFAULT_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.equals=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodeGroupDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codeGroupDescription in
        defaultObjectFailurePartCodeFiltering(
            "codeGroupDescription.in=" + DEFAULT_CODE_GROUP_DESCRIPTION + "," + UPDATED_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.in=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodeGroupDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codeGroupDescription is not null
        defaultObjectFailurePartCodeFiltering("codeGroupDescription.specified=true", "codeGroupDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodeGroupDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codeGroupDescription contains
        defaultObjectFailurePartCodeFiltering(
            "codeGroupDescription.contains=" + DEFAULT_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.contains=" + UPDATED_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByCodeGroupDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where codeGroupDescription does not contain
        defaultObjectFailurePartCodeFiltering(
            "codeGroupDescription.doesNotContain=" + UPDATED_CODE_GROUP_DESCRIPTION,
            "codeGroupDescription.doesNotContain=" + DEFAULT_CODE_GROUP_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCode equals to
        defaultObjectFailurePartCodeFiltering("partCode.equals=" + DEFAULT_PART_CODE, "partCode.equals=" + UPDATED_PART_CODE);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCode in
        defaultObjectFailurePartCodeFiltering(
            "partCode.in=" + DEFAULT_PART_CODE + "," + UPDATED_PART_CODE,
            "partCode.in=" + UPDATED_PART_CODE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCode is not null
        defaultObjectFailurePartCodeFiltering("partCode.specified=true", "partCode.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCode contains
        defaultObjectFailurePartCodeFiltering("partCode.contains=" + DEFAULT_PART_CODE, "partCode.contains=" + UPDATED_PART_CODE);
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCode does not contain
        defaultObjectFailurePartCodeFiltering(
            "partCode.doesNotContain=" + UPDATED_PART_CODE,
            "partCode.doesNotContain=" + DEFAULT_PART_CODE
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCodeDescription equals to
        defaultObjectFailurePartCodeFiltering(
            "partCodeDescription.equals=" + DEFAULT_PART_CODE_DESCRIPTION,
            "partCodeDescription.equals=" + UPDATED_PART_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCodeDescription in
        defaultObjectFailurePartCodeFiltering(
            "partCodeDescription.in=" + DEFAULT_PART_CODE_DESCRIPTION + "," + UPDATED_PART_CODE_DESCRIPTION,
            "partCodeDescription.in=" + UPDATED_PART_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCodeDescription is not null
        defaultObjectFailurePartCodeFiltering("partCodeDescription.specified=true", "partCodeDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCodeDescription contains
        defaultObjectFailurePartCodeFiltering(
            "partCodeDescription.contains=" + DEFAULT_PART_CODE_DESCRIPTION,
            "partCodeDescription.contains=" + UPDATED_PART_CODE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObjectFailurePartCodesByPartCodeDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        // Get all the objectFailurePartCodeList where partCodeDescription does not contain
        defaultObjectFailurePartCodeFiltering(
            "partCodeDescription.doesNotContain=" + UPDATED_PART_CODE_DESCRIPTION,
            "partCodeDescription.doesNotContain=" + DEFAULT_PART_CODE_DESCRIPTION
        );
    }

    private void defaultObjectFailurePartCodeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultObjectFailurePartCodeShouldBeFound(shouldBeFound);
        defaultObjectFailurePartCodeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultObjectFailurePartCodeShouldBeFound(String filter) throws Exception {
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(objectFailurePartCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].codegroup").value(hasItem(DEFAULT_CODEGROUP)))
            .andExpect(jsonPath("$.[*].codeGroupDescription").value(hasItem(DEFAULT_CODE_GROUP_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].partCode").value(hasItem(DEFAULT_PART_CODE)))
            .andExpect(jsonPath("$.[*].partCodeDescription").value(hasItem(DEFAULT_PART_CODE_DESCRIPTION)));

        // Check, that the count call also returns 1
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultObjectFailurePartCodeShouldNotBeFound(String filter) throws Exception {
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restObjectFailurePartCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingObjectFailurePartCode() throws Exception {
        // Get the objectFailurePartCode
        restObjectFailurePartCodeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingObjectFailurePartCode() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailurePartCode
        ObjectFailurePartCode updatedObjectFailurePartCode = objectFailurePartCodeRepository
            .findById(objectFailurePartCode.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedObjectFailurePartCode are not directly saved in db
        em.detach(updatedObjectFailurePartCode);
        updatedObjectFailurePartCode
            .codegroup(UPDATED_CODEGROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .partCode(UPDATED_PART_CODE)
            .partCodeDescription(UPDATED_PART_CODE_DESCRIPTION);
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(updatedObjectFailurePartCode);

        restObjectFailurePartCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectFailurePartCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedObjectFailurePartCodeToMatchAllProperties(updatedObjectFailurePartCode);
    }

    @Test
    @Transactional
    void putNonExistingObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, objectFailurePartCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(objectFailurePartCodeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateObjectFailurePartCodeWithPatch() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailurePartCode using partial update
        ObjectFailurePartCode partialUpdatedObjectFailurePartCode = new ObjectFailurePartCode();
        partialUpdatedObjectFailurePartCode.setId(objectFailurePartCode.getId());

        partialUpdatedObjectFailurePartCode.partCodeDescription(UPDATED_PART_CODE_DESCRIPTION);

        restObjectFailurePartCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectFailurePartCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectFailurePartCode))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailurePartCode in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectFailurePartCodeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedObjectFailurePartCode, objectFailurePartCode),
            getPersistedObjectFailurePartCode(objectFailurePartCode)
        );
    }

    @Test
    @Transactional
    void fullUpdateObjectFailurePartCodeWithPatch() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the objectFailurePartCode using partial update
        ObjectFailurePartCode partialUpdatedObjectFailurePartCode = new ObjectFailurePartCode();
        partialUpdatedObjectFailurePartCode.setId(objectFailurePartCode.getId());

        partialUpdatedObjectFailurePartCode
            .codegroup(UPDATED_CODEGROUP)
            .codeGroupDescription(UPDATED_CODE_GROUP_DESCRIPTION)
            .partCode(UPDATED_PART_CODE)
            .partCodeDescription(UPDATED_PART_CODE_DESCRIPTION);

        restObjectFailurePartCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObjectFailurePartCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObjectFailurePartCode))
            )
            .andExpect(status().isOk());

        // Validate the ObjectFailurePartCode in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObjectFailurePartCodeUpdatableFieldsEquals(
            partialUpdatedObjectFailurePartCode,
            getPersistedObjectFailurePartCode(partialUpdatedObjectFailurePartCode)
        );
    }

    @Test
    @Transactional
    void patchNonExistingObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, objectFailurePartCodeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamObjectFailurePartCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        objectFailurePartCode.setId(longCount.incrementAndGet());

        // Create the ObjectFailurePartCode
        ObjectFailurePartCodeDTO objectFailurePartCodeDTO = objectFailurePartCodeMapper.toDto(objectFailurePartCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObjectFailurePartCodeMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(objectFailurePartCodeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObjectFailurePartCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteObjectFailurePartCode() throws Exception {
        // Initialize the database
        insertedObjectFailurePartCode = objectFailurePartCodeRepository.saveAndFlush(objectFailurePartCode);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the objectFailurePartCode
        restObjectFailurePartCodeMockMvc
            .perform(delete(ENTITY_API_URL_ID, objectFailurePartCode.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return objectFailurePartCodeRepository.count();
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

    protected ObjectFailurePartCode getPersistedObjectFailurePartCode(ObjectFailurePartCode objectFailurePartCode) {
        return objectFailurePartCodeRepository.findById(objectFailurePartCode.getId()).orElseThrow();
    }

    protected void assertPersistedObjectFailurePartCodeToMatchAllProperties(ObjectFailurePartCode expectedObjectFailurePartCode) {
        assertObjectFailurePartCodeAllPropertiesEquals(
            expectedObjectFailurePartCode,
            getPersistedObjectFailurePartCode(expectedObjectFailurePartCode)
        );
    }

    protected void assertPersistedObjectFailurePartCodeToMatchUpdatableProperties(ObjectFailurePartCode expectedObjectFailurePartCode) {
        assertObjectFailurePartCodeAllUpdatablePropertiesEquals(
            expectedObjectFailurePartCode,
            getPersistedObjectFailurePartCode(expectedObjectFailurePartCode)
        );
    }
}
