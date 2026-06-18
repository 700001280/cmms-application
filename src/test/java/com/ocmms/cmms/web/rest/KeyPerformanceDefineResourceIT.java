package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.KeyPerformanceDefineAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.KeyPerformanceDefine;
import com.ocmms.cmms.repository.KeyPerformanceDefineRepository;
import com.ocmms.cmms.service.dto.KeyPerformanceDefineDTO;
import com.ocmms.cmms.service.mapper.KeyPerformanceDefineMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link KeyPerformanceDefineResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class KeyPerformanceDefineResourceIT {

    private static final String DEFAULT_DATA_FROM = "AAAAAAAAAA";
    private static final String UPDATED_DATA_FROM = "BBBBBBBBBB";

    private static final String DEFAULT_DATA_OWNER = "AAAAAAAAAA";
    private static final String UPDATED_DATA_OWNER = "BBBBBBBBBB";

    private static final String DEFAULT_DEFINE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DEFINE_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MONTH_SCORE_DEFINE = "AAAAAAAAAA";
    private static final String UPDATED_MONTH_SCORE_DEFINE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_PERCENT = false;
    private static final Boolean UPDATED_PERCENT = true;

    private static final BigDecimal DEFAULT_PERFORMANCE_WEIGHT = new BigDecimal(1);
    private static final BigDecimal UPDATED_PERFORMANCE_WEIGHT = new BigDecimal(2);
    private static final BigDecimal SMALLER_PERFORMANCE_WEIGHT = new BigDecimal(1 - 1);

    private static final Integer DEFAULT_PERFORMANCE_YEAR = 1;
    private static final Integer UPDATED_PERFORMANCE_YEAR = 2;
    private static final Integer SMALLER_PERFORMANCE_YEAR = 1 - 1;

    private static final Integer DEFAULT_SERIAL_NUMBER = 1;
    private static final Integer UPDATED_SERIAL_NUMBER = 2;
    private static final Integer SMALLER_SERIAL_NUMBER = 1 - 1;

    private static final String DEFAULT_YEAR_TODAY_SCORE_DEFINE = "AAAAAAAAAA";
    private static final String UPDATED_YEAR_TODAY_SCORE_DEFINE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/key-performance-defines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private KeyPerformanceDefineRepository keyPerformanceDefineRepository;

    @Autowired
    private KeyPerformanceDefineMapper keyPerformanceDefineMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restKeyPerformanceDefineMockMvc;

    private KeyPerformanceDefine keyPerformanceDefine;

    private KeyPerformanceDefine insertedKeyPerformanceDefine;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static KeyPerformanceDefine createEntity() {
        return new KeyPerformanceDefine()
            .dataFrom(DEFAULT_DATA_FROM)
            .dataOwner(DEFAULT_DATA_OWNER)
            .defineDescription(DEFAULT_DEFINE_DESCRIPTION)
            .monthScoreDefine(DEFAULT_MONTH_SCORE_DEFINE)
            .percent(DEFAULT_PERCENT)
            .performanceWeight(DEFAULT_PERFORMANCE_WEIGHT)
            .performanceYear(DEFAULT_PERFORMANCE_YEAR)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .yearTodayScoreDefine(DEFAULT_YEAR_TODAY_SCORE_DEFINE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static KeyPerformanceDefine createUpdatedEntity() {
        return new KeyPerformanceDefine()
            .dataFrom(UPDATED_DATA_FROM)
            .dataOwner(UPDATED_DATA_OWNER)
            .defineDescription(UPDATED_DEFINE_DESCRIPTION)
            .monthScoreDefine(UPDATED_MONTH_SCORE_DEFINE)
            .percent(UPDATED_PERCENT)
            .performanceWeight(UPDATED_PERFORMANCE_WEIGHT)
            .performanceYear(UPDATED_PERFORMANCE_YEAR)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .yearTodayScoreDefine(UPDATED_YEAR_TODAY_SCORE_DEFINE);
    }

    @BeforeEach
    void initTest() {
        keyPerformanceDefine = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedKeyPerformanceDefine != null) {
            keyPerformanceDefineRepository.delete(insertedKeyPerformanceDefine);
            insertedKeyPerformanceDefine = null;
        }
    }

    @Test
    @Transactional
    void createKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);
        var returnedKeyPerformanceDefineDTO = om.readValue(
            restKeyPerformanceDefineMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            KeyPerformanceDefineDTO.class
        );

        // Validate the KeyPerformanceDefine in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedKeyPerformanceDefine = keyPerformanceDefineMapper.toEntity(returnedKeyPerformanceDefineDTO);
        assertKeyPerformanceDefineUpdatableFieldsEquals(
            returnedKeyPerformanceDefine,
            getPersistedKeyPerformanceDefine(returnedKeyPerformanceDefine)
        );

        insertedKeyPerformanceDefine = returnedKeyPerformanceDefine;
    }

    @Test
    @Transactional
    void createKeyPerformanceDefineWithExistingId() throws Exception {
        // Create the KeyPerformanceDefine with an existing ID
        keyPerformanceDefine.setId(1L);
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDataFromIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setDataFrom(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDataOwnerIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setDataOwner(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDefineDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setDefineDescription(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMonthScoreDefineIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setMonthScoreDefine(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPerformanceYearIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setPerformanceYear(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkYearTodayScoreDefineIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        keyPerformanceDefine.setYearTodayScoreDefine(null);

        // Create the KeyPerformanceDefine, which fails.
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefines() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(keyPerformanceDefine.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataFrom").value(hasItem(DEFAULT_DATA_FROM)))
            .andExpect(jsonPath("$.[*].dataOwner").value(hasItem(DEFAULT_DATA_OWNER)))
            .andExpect(jsonPath("$.[*].defineDescription").value(hasItem(DEFAULT_DEFINE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].monthScoreDefine").value(hasItem(DEFAULT_MONTH_SCORE_DEFINE)))
            .andExpect(jsonPath("$.[*].percent").value(hasItem(DEFAULT_PERCENT)))
            .andExpect(jsonPath("$.[*].performanceWeight").value(hasItem(sameNumber(DEFAULT_PERFORMANCE_WEIGHT))))
            .andExpect(jsonPath("$.[*].performanceYear").value(hasItem(DEFAULT_PERFORMANCE_YEAR)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].yearTodayScoreDefine").value(hasItem(DEFAULT_YEAR_TODAY_SCORE_DEFINE)));
    }

    @Test
    @Transactional
    void getKeyPerformanceDefine() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get the keyPerformanceDefine
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL_ID, keyPerformanceDefine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(keyPerformanceDefine.getId().intValue()))
            .andExpect(jsonPath("$.dataFrom").value(DEFAULT_DATA_FROM))
            .andExpect(jsonPath("$.dataOwner").value(DEFAULT_DATA_OWNER))
            .andExpect(jsonPath("$.defineDescription").value(DEFAULT_DEFINE_DESCRIPTION))
            .andExpect(jsonPath("$.monthScoreDefine").value(DEFAULT_MONTH_SCORE_DEFINE))
            .andExpect(jsonPath("$.percent").value(DEFAULT_PERCENT))
            .andExpect(jsonPath("$.performanceWeight").value(sameNumber(DEFAULT_PERFORMANCE_WEIGHT)))
            .andExpect(jsonPath("$.performanceYear").value(DEFAULT_PERFORMANCE_YEAR))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.yearTodayScoreDefine").value(DEFAULT_YEAR_TODAY_SCORE_DEFINE));
    }

    @Test
    @Transactional
    void getKeyPerformanceDefinesByIdFiltering() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        Long id = keyPerformanceDefine.getId();

        defaultKeyPerformanceDefineFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultKeyPerformanceDefineFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultKeyPerformanceDefineFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataFromIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataFrom equals to
        defaultKeyPerformanceDefineFiltering("dataFrom.equals=" + DEFAULT_DATA_FROM, "dataFrom.equals=" + UPDATED_DATA_FROM);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataFromIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataFrom in
        defaultKeyPerformanceDefineFiltering(
            "dataFrom.in=" + DEFAULT_DATA_FROM + "," + UPDATED_DATA_FROM,
            "dataFrom.in=" + UPDATED_DATA_FROM
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataFromIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataFrom is not null
        defaultKeyPerformanceDefineFiltering("dataFrom.specified=true", "dataFrom.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataFromContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataFrom contains
        defaultKeyPerformanceDefineFiltering("dataFrom.contains=" + DEFAULT_DATA_FROM, "dataFrom.contains=" + UPDATED_DATA_FROM);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataFromNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataFrom does not contain
        defaultKeyPerformanceDefineFiltering(
            "dataFrom.doesNotContain=" + UPDATED_DATA_FROM,
            "dataFrom.doesNotContain=" + DEFAULT_DATA_FROM
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataOwnerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataOwner equals to
        defaultKeyPerformanceDefineFiltering("dataOwner.equals=" + DEFAULT_DATA_OWNER, "dataOwner.equals=" + UPDATED_DATA_OWNER);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataOwnerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataOwner in
        defaultKeyPerformanceDefineFiltering(
            "dataOwner.in=" + DEFAULT_DATA_OWNER + "," + UPDATED_DATA_OWNER,
            "dataOwner.in=" + UPDATED_DATA_OWNER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataOwnerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataOwner is not null
        defaultKeyPerformanceDefineFiltering("dataOwner.specified=true", "dataOwner.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataOwnerContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataOwner contains
        defaultKeyPerformanceDefineFiltering("dataOwner.contains=" + DEFAULT_DATA_OWNER, "dataOwner.contains=" + UPDATED_DATA_OWNER);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDataOwnerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where dataOwner does not contain
        defaultKeyPerformanceDefineFiltering(
            "dataOwner.doesNotContain=" + UPDATED_DATA_OWNER,
            "dataOwner.doesNotContain=" + DEFAULT_DATA_OWNER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDefineDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where defineDescription equals to
        defaultKeyPerformanceDefineFiltering(
            "defineDescription.equals=" + DEFAULT_DEFINE_DESCRIPTION,
            "defineDescription.equals=" + UPDATED_DEFINE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDefineDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where defineDescription in
        defaultKeyPerformanceDefineFiltering(
            "defineDescription.in=" + DEFAULT_DEFINE_DESCRIPTION + "," + UPDATED_DEFINE_DESCRIPTION,
            "defineDescription.in=" + UPDATED_DEFINE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDefineDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where defineDescription is not null
        defaultKeyPerformanceDefineFiltering("defineDescription.specified=true", "defineDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDefineDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where defineDescription contains
        defaultKeyPerformanceDefineFiltering(
            "defineDescription.contains=" + DEFAULT_DEFINE_DESCRIPTION,
            "defineDescription.contains=" + UPDATED_DEFINE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByDefineDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where defineDescription does not contain
        defaultKeyPerformanceDefineFiltering(
            "defineDescription.doesNotContain=" + UPDATED_DEFINE_DESCRIPTION,
            "defineDescription.doesNotContain=" + DEFAULT_DEFINE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByMonthScoreDefineIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where monthScoreDefine equals to
        defaultKeyPerformanceDefineFiltering(
            "monthScoreDefine.equals=" + DEFAULT_MONTH_SCORE_DEFINE,
            "monthScoreDefine.equals=" + UPDATED_MONTH_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByMonthScoreDefineIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where monthScoreDefine in
        defaultKeyPerformanceDefineFiltering(
            "monthScoreDefine.in=" + DEFAULT_MONTH_SCORE_DEFINE + "," + UPDATED_MONTH_SCORE_DEFINE,
            "monthScoreDefine.in=" + UPDATED_MONTH_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByMonthScoreDefineIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where monthScoreDefine is not null
        defaultKeyPerformanceDefineFiltering("monthScoreDefine.specified=true", "monthScoreDefine.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByMonthScoreDefineContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where monthScoreDefine contains
        defaultKeyPerformanceDefineFiltering(
            "monthScoreDefine.contains=" + DEFAULT_MONTH_SCORE_DEFINE,
            "monthScoreDefine.contains=" + UPDATED_MONTH_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByMonthScoreDefineNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where monthScoreDefine does not contain
        defaultKeyPerformanceDefineFiltering(
            "monthScoreDefine.doesNotContain=" + UPDATED_MONTH_SCORE_DEFINE,
            "monthScoreDefine.doesNotContain=" + DEFAULT_MONTH_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPercentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where percent equals to
        defaultKeyPerformanceDefineFiltering("percent.equals=" + DEFAULT_PERCENT, "percent.equals=" + UPDATED_PERCENT);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPercentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where percent in
        defaultKeyPerformanceDefineFiltering("percent.in=" + DEFAULT_PERCENT + "," + UPDATED_PERCENT, "percent.in=" + UPDATED_PERCENT);
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPercentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where percent is not null
        defaultKeyPerformanceDefineFiltering("percent.specified=true", "percent.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight equals to
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.equals=" + DEFAULT_PERFORMANCE_WEIGHT,
            "performanceWeight.equals=" + UPDATED_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight in
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.in=" + DEFAULT_PERFORMANCE_WEIGHT + "," + UPDATED_PERFORMANCE_WEIGHT,
            "performanceWeight.in=" + UPDATED_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight is not null
        defaultKeyPerformanceDefineFiltering("performanceWeight.specified=true", "performanceWeight.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight is greater than or equal to
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.greaterThanOrEqual=" + DEFAULT_PERFORMANCE_WEIGHT,
            "performanceWeight.greaterThanOrEqual=" + UPDATED_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight is less than or equal to
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.lessThanOrEqual=" + DEFAULT_PERFORMANCE_WEIGHT,
            "performanceWeight.lessThanOrEqual=" + SMALLER_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight is less than
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.lessThan=" + UPDATED_PERFORMANCE_WEIGHT,
            "performanceWeight.lessThan=" + DEFAULT_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceWeightIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceWeight is greater than
        defaultKeyPerformanceDefineFiltering(
            "performanceWeight.greaterThan=" + SMALLER_PERFORMANCE_WEIGHT,
            "performanceWeight.greaterThan=" + DEFAULT_PERFORMANCE_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear equals to
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.equals=" + DEFAULT_PERFORMANCE_YEAR,
            "performanceYear.equals=" + UPDATED_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear in
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.in=" + DEFAULT_PERFORMANCE_YEAR + "," + UPDATED_PERFORMANCE_YEAR,
            "performanceYear.in=" + UPDATED_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear is not null
        defaultKeyPerformanceDefineFiltering("performanceYear.specified=true", "performanceYear.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear is greater than or equal to
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.greaterThanOrEqual=" + DEFAULT_PERFORMANCE_YEAR,
            "performanceYear.greaterThanOrEqual=" + UPDATED_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear is less than or equal to
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.lessThanOrEqual=" + DEFAULT_PERFORMANCE_YEAR,
            "performanceYear.lessThanOrEqual=" + SMALLER_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear is less than
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.lessThan=" + UPDATED_PERFORMANCE_YEAR,
            "performanceYear.lessThan=" + DEFAULT_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByPerformanceYearIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where performanceYear is greater than
        defaultKeyPerformanceDefineFiltering(
            "performanceYear.greaterThan=" + SMALLER_PERFORMANCE_YEAR,
            "performanceYear.greaterThan=" + DEFAULT_PERFORMANCE_YEAR
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber equals to
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.equals=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.equals=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber in
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber is not null
        defaultKeyPerformanceDefineFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber is greater than or equal to
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.greaterThanOrEqual=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.greaterThanOrEqual=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber is less than or equal to
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.lessThanOrEqual=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.lessThanOrEqual=" + SMALLER_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber is less than
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.lessThan=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.lessThan=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesBySerialNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where serialNumber is greater than
        defaultKeyPerformanceDefineFiltering(
            "serialNumber.greaterThan=" + SMALLER_SERIAL_NUMBER,
            "serialNumber.greaterThan=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByYearTodayScoreDefineIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where yearTodayScoreDefine equals to
        defaultKeyPerformanceDefineFiltering(
            "yearTodayScoreDefine.equals=" + DEFAULT_YEAR_TODAY_SCORE_DEFINE,
            "yearTodayScoreDefine.equals=" + UPDATED_YEAR_TODAY_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByYearTodayScoreDefineIsInShouldWork() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where yearTodayScoreDefine in
        defaultKeyPerformanceDefineFiltering(
            "yearTodayScoreDefine.in=" + DEFAULT_YEAR_TODAY_SCORE_DEFINE + "," + UPDATED_YEAR_TODAY_SCORE_DEFINE,
            "yearTodayScoreDefine.in=" + UPDATED_YEAR_TODAY_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByYearTodayScoreDefineIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where yearTodayScoreDefine is not null
        defaultKeyPerformanceDefineFiltering("yearTodayScoreDefine.specified=true", "yearTodayScoreDefine.specified=false");
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByYearTodayScoreDefineContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where yearTodayScoreDefine contains
        defaultKeyPerformanceDefineFiltering(
            "yearTodayScoreDefine.contains=" + DEFAULT_YEAR_TODAY_SCORE_DEFINE,
            "yearTodayScoreDefine.contains=" + UPDATED_YEAR_TODAY_SCORE_DEFINE
        );
    }

    @Test
    @Transactional
    void getAllKeyPerformanceDefinesByYearTodayScoreDefineNotContainsSomething() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        // Get all the keyPerformanceDefineList where yearTodayScoreDefine does not contain
        defaultKeyPerformanceDefineFiltering(
            "yearTodayScoreDefine.doesNotContain=" + UPDATED_YEAR_TODAY_SCORE_DEFINE,
            "yearTodayScoreDefine.doesNotContain=" + DEFAULT_YEAR_TODAY_SCORE_DEFINE
        );
    }

    private void defaultKeyPerformanceDefineFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultKeyPerformanceDefineShouldBeFound(shouldBeFound);
        defaultKeyPerformanceDefineShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultKeyPerformanceDefineShouldBeFound(String filter) throws Exception {
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(keyPerformanceDefine.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataFrom").value(hasItem(DEFAULT_DATA_FROM)))
            .andExpect(jsonPath("$.[*].dataOwner").value(hasItem(DEFAULT_DATA_OWNER)))
            .andExpect(jsonPath("$.[*].defineDescription").value(hasItem(DEFAULT_DEFINE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].monthScoreDefine").value(hasItem(DEFAULT_MONTH_SCORE_DEFINE)))
            .andExpect(jsonPath("$.[*].percent").value(hasItem(DEFAULT_PERCENT)))
            .andExpect(jsonPath("$.[*].performanceWeight").value(hasItem(sameNumber(DEFAULT_PERFORMANCE_WEIGHT))))
            .andExpect(jsonPath("$.[*].performanceYear").value(hasItem(DEFAULT_PERFORMANCE_YEAR)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].yearTodayScoreDefine").value(hasItem(DEFAULT_YEAR_TODAY_SCORE_DEFINE)));

        // Check, that the count call also returns 1
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultKeyPerformanceDefineShouldNotBeFound(String filter) throws Exception {
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restKeyPerformanceDefineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingKeyPerformanceDefine() throws Exception {
        // Get the keyPerformanceDefine
        restKeyPerformanceDefineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingKeyPerformanceDefine() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceDefine
        KeyPerformanceDefine updatedKeyPerformanceDefine = keyPerformanceDefineRepository
            .findById(keyPerformanceDefine.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedKeyPerformanceDefine are not directly saved in db
        em.detach(updatedKeyPerformanceDefine);
        updatedKeyPerformanceDefine
            .dataFrom(UPDATED_DATA_FROM)
            .dataOwner(UPDATED_DATA_OWNER)
            .defineDescription(UPDATED_DEFINE_DESCRIPTION)
            .monthScoreDefine(UPDATED_MONTH_SCORE_DEFINE)
            .percent(UPDATED_PERCENT)
            .performanceWeight(UPDATED_PERFORMANCE_WEIGHT)
            .performanceYear(UPDATED_PERFORMANCE_YEAR)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .yearTodayScoreDefine(UPDATED_YEAR_TODAY_SCORE_DEFINE);
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(updatedKeyPerformanceDefine);

        restKeyPerformanceDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, keyPerformanceDefineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedKeyPerformanceDefineToMatchAllProperties(updatedKeyPerformanceDefine);
    }

    @Test
    @Transactional
    void putNonExistingKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, keyPerformanceDefineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(keyPerformanceDefineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateKeyPerformanceDefineWithPatch() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceDefine using partial update
        KeyPerformanceDefine partialUpdatedKeyPerformanceDefine = new KeyPerformanceDefine();
        partialUpdatedKeyPerformanceDefine.setId(keyPerformanceDefine.getId());

        partialUpdatedKeyPerformanceDefine
            .dataFrom(UPDATED_DATA_FROM)
            .dataOwner(UPDATED_DATA_OWNER)
            .percent(UPDATED_PERCENT)
            .performanceWeight(UPDATED_PERFORMANCE_WEIGHT)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .yearTodayScoreDefine(UPDATED_YEAR_TODAY_SCORE_DEFINE);

        restKeyPerformanceDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedKeyPerformanceDefine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedKeyPerformanceDefine))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceDefine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertKeyPerformanceDefineUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedKeyPerformanceDefine, keyPerformanceDefine),
            getPersistedKeyPerformanceDefine(keyPerformanceDefine)
        );
    }

    @Test
    @Transactional
    void fullUpdateKeyPerformanceDefineWithPatch() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the keyPerformanceDefine using partial update
        KeyPerformanceDefine partialUpdatedKeyPerformanceDefine = new KeyPerformanceDefine();
        partialUpdatedKeyPerformanceDefine.setId(keyPerformanceDefine.getId());

        partialUpdatedKeyPerformanceDefine
            .dataFrom(UPDATED_DATA_FROM)
            .dataOwner(UPDATED_DATA_OWNER)
            .defineDescription(UPDATED_DEFINE_DESCRIPTION)
            .monthScoreDefine(UPDATED_MONTH_SCORE_DEFINE)
            .percent(UPDATED_PERCENT)
            .performanceWeight(UPDATED_PERFORMANCE_WEIGHT)
            .performanceYear(UPDATED_PERFORMANCE_YEAR)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .yearTodayScoreDefine(UPDATED_YEAR_TODAY_SCORE_DEFINE);

        restKeyPerformanceDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedKeyPerformanceDefine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedKeyPerformanceDefine))
            )
            .andExpect(status().isOk());

        // Validate the KeyPerformanceDefine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertKeyPerformanceDefineUpdatableFieldsEquals(
            partialUpdatedKeyPerformanceDefine,
            getPersistedKeyPerformanceDefine(partialUpdatedKeyPerformanceDefine)
        );
    }

    @Test
    @Transactional
    void patchNonExistingKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, keyPerformanceDefineDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamKeyPerformanceDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        keyPerformanceDefine.setId(longCount.incrementAndGet());

        // Create the KeyPerformanceDefine
        KeyPerformanceDefineDTO keyPerformanceDefineDTO = keyPerformanceDefineMapper.toDto(keyPerformanceDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restKeyPerformanceDefineMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(keyPerformanceDefineDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the KeyPerformanceDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteKeyPerformanceDefine() throws Exception {
        // Initialize the database
        insertedKeyPerformanceDefine = keyPerformanceDefineRepository.saveAndFlush(keyPerformanceDefine);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the keyPerformanceDefine
        restKeyPerformanceDefineMockMvc
            .perform(delete(ENTITY_API_URL_ID, keyPerformanceDefine.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return keyPerformanceDefineRepository.count();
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

    protected KeyPerformanceDefine getPersistedKeyPerformanceDefine(KeyPerformanceDefine keyPerformanceDefine) {
        return keyPerformanceDefineRepository.findById(keyPerformanceDefine.getId()).orElseThrow();
    }

    protected void assertPersistedKeyPerformanceDefineToMatchAllProperties(KeyPerformanceDefine expectedKeyPerformanceDefine) {
        assertKeyPerformanceDefineAllPropertiesEquals(
            expectedKeyPerformanceDefine,
            getPersistedKeyPerformanceDefine(expectedKeyPerformanceDefine)
        );
    }

    protected void assertPersistedKeyPerformanceDefineToMatchUpdatableProperties(KeyPerformanceDefine expectedKeyPerformanceDefine) {
        assertKeyPerformanceDefineAllUpdatablePropertiesEquals(
            expectedKeyPerformanceDefine,
            getPersistedKeyPerformanceDefine(expectedKeyPerformanceDefine)
        );
    }
}
