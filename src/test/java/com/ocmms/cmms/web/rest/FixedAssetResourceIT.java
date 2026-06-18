package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.FixedAssetAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.repository.FixedAssetRepository;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.mapper.FixedAssetMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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
 * Integration tests for the {@link FixedAssetResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class FixedAssetResourceIT {

    private static final Instant DEFAULT_ACQUIRED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ACQUIRED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ASSET_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ASSET_CODE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CAPITALIZED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CAPITALIZED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final BigDecimal DEFAULT_CAPITALIZED_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_CAPITALIZED_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_CAPITALIZED_VALUE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_DEPRECIATION_RATE = new BigDecimal(1);
    private static final BigDecimal UPDATED_DEPRECIATION_RATE = new BigDecimal(2);
    private static final BigDecimal SMALLER_DEPRECIATION_RATE = new BigDecimal(1 - 1);

    private static final Instant DEFAULT_DEPRECIATION_START_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DEPRECIATION_START_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final BigDecimal DEFAULT_DEPRECIATION_YEAR = new BigDecimal(1);
    private static final BigDecimal UPDATED_DEPRECIATION_YEAR = new BigDecimal(2);
    private static final BigDecimal SMALLER_DEPRECIATION_YEAR = new BigDecimal(1 - 1);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Instant DEFAULT_DISPOSED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DISPOSED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_LOCAL_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_LOCAL_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_PROJECT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_PROJECT_NUMBER = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/fixed-assets";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FixedAssetRepository fixedAssetRepository;

    @Autowired
    private FixedAssetMapper fixedAssetMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFixedAssetMockMvc;

    private FixedAsset fixedAsset;

    private FixedAsset insertedFixedAsset;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAsset createEntity() {
        return new FixedAsset()
            .acquiredDate(DEFAULT_ACQUIRED_DATE)
            .assetCode(DEFAULT_ASSET_CODE)
            .capitalizedDate(DEFAULT_CAPITALIZED_DATE)
            .capitalizedValue(DEFAULT_CAPITALIZED_VALUE)
            .depreciationRate(DEFAULT_DEPRECIATION_RATE)
            .depreciationStartDate(DEFAULT_DEPRECIATION_START_DATE)
            .depreciationYear(DEFAULT_DEPRECIATION_YEAR)
            .description(DEFAULT_DESCRIPTION)
            .disposedDate(DEFAULT_DISPOSED_DATE)
            .localDescription(DEFAULT_LOCAL_DESCRIPTION)
            .memo(DEFAULT_MEMO)
            .projectNumber(DEFAULT_PROJECT_NUMBER);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FixedAsset createUpdatedEntity() {
        return new FixedAsset()
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .assetCode(UPDATED_ASSET_CODE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationRate(UPDATED_DEPRECIATION_RATE)
            .depreciationStartDate(UPDATED_DEPRECIATION_START_DATE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .description(UPDATED_DESCRIPTION)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .projectNumber(UPDATED_PROJECT_NUMBER);
    }

    @BeforeEach
    void initTest() {
        fixedAsset = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFixedAsset != null) {
            fixedAssetRepository.delete(insertedFixedAsset);
            insertedFixedAsset = null;
        }
    }

    @Test
    @Transactional
    void createFixedAsset() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);
        var returnedFixedAssetDTO = om.readValue(
            restFixedAssetMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FixedAssetDTO.class
        );

        // Validate the FixedAsset in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFixedAsset = fixedAssetMapper.toEntity(returnedFixedAssetDTO);
        assertFixedAssetUpdatableFieldsEquals(returnedFixedAsset, getPersistedFixedAsset(returnedFixedAsset));

        insertedFixedAsset = returnedFixedAsset;
    }

    @Test
    @Transactional
    void createFixedAssetWithExistingId() throws Exception {
        // Create the FixedAsset with an existing ID
        fixedAsset.setId(1L);
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFixedAssetMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        fixedAsset.setDescription(null);

        // Create the FixedAsset, which fails.
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        restFixedAssetMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFixedAssets() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAsset.getId().intValue())))
            .andExpect(jsonPath("$.[*].acquiredDate").value(hasItem(DEFAULT_ACQUIRED_DATE.toString())))
            .andExpect(jsonPath("$.[*].assetCode").value(hasItem(DEFAULT_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].capitalizedDate").value(hasItem(DEFAULT_CAPITALIZED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedValue").value(hasItem(sameNumber(DEFAULT_CAPITALIZED_VALUE))))
            .andExpect(jsonPath("$.[*].depreciationRate").value(hasItem(sameNumber(DEFAULT_DEPRECIATION_RATE))))
            .andExpect(jsonPath("$.[*].depreciationStartDate").value(hasItem(DEFAULT_DEPRECIATION_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].depreciationYear").value(hasItem(sameNumber(DEFAULT_DEPRECIATION_YEAR))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].localDescription").value(hasItem(DEFAULT_LOCAL_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].projectNumber").value(hasItem(DEFAULT_PROJECT_NUMBER)));
    }

    @Test
    @Transactional
    void getFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get the fixedAsset
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL_ID, fixedAsset.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(fixedAsset.getId().intValue()))
            .andExpect(jsonPath("$.acquiredDate").value(DEFAULT_ACQUIRED_DATE.toString()))
            .andExpect(jsonPath("$.assetCode").value(DEFAULT_ASSET_CODE))
            .andExpect(jsonPath("$.capitalizedDate").value(DEFAULT_CAPITALIZED_DATE.toString()))
            .andExpect(jsonPath("$.capitalizedValue").value(sameNumber(DEFAULT_CAPITALIZED_VALUE)))
            .andExpect(jsonPath("$.depreciationRate").value(sameNumber(DEFAULT_DEPRECIATION_RATE)))
            .andExpect(jsonPath("$.depreciationStartDate").value(DEFAULT_DEPRECIATION_START_DATE.toString()))
            .andExpect(jsonPath("$.depreciationYear").value(sameNumber(DEFAULT_DEPRECIATION_YEAR)))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.disposedDate").value(DEFAULT_DISPOSED_DATE.toString()))
            .andExpect(jsonPath("$.localDescription").value(DEFAULT_LOCAL_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.projectNumber").value(DEFAULT_PROJECT_NUMBER));
    }

    @Test
    @Transactional
    void getFixedAssetsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        Long id = fixedAsset.getId();

        defaultFixedAssetFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFixedAssetFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFixedAssetFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate equals to
        defaultFixedAssetFiltering("acquiredDate.equals=" + DEFAULT_ACQUIRED_DATE, "acquiredDate.equals=" + UPDATED_ACQUIRED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate in
        defaultFixedAssetFiltering(
            "acquiredDate.in=" + DEFAULT_ACQUIRED_DATE + "," + UPDATED_ACQUIRED_DATE,
            "acquiredDate.in=" + UPDATED_ACQUIRED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAcquiredDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where acquiredDate is not null
        defaultFixedAssetFiltering("acquiredDate.specified=true", "acquiredDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode equals to
        defaultFixedAssetFiltering("assetCode.equals=" + DEFAULT_ASSET_CODE, "assetCode.equals=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode in
        defaultFixedAssetFiltering("assetCode.in=" + DEFAULT_ASSET_CODE + "," + UPDATED_ASSET_CODE, "assetCode.in=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode is not null
        defaultFixedAssetFiltering("assetCode.specified=true", "assetCode.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode contains
        defaultFixedAssetFiltering("assetCode.contains=" + DEFAULT_ASSET_CODE, "assetCode.contains=" + UPDATED_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByAssetCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where assetCode does not contain
        defaultFixedAssetFiltering("assetCode.doesNotContain=" + UPDATED_ASSET_CODE, "assetCode.doesNotContain=" + DEFAULT_ASSET_CODE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate equals to
        defaultFixedAssetFiltering(
            "capitalizedDate.equals=" + DEFAULT_CAPITALIZED_DATE,
            "capitalizedDate.equals=" + UPDATED_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate in
        defaultFixedAssetFiltering(
            "capitalizedDate.in=" + DEFAULT_CAPITALIZED_DATE + "," + UPDATED_CAPITALIZED_DATE,
            "capitalizedDate.in=" + UPDATED_CAPITALIZED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedDate is not null
        defaultFixedAssetFiltering("capitalizedDate.specified=true", "capitalizedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue equals to
        defaultFixedAssetFiltering(
            "capitalizedValue.equals=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.equals=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue in
        defaultFixedAssetFiltering(
            "capitalizedValue.in=" + DEFAULT_CAPITALIZED_VALUE + "," + UPDATED_CAPITALIZED_VALUE,
            "capitalizedValue.in=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is not null
        defaultFixedAssetFiltering("capitalizedValue.specified=true", "capitalizedValue.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is greater than or equal to
        defaultFixedAssetFiltering(
            "capitalizedValue.greaterThanOrEqual=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.greaterThanOrEqual=" + UPDATED_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is less than or equal to
        defaultFixedAssetFiltering(
            "capitalizedValue.lessThanOrEqual=" + DEFAULT_CAPITALIZED_VALUE,
            "capitalizedValue.lessThanOrEqual=" + SMALLER_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is less than
        defaultFixedAssetFiltering(
            "capitalizedValue.lessThan=" + UPDATED_CAPITALIZED_VALUE,
            "capitalizedValue.lessThan=" + DEFAULT_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByCapitalizedValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where capitalizedValue is greater than
        defaultFixedAssetFiltering(
            "capitalizedValue.greaterThan=" + SMALLER_CAPITALIZED_VALUE,
            "capitalizedValue.greaterThan=" + DEFAULT_CAPITALIZED_VALUE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate equals to
        defaultFixedAssetFiltering(
            "depreciationRate.equals=" + DEFAULT_DEPRECIATION_RATE,
            "depreciationRate.equals=" + UPDATED_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate in
        defaultFixedAssetFiltering(
            "depreciationRate.in=" + DEFAULT_DEPRECIATION_RATE + "," + UPDATED_DEPRECIATION_RATE,
            "depreciationRate.in=" + UPDATED_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate is not null
        defaultFixedAssetFiltering("depreciationRate.specified=true", "depreciationRate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate is greater than or equal to
        defaultFixedAssetFiltering(
            "depreciationRate.greaterThanOrEqual=" + DEFAULT_DEPRECIATION_RATE,
            "depreciationRate.greaterThanOrEqual=" + UPDATED_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate is less than or equal to
        defaultFixedAssetFiltering(
            "depreciationRate.lessThanOrEqual=" + DEFAULT_DEPRECIATION_RATE,
            "depreciationRate.lessThanOrEqual=" + SMALLER_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate is less than
        defaultFixedAssetFiltering(
            "depreciationRate.lessThan=" + UPDATED_DEPRECIATION_RATE,
            "depreciationRate.lessThan=" + DEFAULT_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationRateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationRate is greater than
        defaultFixedAssetFiltering(
            "depreciationRate.greaterThan=" + SMALLER_DEPRECIATION_RATE,
            "depreciationRate.greaterThan=" + DEFAULT_DEPRECIATION_RATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationStartDate equals to
        defaultFixedAssetFiltering(
            "depreciationStartDate.equals=" + DEFAULT_DEPRECIATION_START_DATE,
            "depreciationStartDate.equals=" + UPDATED_DEPRECIATION_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationStartDate in
        defaultFixedAssetFiltering(
            "depreciationStartDate.in=" + DEFAULT_DEPRECIATION_START_DATE + "," + UPDATED_DEPRECIATION_START_DATE,
            "depreciationStartDate.in=" + UPDATED_DEPRECIATION_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationStartDate is not null
        defaultFixedAssetFiltering("depreciationStartDate.specified=true", "depreciationStartDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear equals to
        defaultFixedAssetFiltering(
            "depreciationYear.equals=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.equals=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear in
        defaultFixedAssetFiltering(
            "depreciationYear.in=" + DEFAULT_DEPRECIATION_YEAR + "," + UPDATED_DEPRECIATION_YEAR,
            "depreciationYear.in=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is not null
        defaultFixedAssetFiltering("depreciationYear.specified=true", "depreciationYear.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is greater than or equal to
        defaultFixedAssetFiltering(
            "depreciationYear.greaterThanOrEqual=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.greaterThanOrEqual=" + UPDATED_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is less than or equal to
        defaultFixedAssetFiltering(
            "depreciationYear.lessThanOrEqual=" + DEFAULT_DEPRECIATION_YEAR,
            "depreciationYear.lessThanOrEqual=" + SMALLER_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is less than
        defaultFixedAssetFiltering(
            "depreciationYear.lessThan=" + UPDATED_DEPRECIATION_YEAR,
            "depreciationYear.lessThan=" + DEFAULT_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDepreciationYearIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where depreciationYear is greater than
        defaultFixedAssetFiltering(
            "depreciationYear.greaterThan=" + SMALLER_DEPRECIATION_YEAR,
            "depreciationYear.greaterThan=" + DEFAULT_DEPRECIATION_YEAR
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description equals to
        defaultFixedAssetFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description in
        defaultFixedAssetFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description is not null
        defaultFixedAssetFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description contains
        defaultFixedAssetFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where description does not contain
        defaultFixedAssetFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate equals to
        defaultFixedAssetFiltering("disposedDate.equals=" + DEFAULT_DISPOSED_DATE, "disposedDate.equals=" + UPDATED_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate in
        defaultFixedAssetFiltering(
            "disposedDate.in=" + DEFAULT_DISPOSED_DATE + "," + UPDATED_DISPOSED_DATE,
            "disposedDate.in=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByDisposedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where disposedDate is not null
        defaultFixedAssetFiltering("disposedDate.specified=true", "disposedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription equals to
        defaultFixedAssetFiltering(
            "localDescription.equals=" + DEFAULT_LOCAL_DESCRIPTION,
            "localDescription.equals=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription in
        defaultFixedAssetFiltering(
            "localDescription.in=" + DEFAULT_LOCAL_DESCRIPTION + "," + UPDATED_LOCAL_DESCRIPTION,
            "localDescription.in=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription is not null
        defaultFixedAssetFiltering("localDescription.specified=true", "localDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription contains
        defaultFixedAssetFiltering(
            "localDescription.contains=" + DEFAULT_LOCAL_DESCRIPTION,
            "localDescription.contains=" + UPDATED_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByLocalDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where localDescription does not contain
        defaultFixedAssetFiltering(
            "localDescription.doesNotContain=" + UPDATED_LOCAL_DESCRIPTION,
            "localDescription.doesNotContain=" + DEFAULT_LOCAL_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo equals to
        defaultFixedAssetFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo in
        defaultFixedAssetFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo is not null
        defaultFixedAssetFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo contains
        defaultFixedAssetFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where memo does not contain
        defaultFixedAssetFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber equals to
        defaultFixedAssetFiltering("projectNumber.equals=" + DEFAULT_PROJECT_NUMBER, "projectNumber.equals=" + UPDATED_PROJECT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber in
        defaultFixedAssetFiltering(
            "projectNumber.in=" + DEFAULT_PROJECT_NUMBER + "," + UPDATED_PROJECT_NUMBER,
            "projectNumber.in=" + UPDATED_PROJECT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber is not null
        defaultFixedAssetFiltering("projectNumber.specified=true", "projectNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber contains
        defaultFixedAssetFiltering("projectNumber.contains=" + DEFAULT_PROJECT_NUMBER, "projectNumber.contains=" + UPDATED_PROJECT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFixedAssetsByProjectNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        // Get all the fixedAssetList where projectNumber does not contain
        defaultFixedAssetFiltering(
            "projectNumber.doesNotContain=" + UPDATED_PROJECT_NUMBER,
            "projectNumber.doesNotContain=" + DEFAULT_PROJECT_NUMBER
        );
    }

    private void defaultFixedAssetFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFixedAssetShouldBeFound(shouldBeFound);
        defaultFixedAssetShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFixedAssetShouldBeFound(String filter) throws Exception {
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(fixedAsset.getId().intValue())))
            .andExpect(jsonPath("$.[*].acquiredDate").value(hasItem(DEFAULT_ACQUIRED_DATE.toString())))
            .andExpect(jsonPath("$.[*].assetCode").value(hasItem(DEFAULT_ASSET_CODE)))
            .andExpect(jsonPath("$.[*].capitalizedDate").value(hasItem(DEFAULT_CAPITALIZED_DATE.toString())))
            .andExpect(jsonPath("$.[*].capitalizedValue").value(hasItem(sameNumber(DEFAULT_CAPITALIZED_VALUE))))
            .andExpect(jsonPath("$.[*].depreciationRate").value(hasItem(sameNumber(DEFAULT_DEPRECIATION_RATE))))
            .andExpect(jsonPath("$.[*].depreciationStartDate").value(hasItem(DEFAULT_DEPRECIATION_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].depreciationYear").value(hasItem(sameNumber(DEFAULT_DEPRECIATION_YEAR))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].localDescription").value(hasItem(DEFAULT_LOCAL_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].projectNumber").value(hasItem(DEFAULT_PROJECT_NUMBER)));

        // Check, that the count call also returns 1
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFixedAssetShouldNotBeFound(String filter) throws Exception {
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFixedAssetMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFixedAsset() throws Exception {
        // Get the fixedAsset
        restFixedAssetMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset
        FixedAsset updatedFixedAsset = fixedAssetRepository.findById(fixedAsset.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFixedAsset are not directly saved in db
        em.detach(updatedFixedAsset);
        updatedFixedAsset
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .assetCode(UPDATED_ASSET_CODE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationRate(UPDATED_DEPRECIATION_RATE)
            .depreciationStartDate(UPDATED_DEPRECIATION_START_DATE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .description(UPDATED_DESCRIPTION)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .projectNumber(UPDATED_PROJECT_NUMBER);
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(updatedFixedAsset);

        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFixedAssetToMatchAllProperties(updatedFixedAsset);
    }

    @Test
    @Transactional
    void putNonExistingFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFixedAssetWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset using partial update
        FixedAsset partialUpdatedFixedAsset = new FixedAsset();
        partialUpdatedFixedAsset.setId(fixedAsset.getId());

        partialUpdatedFixedAsset
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .assetCode(UPDATED_ASSET_CODE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .projectNumber(UPDATED_PROJECT_NUMBER);

        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAsset.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAsset))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFixedAsset, fixedAsset),
            getPersistedFixedAsset(fixedAsset)
        );
    }

    @Test
    @Transactional
    void fullUpdateFixedAssetWithPatch() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the fixedAsset using partial update
        FixedAsset partialUpdatedFixedAsset = new FixedAsset();
        partialUpdatedFixedAsset.setId(fixedAsset.getId());

        partialUpdatedFixedAsset
            .acquiredDate(UPDATED_ACQUIRED_DATE)
            .assetCode(UPDATED_ASSET_CODE)
            .capitalizedDate(UPDATED_CAPITALIZED_DATE)
            .capitalizedValue(UPDATED_CAPITALIZED_VALUE)
            .depreciationRate(UPDATED_DEPRECIATION_RATE)
            .depreciationStartDate(UPDATED_DEPRECIATION_START_DATE)
            .depreciationYear(UPDATED_DEPRECIATION_YEAR)
            .description(UPDATED_DESCRIPTION)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .localDescription(UPDATED_LOCAL_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .projectNumber(UPDATED_PROJECT_NUMBER);

        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFixedAsset.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFixedAsset))
            )
            .andExpect(status().isOk());

        // Validate the FixedAsset in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFixedAssetUpdatableFieldsEquals(partialUpdatedFixedAsset, getPersistedFixedAsset(partialUpdatedFixedAsset));
    }

    @Test
    @Transactional
    void patchNonExistingFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, fixedAssetDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(fixedAssetDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFixedAsset() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        fixedAsset.setId(longCount.incrementAndGet());

        // Create the FixedAsset
        FixedAssetDTO fixedAssetDTO = fixedAssetMapper.toDto(fixedAsset);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFixedAssetMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(fixedAssetDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FixedAsset in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFixedAsset() throws Exception {
        // Initialize the database
        insertedFixedAsset = fixedAssetRepository.saveAndFlush(fixedAsset);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the fixedAsset
        restFixedAssetMockMvc
            .perform(delete(ENTITY_API_URL_ID, fixedAsset.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return fixedAssetRepository.count();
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

    protected FixedAsset getPersistedFixedAsset(FixedAsset fixedAsset) {
        return fixedAssetRepository.findById(fixedAsset.getId()).orElseThrow();
    }

    protected void assertPersistedFixedAssetToMatchAllProperties(FixedAsset expectedFixedAsset) {
        assertFixedAssetAllPropertiesEquals(expectedFixedAsset, getPersistedFixedAsset(expectedFixedAsset));
    }

    protected void assertPersistedFixedAssetToMatchUpdatableProperties(FixedAsset expectedFixedAsset) {
        assertFixedAssetAllUpdatablePropertiesEquals(expectedFixedAsset, getPersistedFixedAsset(expectedFixedAsset));
    }
}
