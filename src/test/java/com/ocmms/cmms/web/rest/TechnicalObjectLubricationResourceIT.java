package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TechnicalObjectLubricationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TechnicalObjectLubrication;
import com.ocmms.cmms.repository.TechnicalObjectLubricationRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectLubricationDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectLubricationMapper;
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
 * Integration tests for the {@link TechnicalObjectLubricationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TechnicalObjectLubricationResourceIT {

    private static final Long DEFAULT_CYCLE_OF_INTERVAL = 1L;
    private static final Long UPDATED_CYCLE_OF_INTERVAL = 2L;
    private static final Long SMALLER_CYCLE_OF_INTERVAL = 1L - 1L;

    private static final Long DEFAULT_CYCLE_OF_RUNTIME = 1L;
    private static final Long UPDATED_CYCLE_OF_RUNTIME = 2L;
    private static final Long SMALLER_CYCLE_OF_RUNTIME = 1L - 1L;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_FILL_ING_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_FILL_ING_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_FILL_ING_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_LUBRICATION_POINT = "AAAAAAAAAA";
    private static final String UPDATED_LUBRICATION_POINT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/technical-object-lubrications";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TechnicalObjectLubricationRepository technicalObjectLubricationRepository;

    @Autowired
    private TechnicalObjectLubricationMapper technicalObjectLubricationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTechnicalObjectLubricationMockMvc;

    private TechnicalObjectLubrication technicalObjectLubrication;

    private TechnicalObjectLubrication insertedTechnicalObjectLubrication;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectLubrication createEntity() {
        return new TechnicalObjectLubrication()
            .cycleOfInterval(DEFAULT_CYCLE_OF_INTERVAL)
            .cycleOfRuntime(DEFAULT_CYCLE_OF_RUNTIME)
            .description(DEFAULT_DESCRIPTION)
            .fillINGQuantity(DEFAULT_FILL_ING_QUANTITY)
            .lubricationPoint(DEFAULT_LUBRICATION_POINT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TechnicalObjectLubrication createUpdatedEntity() {
        return new TechnicalObjectLubrication()
            .cycleOfInterval(UPDATED_CYCLE_OF_INTERVAL)
            .cycleOfRuntime(UPDATED_CYCLE_OF_RUNTIME)
            .description(UPDATED_DESCRIPTION)
            .fillINGQuantity(UPDATED_FILL_ING_QUANTITY)
            .lubricationPoint(UPDATED_LUBRICATION_POINT);
    }

    @BeforeEach
    void initTest() {
        technicalObjectLubrication = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTechnicalObjectLubrication != null) {
            technicalObjectLubricationRepository.delete(insertedTechnicalObjectLubrication);
            insertedTechnicalObjectLubrication = null;
        }
    }

    @Test
    @Transactional
    void createTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);
        var returnedTechnicalObjectLubricationDTO = om.readValue(
            restTechnicalObjectLubricationMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TechnicalObjectLubricationDTO.class
        );

        // Validate the TechnicalObjectLubrication in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTechnicalObjectLubrication = technicalObjectLubricationMapper.toEntity(returnedTechnicalObjectLubricationDTO);
        assertTechnicalObjectLubricationUpdatableFieldsEquals(
            returnedTechnicalObjectLubrication,
            getPersistedTechnicalObjectLubrication(returnedTechnicalObjectLubrication)
        );

        insertedTechnicalObjectLubrication = returnedTechnicalObjectLubrication;
    }

    @Test
    @Transactional
    void createTechnicalObjectLubricationWithExistingId() throws Exception {
        // Create the TechnicalObjectLubrication with an existing ID
        technicalObjectLubrication.setId(1L);
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTechnicalObjectLubricationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCycleOfIntervalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectLubrication.setCycleOfInterval(null);

        // Create the TechnicalObjectLubrication, which fails.
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        restTechnicalObjectLubricationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCycleOfRuntimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectLubrication.setCycleOfRuntime(null);

        // Create the TechnicalObjectLubrication, which fails.
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        restTechnicalObjectLubricationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectLubrication.setDescription(null);

        // Create the TechnicalObjectLubrication, which fails.
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        restTechnicalObjectLubricationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLubricationPointIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        technicalObjectLubrication.setLubricationPoint(null);

        // Create the TechnicalObjectLubrication, which fails.
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        restTechnicalObjectLubricationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubrications() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectLubrication.getId().intValue())))
            .andExpect(jsonPath("$.[*].cycleOfInterval").value(hasItem(DEFAULT_CYCLE_OF_INTERVAL.intValue())))
            .andExpect(jsonPath("$.[*].cycleOfRuntime").value(hasItem(DEFAULT_CYCLE_OF_RUNTIME.intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].fillINGQuantity").value(hasItem(sameNumber(DEFAULT_FILL_ING_QUANTITY))))
            .andExpect(jsonPath("$.[*].lubricationPoint").value(hasItem(DEFAULT_LUBRICATION_POINT)));
    }

    @Test
    @Transactional
    void getTechnicalObjectLubrication() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get the technicalObjectLubrication
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL_ID, technicalObjectLubrication.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(technicalObjectLubrication.getId().intValue()))
            .andExpect(jsonPath("$.cycleOfInterval").value(DEFAULT_CYCLE_OF_INTERVAL.intValue()))
            .andExpect(jsonPath("$.cycleOfRuntime").value(DEFAULT_CYCLE_OF_RUNTIME.intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.fillINGQuantity").value(sameNumber(DEFAULT_FILL_ING_QUANTITY)))
            .andExpect(jsonPath("$.lubricationPoint").value(DEFAULT_LUBRICATION_POINT));
    }

    @Test
    @Transactional
    void getTechnicalObjectLubricationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        Long id = technicalObjectLubrication.getId();

        defaultTechnicalObjectLubricationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTechnicalObjectLubricationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTechnicalObjectLubricationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval equals to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.equals=" + DEFAULT_CYCLE_OF_INTERVAL,
            "cycleOfInterval.equals=" + UPDATED_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval in
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.in=" + DEFAULT_CYCLE_OF_INTERVAL + "," + UPDATED_CYCLE_OF_INTERVAL,
            "cycleOfInterval.in=" + UPDATED_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval is not null
        defaultTechnicalObjectLubricationFiltering("cycleOfInterval.specified=true", "cycleOfInterval.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval is greater than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.greaterThanOrEqual=" + DEFAULT_CYCLE_OF_INTERVAL,
            "cycleOfInterval.greaterThanOrEqual=" + UPDATED_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval is less than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.lessThanOrEqual=" + DEFAULT_CYCLE_OF_INTERVAL,
            "cycleOfInterval.lessThanOrEqual=" + SMALLER_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval is less than
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.lessThan=" + UPDATED_CYCLE_OF_INTERVAL,
            "cycleOfInterval.lessThan=" + DEFAULT_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfIntervalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfInterval is greater than
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfInterval.greaterThan=" + SMALLER_CYCLE_OF_INTERVAL,
            "cycleOfInterval.greaterThan=" + DEFAULT_CYCLE_OF_INTERVAL
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime equals to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.equals=" + DEFAULT_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.equals=" + UPDATED_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime in
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.in=" + DEFAULT_CYCLE_OF_RUNTIME + "," + UPDATED_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.in=" + UPDATED_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime is not null
        defaultTechnicalObjectLubricationFiltering("cycleOfRuntime.specified=true", "cycleOfRuntime.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime is greater than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.greaterThanOrEqual=" + DEFAULT_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.greaterThanOrEqual=" + UPDATED_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime is less than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.lessThanOrEqual=" + DEFAULT_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.lessThanOrEqual=" + SMALLER_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime is less than
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.lessThan=" + UPDATED_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.lessThan=" + DEFAULT_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByCycleOfRuntimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where cycleOfRuntime is greater than
        defaultTechnicalObjectLubricationFiltering(
            "cycleOfRuntime.greaterThan=" + SMALLER_CYCLE_OF_RUNTIME,
            "cycleOfRuntime.greaterThan=" + DEFAULT_CYCLE_OF_RUNTIME
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where description equals to
        defaultTechnicalObjectLubricationFiltering(
            "description.equals=" + DEFAULT_DESCRIPTION,
            "description.equals=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where description in
        defaultTechnicalObjectLubricationFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where description is not null
        defaultTechnicalObjectLubricationFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where description contains
        defaultTechnicalObjectLubricationFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where description does not contain
        defaultTechnicalObjectLubricationFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity equals to
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.equals=" + DEFAULT_FILL_ING_QUANTITY,
            "fillINGQuantity.equals=" + UPDATED_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity in
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.in=" + DEFAULT_FILL_ING_QUANTITY + "," + UPDATED_FILL_ING_QUANTITY,
            "fillINGQuantity.in=" + UPDATED_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity is not null
        defaultTechnicalObjectLubricationFiltering("fillINGQuantity.specified=true", "fillINGQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity is greater than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.greaterThanOrEqual=" + DEFAULT_FILL_ING_QUANTITY,
            "fillINGQuantity.greaterThanOrEqual=" + UPDATED_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity is less than or equal to
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.lessThanOrEqual=" + DEFAULT_FILL_ING_QUANTITY,
            "fillINGQuantity.lessThanOrEqual=" + SMALLER_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity is less than
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.lessThan=" + UPDATED_FILL_ING_QUANTITY,
            "fillINGQuantity.lessThan=" + DEFAULT_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByFillINGQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where fillINGQuantity is greater than
        defaultTechnicalObjectLubricationFiltering(
            "fillINGQuantity.greaterThan=" + SMALLER_FILL_ING_QUANTITY,
            "fillINGQuantity.greaterThan=" + DEFAULT_FILL_ING_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByLubricationPointIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where lubricationPoint equals to
        defaultTechnicalObjectLubricationFiltering(
            "lubricationPoint.equals=" + DEFAULT_LUBRICATION_POINT,
            "lubricationPoint.equals=" + UPDATED_LUBRICATION_POINT
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByLubricationPointIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where lubricationPoint in
        defaultTechnicalObjectLubricationFiltering(
            "lubricationPoint.in=" + DEFAULT_LUBRICATION_POINT + "," + UPDATED_LUBRICATION_POINT,
            "lubricationPoint.in=" + UPDATED_LUBRICATION_POINT
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByLubricationPointIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where lubricationPoint is not null
        defaultTechnicalObjectLubricationFiltering("lubricationPoint.specified=true", "lubricationPoint.specified=false");
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByLubricationPointContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where lubricationPoint contains
        defaultTechnicalObjectLubricationFiltering(
            "lubricationPoint.contains=" + DEFAULT_LUBRICATION_POINT,
            "lubricationPoint.contains=" + UPDATED_LUBRICATION_POINT
        );
    }

    @Test
    @Transactional
    void getAllTechnicalObjectLubricationsByLubricationPointNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        // Get all the technicalObjectLubricationList where lubricationPoint does not contain
        defaultTechnicalObjectLubricationFiltering(
            "lubricationPoint.doesNotContain=" + UPDATED_LUBRICATION_POINT,
            "lubricationPoint.doesNotContain=" + DEFAULT_LUBRICATION_POINT
        );
    }

    private void defaultTechnicalObjectLubricationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTechnicalObjectLubricationShouldBeFound(shouldBeFound);
        defaultTechnicalObjectLubricationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTechnicalObjectLubricationShouldBeFound(String filter) throws Exception {
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(technicalObjectLubrication.getId().intValue())))
            .andExpect(jsonPath("$.[*].cycleOfInterval").value(hasItem(DEFAULT_CYCLE_OF_INTERVAL.intValue())))
            .andExpect(jsonPath("$.[*].cycleOfRuntime").value(hasItem(DEFAULT_CYCLE_OF_RUNTIME.intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].fillINGQuantity").value(hasItem(sameNumber(DEFAULT_FILL_ING_QUANTITY))))
            .andExpect(jsonPath("$.[*].lubricationPoint").value(hasItem(DEFAULT_LUBRICATION_POINT)));

        // Check, that the count call also returns 1
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTechnicalObjectLubricationShouldNotBeFound(String filter) throws Exception {
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTechnicalObjectLubricationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTechnicalObjectLubrication() throws Exception {
        // Get the technicalObjectLubrication
        restTechnicalObjectLubricationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTechnicalObjectLubrication() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectLubrication
        TechnicalObjectLubrication updatedTechnicalObjectLubrication = technicalObjectLubricationRepository
            .findById(technicalObjectLubrication.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedTechnicalObjectLubrication are not directly saved in db
        em.detach(updatedTechnicalObjectLubrication);
        updatedTechnicalObjectLubrication
            .cycleOfInterval(UPDATED_CYCLE_OF_INTERVAL)
            .cycleOfRuntime(UPDATED_CYCLE_OF_RUNTIME)
            .description(UPDATED_DESCRIPTION)
            .fillINGQuantity(UPDATED_FILL_ING_QUANTITY)
            .lubricationPoint(UPDATED_LUBRICATION_POINT);
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(
            updatedTechnicalObjectLubrication
        );

        restTechnicalObjectLubricationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectLubricationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTechnicalObjectLubricationToMatchAllProperties(updatedTechnicalObjectLubrication);
    }

    @Test
    @Transactional
    void putNonExistingTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, technicalObjectLubricationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTechnicalObjectLubricationWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectLubrication using partial update
        TechnicalObjectLubrication partialUpdatedTechnicalObjectLubrication = new TechnicalObjectLubrication();
        partialUpdatedTechnicalObjectLubrication.setId(technicalObjectLubrication.getId());

        partialUpdatedTechnicalObjectLubrication
            .cycleOfInterval(UPDATED_CYCLE_OF_INTERVAL)
            .fillINGQuantity(UPDATED_FILL_ING_QUANTITY)
            .lubricationPoint(UPDATED_LUBRICATION_POINT);

        restTechnicalObjectLubricationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectLubrication.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectLubrication))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectLubrication in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectLubricationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTechnicalObjectLubrication, technicalObjectLubrication),
            getPersistedTechnicalObjectLubrication(technicalObjectLubrication)
        );
    }

    @Test
    @Transactional
    void fullUpdateTechnicalObjectLubricationWithPatch() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the technicalObjectLubrication using partial update
        TechnicalObjectLubrication partialUpdatedTechnicalObjectLubrication = new TechnicalObjectLubrication();
        partialUpdatedTechnicalObjectLubrication.setId(technicalObjectLubrication.getId());

        partialUpdatedTechnicalObjectLubrication
            .cycleOfInterval(UPDATED_CYCLE_OF_INTERVAL)
            .cycleOfRuntime(UPDATED_CYCLE_OF_RUNTIME)
            .description(UPDATED_DESCRIPTION)
            .fillINGQuantity(UPDATED_FILL_ING_QUANTITY)
            .lubricationPoint(UPDATED_LUBRICATION_POINT);

        restTechnicalObjectLubricationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTechnicalObjectLubrication.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTechnicalObjectLubrication))
            )
            .andExpect(status().isOk());

        // Validate the TechnicalObjectLubrication in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTechnicalObjectLubricationUpdatableFieldsEquals(
            partialUpdatedTechnicalObjectLubrication,
            getPersistedTechnicalObjectLubrication(partialUpdatedTechnicalObjectLubrication)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, technicalObjectLubricationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTechnicalObjectLubrication() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        technicalObjectLubrication.setId(longCount.incrementAndGet());

        // Create the TechnicalObjectLubrication
        TechnicalObjectLubricationDTO technicalObjectLubricationDTO = technicalObjectLubricationMapper.toDto(technicalObjectLubrication);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTechnicalObjectLubricationMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(technicalObjectLubricationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the TechnicalObjectLubrication in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTechnicalObjectLubrication() throws Exception {
        // Initialize the database
        insertedTechnicalObjectLubrication = technicalObjectLubricationRepository.saveAndFlush(technicalObjectLubrication);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the technicalObjectLubrication
        restTechnicalObjectLubricationMockMvc
            .perform(delete(ENTITY_API_URL_ID, technicalObjectLubrication.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return technicalObjectLubricationRepository.count();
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

    protected TechnicalObjectLubrication getPersistedTechnicalObjectLubrication(TechnicalObjectLubrication technicalObjectLubrication) {
        return technicalObjectLubricationRepository.findById(technicalObjectLubrication.getId()).orElseThrow();
    }

    protected void assertPersistedTechnicalObjectLubricationToMatchAllProperties(
        TechnicalObjectLubrication expectedTechnicalObjectLubrication
    ) {
        assertTechnicalObjectLubricationAllPropertiesEquals(
            expectedTechnicalObjectLubrication,
            getPersistedTechnicalObjectLubrication(expectedTechnicalObjectLubrication)
        );
    }

    protected void assertPersistedTechnicalObjectLubricationToMatchUpdatableProperties(
        TechnicalObjectLubrication expectedTechnicalObjectLubrication
    ) {
        assertTechnicalObjectLubricationAllUpdatablePropertiesEquals(
            expectedTechnicalObjectLubrication,
            getPersistedTechnicalObjectLubrication(expectedTechnicalObjectLubrication)
        );
    }
}
