package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialInstockInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInstockInformation;
import com.ocmms.cmms.repository.MaterialInstockInformationRepository;
import com.ocmms.cmms.service.dto.MaterialInstockInformationDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockInformationMapper;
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
 * Integration tests for the {@link MaterialInstockInformationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialInstockInformationResourceIT {

    private static final Instant DEFAULT_EXPIRATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_GOOD_RECEIVE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_GOOD_RECEIVE_NUMBER = "BBBBBBBBBB";

    private static final Instant DEFAULT_INSTOCK_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_INSTOCK_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_OUTSTOCKED_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_OUTSTOCKED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_OUTSTOCKED_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final String ENTITY_API_URL = "/api/material-instock-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialInstockInformationRepository materialInstockInformationRepository;

    @Autowired
    private MaterialInstockInformationMapper materialInstockInformationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialInstockInformationMockMvc;

    private MaterialInstockInformation materialInstockInformation;

    private MaterialInstockInformation insertedMaterialInstockInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockInformation createEntity() {
        return new MaterialInstockInformation()
            .expirationDate(DEFAULT_EXPIRATION_DATE)
            .goodReceiveNumber(DEFAULT_GOOD_RECEIVE_NUMBER)
            .instockDate(DEFAULT_INSTOCK_DATE)
            .memo(DEFAULT_MEMO)
            .outstockedQuantity(DEFAULT_OUTSTOCKED_QUANTITY)
            .quantity(DEFAULT_QUANTITY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialInstockInformation createUpdatedEntity() {
        return new MaterialInstockInformation()
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .goodReceiveNumber(UPDATED_GOOD_RECEIVE_NUMBER)
            .instockDate(UPDATED_INSTOCK_DATE)
            .memo(UPDATED_MEMO)
            .outstockedQuantity(UPDATED_OUTSTOCKED_QUANTITY)
            .quantity(UPDATED_QUANTITY);
    }

    @BeforeEach
    void initTest() {
        materialInstockInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialInstockInformation != null) {
            materialInstockInformationRepository.delete(insertedMaterialInstockInformation);
            insertedMaterialInstockInformation = null;
        }
    }

    @Test
    @Transactional
    void createMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);
        var returnedMaterialInstockInformationDTO = om.readValue(
            restMaterialInstockInformationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(materialInstockInformationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialInstockInformationDTO.class
        );

        // Validate the MaterialInstockInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialInstockInformation = materialInstockInformationMapper.toEntity(returnedMaterialInstockInformationDTO);
        assertMaterialInstockInformationUpdatableFieldsEquals(
            returnedMaterialInstockInformation,
            getPersistedMaterialInstockInformation(returnedMaterialInstockInformation)
        );

        insertedMaterialInstockInformation = returnedMaterialInstockInformation;
    }

    @Test
    @Transactional
    void createMaterialInstockInformationWithExistingId() throws Exception {
        // Create the MaterialInstockInformation with an existing ID
        materialInstockInformation.setId(1L);
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialInstockInformationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformations() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].expirationDate").value(hasItem(DEFAULT_EXPIRATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].goodReceiveNumber").value(hasItem(DEFAULT_GOOD_RECEIVE_NUMBER)))
            .andExpect(jsonPath("$.[*].instockDate").value(hasItem(DEFAULT_INSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].outstockedQuantity").value(hasItem(sameNumber(DEFAULT_OUTSTOCKED_QUANTITY))))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))));
    }

    @Test
    @Transactional
    void getMaterialInstockInformation() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get the materialInstockInformation
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, materialInstockInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialInstockInformation.getId().intValue()))
            .andExpect(jsonPath("$.expirationDate").value(DEFAULT_EXPIRATION_DATE.toString()))
            .andExpect(jsonPath("$.goodReceiveNumber").value(DEFAULT_GOOD_RECEIVE_NUMBER))
            .andExpect(jsonPath("$.instockDate").value(DEFAULT_INSTOCK_DATE.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.outstockedQuantity").value(sameNumber(DEFAULT_OUTSTOCKED_QUANTITY)))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)));
    }

    @Test
    @Transactional
    void getMaterialInstockInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        Long id = materialInstockInformation.getId();

        defaultMaterialInstockInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialInstockInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialInstockInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByExpirationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where expirationDate equals to
        defaultMaterialInstockInformationFiltering(
            "expirationDate.equals=" + DEFAULT_EXPIRATION_DATE,
            "expirationDate.equals=" + UPDATED_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByExpirationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where expirationDate in
        defaultMaterialInstockInformationFiltering(
            "expirationDate.in=" + DEFAULT_EXPIRATION_DATE + "," + UPDATED_EXPIRATION_DATE,
            "expirationDate.in=" + UPDATED_EXPIRATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByExpirationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where expirationDate is not null
        defaultMaterialInstockInformationFiltering("expirationDate.specified=true", "expirationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByGoodReceiveNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where goodReceiveNumber equals to
        defaultMaterialInstockInformationFiltering(
            "goodReceiveNumber.equals=" + DEFAULT_GOOD_RECEIVE_NUMBER,
            "goodReceiveNumber.equals=" + UPDATED_GOOD_RECEIVE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByGoodReceiveNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where goodReceiveNumber in
        defaultMaterialInstockInformationFiltering(
            "goodReceiveNumber.in=" + DEFAULT_GOOD_RECEIVE_NUMBER + "," + UPDATED_GOOD_RECEIVE_NUMBER,
            "goodReceiveNumber.in=" + UPDATED_GOOD_RECEIVE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByGoodReceiveNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where goodReceiveNumber is not null
        defaultMaterialInstockInformationFiltering("goodReceiveNumber.specified=true", "goodReceiveNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByGoodReceiveNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where goodReceiveNumber contains
        defaultMaterialInstockInformationFiltering(
            "goodReceiveNumber.contains=" + DEFAULT_GOOD_RECEIVE_NUMBER,
            "goodReceiveNumber.contains=" + UPDATED_GOOD_RECEIVE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByGoodReceiveNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where goodReceiveNumber does not contain
        defaultMaterialInstockInformationFiltering(
            "goodReceiveNumber.doesNotContain=" + UPDATED_GOOD_RECEIVE_NUMBER,
            "goodReceiveNumber.doesNotContain=" + DEFAULT_GOOD_RECEIVE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByInstockDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where instockDate equals to
        defaultMaterialInstockInformationFiltering(
            "instockDate.equals=" + DEFAULT_INSTOCK_DATE,
            "instockDate.equals=" + UPDATED_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByInstockDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where instockDate in
        defaultMaterialInstockInformationFiltering(
            "instockDate.in=" + DEFAULT_INSTOCK_DATE + "," + UPDATED_INSTOCK_DATE,
            "instockDate.in=" + UPDATED_INSTOCK_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByInstockDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where instockDate is not null
        defaultMaterialInstockInformationFiltering("instockDate.specified=true", "instockDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where memo equals to
        defaultMaterialInstockInformationFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where memo in
        defaultMaterialInstockInformationFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where memo is not null
        defaultMaterialInstockInformationFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where memo contains
        defaultMaterialInstockInformationFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where memo does not contain
        defaultMaterialInstockInformationFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity equals to
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.equals=" + DEFAULT_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.equals=" + UPDATED_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity in
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.in=" + DEFAULT_OUTSTOCKED_QUANTITY + "," + UPDATED_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.in=" + UPDATED_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity is not null
        defaultMaterialInstockInformationFiltering("outstockedQuantity.specified=true", "outstockedQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity is greater than or equal to
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.greaterThanOrEqual=" + DEFAULT_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.greaterThanOrEqual=" + UPDATED_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity is less than or equal to
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.lessThanOrEqual=" + DEFAULT_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.lessThanOrEqual=" + SMALLER_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity is less than
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.lessThan=" + UPDATED_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.lessThan=" + DEFAULT_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByOutstockedQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where outstockedQuantity is greater than
        defaultMaterialInstockInformationFiltering(
            "outstockedQuantity.greaterThan=" + SMALLER_OUTSTOCKED_QUANTITY,
            "outstockedQuantity.greaterThan=" + DEFAULT_OUTSTOCKED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity equals to
        defaultMaterialInstockInformationFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity in
        defaultMaterialInstockInformationFiltering(
            "quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY,
            "quantity.in=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity is not null
        defaultMaterialInstockInformationFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity is greater than or equal to
        defaultMaterialInstockInformationFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity is less than or equal to
        defaultMaterialInstockInformationFiltering(
            "quantity.lessThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.lessThanOrEqual=" + SMALLER_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity is less than
        defaultMaterialInstockInformationFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllMaterialInstockInformationsByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        // Get all the materialInstockInformationList where quantity is greater than
        defaultMaterialInstockInformationFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    private void defaultMaterialInstockInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialInstockInformationShouldBeFound(shouldBeFound);
        defaultMaterialInstockInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialInstockInformationShouldBeFound(String filter) throws Exception {
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialInstockInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].expirationDate").value(hasItem(DEFAULT_EXPIRATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].goodReceiveNumber").value(hasItem(DEFAULT_GOOD_RECEIVE_NUMBER)))
            .andExpect(jsonPath("$.[*].instockDate").value(hasItem(DEFAULT_INSTOCK_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].outstockedQuantity").value(hasItem(sameNumber(DEFAULT_OUTSTOCKED_QUANTITY))))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))));

        // Check, that the count call also returns 1
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialInstockInformationShouldNotBeFound(String filter) throws Exception {
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialInstockInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialInstockInformation() throws Exception {
        // Get the materialInstockInformation
        restMaterialInstockInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialInstockInformation() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockInformation
        MaterialInstockInformation updatedMaterialInstockInformation = materialInstockInformationRepository
            .findById(materialInstockInformation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialInstockInformation are not directly saved in db
        em.detach(updatedMaterialInstockInformation);
        updatedMaterialInstockInformation
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .goodReceiveNumber(UPDATED_GOOD_RECEIVE_NUMBER)
            .instockDate(UPDATED_INSTOCK_DATE)
            .memo(UPDATED_MEMO)
            .outstockedQuantity(UPDATED_OUTSTOCKED_QUANTITY)
            .quantity(UPDATED_QUANTITY);
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(
            updatedMaterialInstockInformation
        );

        restMaterialInstockInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialInstockInformationToMatchAllProperties(updatedMaterialInstockInformation);
    }

    @Test
    @Transactional
    void putNonExistingMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialInstockInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialInstockInformationWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockInformation using partial update
        MaterialInstockInformation partialUpdatedMaterialInstockInformation = new MaterialInstockInformation();
        partialUpdatedMaterialInstockInformation.setId(materialInstockInformation.getId());

        partialUpdatedMaterialInstockInformation
            .goodReceiveNumber(UPDATED_GOOD_RECEIVE_NUMBER)
            .outstockedQuantity(UPDATED_OUTSTOCKED_QUANTITY);

        restMaterialInstockInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockInformation))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialInstockInformation, materialInstockInformation),
            getPersistedMaterialInstockInformation(materialInstockInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialInstockInformationWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialInstockInformation using partial update
        MaterialInstockInformation partialUpdatedMaterialInstockInformation = new MaterialInstockInformation();
        partialUpdatedMaterialInstockInformation.setId(materialInstockInformation.getId());

        partialUpdatedMaterialInstockInformation
            .expirationDate(UPDATED_EXPIRATION_DATE)
            .goodReceiveNumber(UPDATED_GOOD_RECEIVE_NUMBER)
            .instockDate(UPDATED_INSTOCK_DATE)
            .memo(UPDATED_MEMO)
            .outstockedQuantity(UPDATED_OUTSTOCKED_QUANTITY)
            .quantity(UPDATED_QUANTITY);

        restMaterialInstockInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialInstockInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialInstockInformation))
            )
            .andExpect(status().isOk());

        // Validate the MaterialInstockInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialInstockInformationUpdatableFieldsEquals(
            partialUpdatedMaterialInstockInformation,
            getPersistedMaterialInstockInformation(partialUpdatedMaterialInstockInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialInstockInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialInstockInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialInstockInformation.setId(longCount.incrementAndGet());

        // Create the MaterialInstockInformation
        MaterialInstockInformationDTO materialInstockInformationDTO = materialInstockInformationMapper.toDto(materialInstockInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialInstockInformationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialInstockInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialInstockInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialInstockInformation() throws Exception {
        // Initialize the database
        insertedMaterialInstockInformation = materialInstockInformationRepository.saveAndFlush(materialInstockInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialInstockInformation
        restMaterialInstockInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialInstockInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialInstockInformationRepository.count();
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

    protected MaterialInstockInformation getPersistedMaterialInstockInformation(MaterialInstockInformation materialInstockInformation) {
        return materialInstockInformationRepository.findById(materialInstockInformation.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialInstockInformationToMatchAllProperties(
        MaterialInstockInformation expectedMaterialInstockInformation
    ) {
        assertMaterialInstockInformationAllPropertiesEquals(
            expectedMaterialInstockInformation,
            getPersistedMaterialInstockInformation(expectedMaterialInstockInformation)
        );
    }

    protected void assertPersistedMaterialInstockInformationToMatchUpdatableProperties(
        MaterialInstockInformation expectedMaterialInstockInformation
    ) {
        assertMaterialInstockInformationAllUpdatablePropertiesEquals(
            expectedMaterialInstockInformation,
            getPersistedMaterialInstockInformation(expectedMaterialInstockInformation)
        );
    }
}
