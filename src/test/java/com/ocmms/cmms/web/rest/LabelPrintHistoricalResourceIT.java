package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LabelPrintHistoricalAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LabelPrintHistorical;
import com.ocmms.cmms.repository.LabelPrintHistoricalRepository;
import com.ocmms.cmms.service.dto.LabelPrintHistoricalDTO;
import com.ocmms.cmms.service.mapper.LabelPrintHistoricalMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link LabelPrintHistoricalResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class LabelPrintHistoricalResourceIT {

    private static final String DEFAULT_MRP_CONTROLLER = "AAAAAAAAAA";
    private static final String UPDATED_MRP_CONTROLLER = "BBBBBBBBBB";

    private static final String DEFAULT_BARCODE_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_BARCODE_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR = "AAAAAAAAAA";
    private static final String UPDATED_COLOR = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_GRADE = "AAAAAAAAAA";
    private static final String UPDATED_GRADE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_PROCESS_ORDER = "AAAAAAAAAA";
    private static final String UPDATED_PROCESS_ORDER = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_BATCH = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_BATCH = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL_DESC = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL_DESC = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPE_GROUP = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPE_GROUP_DESC = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP_DESC = "BBBBBBBBBB";

    private static final Integer DEFAULT_SERIAL_NUMBER = 1;
    private static final Integer UPDATED_SERIAL_NUMBER = 2;
    private static final Integer SMALLER_SERIAL_NUMBER = 1 - 1;

    private static final String DEFAULT_SUBLOT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SUBLOT_NUMBER = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/label-print-historicals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LabelPrintHistoricalRepository labelPrintHistoricalRepository;

    @Autowired
    private LabelPrintHistoricalMapper labelPrintHistoricalMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLabelPrintHistoricalMockMvc;

    private LabelPrintHistorical labelPrintHistorical;

    private LabelPrintHistorical insertedLabelPrintHistorical;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LabelPrintHistorical createEntity() {
        return new LabelPrintHistorical()
            .mrpController(DEFAULT_MRP_CONTROLLER)
            .barcodeMessage(DEFAULT_BARCODE_MESSAGE)
            .color(DEFAULT_COLOR)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .grade(DEFAULT_GRADE)
            .labelText(DEFAULT_LABEL_TEXT)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .processOrder(DEFAULT_PROCESS_ORDER)
            .productBatch(DEFAULT_PRODUCT_BATCH)
            .productMaterial(DEFAULT_PRODUCT_MATERIAL)
            .productMaterialDesc(DEFAULT_PRODUCT_MATERIAL_DESC)
            .recipeGroup(DEFAULT_RECIPE_GROUP)
            .recipeGroupDesc(DEFAULT_RECIPE_GROUP_DESC)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .sublotNumber(DEFAULT_SUBLOT_NUMBER);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LabelPrintHistorical createUpdatedEntity() {
        return new LabelPrintHistorical()
            .mrpController(UPDATED_MRP_CONTROLLER)
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .grade(UPDATED_GRADE)
            .labelText(UPDATED_LABEL_TEXT)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .sublotNumber(UPDATED_SUBLOT_NUMBER);
    }

    @BeforeEach
    void initTest() {
        labelPrintHistorical = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLabelPrintHistorical != null) {
            labelPrintHistoricalRepository.delete(insertedLabelPrintHistorical);
            insertedLabelPrintHistorical = null;
        }
    }

    @Test
    @Transactional
    void createLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);
        var returnedLabelPrintHistoricalDTO = om.readValue(
            restLabelPrintHistoricalMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(labelPrintHistoricalDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LabelPrintHistoricalDTO.class
        );

        // Validate the LabelPrintHistorical in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLabelPrintHistorical = labelPrintHistoricalMapper.toEntity(returnedLabelPrintHistoricalDTO);
        assertLabelPrintHistoricalUpdatableFieldsEquals(
            returnedLabelPrintHistorical,
            getPersistedLabelPrintHistorical(returnedLabelPrintHistorical)
        );

        insertedLabelPrintHistorical = returnedLabelPrintHistorical;
    }

    @Test
    @Transactional
    void createLabelPrintHistoricalWithExistingId() throws Exception {
        // Create the LabelPrintHistorical with an existing ID
        labelPrintHistorical.setId(1L);
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLabelPrintHistoricalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(labelPrintHistoricalDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricals() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(labelPrintHistorical.getId().intValue())))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].barcodeMessage").value(hasItem(DEFAULT_BARCODE_MESSAGE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].labelText").value(hasItem(DEFAULT_LABEL_TEXT)))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].sublotNumber").value(hasItem(DEFAULT_SUBLOT_NUMBER)));
    }

    @Test
    @Transactional
    void getLabelPrintHistorical() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get the labelPrintHistorical
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL_ID, labelPrintHistorical.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(labelPrintHistorical.getId().intValue()))
            .andExpect(jsonPath("$.mrpController").value(DEFAULT_MRP_CONTROLLER))
            .andExpect(jsonPath("$.barcodeMessage").value(DEFAULT_BARCODE_MESSAGE))
            .andExpect(jsonPath("$.color").value(DEFAULT_COLOR))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.grade").value(DEFAULT_GRADE))
            .andExpect(jsonPath("$.labelText").value(DEFAULT_LABEL_TEXT))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.processOrder").value(DEFAULT_PROCESS_ORDER))
            .andExpect(jsonPath("$.productBatch").value(DEFAULT_PRODUCT_BATCH))
            .andExpect(jsonPath("$.productMaterial").value(DEFAULT_PRODUCT_MATERIAL))
            .andExpect(jsonPath("$.productMaterialDesc").value(DEFAULT_PRODUCT_MATERIAL_DESC))
            .andExpect(jsonPath("$.recipeGroup").value(DEFAULT_RECIPE_GROUP))
            .andExpect(jsonPath("$.recipeGroupDesc").value(DEFAULT_RECIPE_GROUP_DESC))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.sublotNumber").value(DEFAULT_SUBLOT_NUMBER));
    }

    @Test
    @Transactional
    void getLabelPrintHistoricalsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        Long id = labelPrintHistorical.getId();

        defaultLabelPrintHistoricalFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLabelPrintHistoricalFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLabelPrintHistoricalFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByMrpControllerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where mrpController equals to
        defaultLabelPrintHistoricalFiltering(
            "mrpController.equals=" + DEFAULT_MRP_CONTROLLER,
            "mrpController.equals=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByMrpControllerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where mrpController in
        defaultLabelPrintHistoricalFiltering(
            "mrpController.in=" + DEFAULT_MRP_CONTROLLER + "," + UPDATED_MRP_CONTROLLER,
            "mrpController.in=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByMrpControllerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where mrpController is not null
        defaultLabelPrintHistoricalFiltering("mrpController.specified=true", "mrpController.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByMrpControllerContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where mrpController contains
        defaultLabelPrintHistoricalFiltering(
            "mrpController.contains=" + DEFAULT_MRP_CONTROLLER,
            "mrpController.contains=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByMrpControllerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where mrpController does not contain
        defaultLabelPrintHistoricalFiltering(
            "mrpController.doesNotContain=" + UPDATED_MRP_CONTROLLER,
            "mrpController.doesNotContain=" + DEFAULT_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByBarcodeMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where barcodeMessage equals to
        defaultLabelPrintHistoricalFiltering(
            "barcodeMessage.equals=" + DEFAULT_BARCODE_MESSAGE,
            "barcodeMessage.equals=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByBarcodeMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where barcodeMessage in
        defaultLabelPrintHistoricalFiltering(
            "barcodeMessage.in=" + DEFAULT_BARCODE_MESSAGE + "," + UPDATED_BARCODE_MESSAGE,
            "barcodeMessage.in=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByBarcodeMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where barcodeMessage is not null
        defaultLabelPrintHistoricalFiltering("barcodeMessage.specified=true", "barcodeMessage.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByBarcodeMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where barcodeMessage contains
        defaultLabelPrintHistoricalFiltering(
            "barcodeMessage.contains=" + DEFAULT_BARCODE_MESSAGE,
            "barcodeMessage.contains=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByBarcodeMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where barcodeMessage does not contain
        defaultLabelPrintHistoricalFiltering(
            "barcodeMessage.doesNotContain=" + UPDATED_BARCODE_MESSAGE,
            "barcodeMessage.doesNotContain=" + DEFAULT_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByColorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where color equals to
        defaultLabelPrintHistoricalFiltering("color.equals=" + DEFAULT_COLOR, "color.equals=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByColorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where color in
        defaultLabelPrintHistoricalFiltering("color.in=" + DEFAULT_COLOR + "," + UPDATED_COLOR, "color.in=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByColorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where color is not null
        defaultLabelPrintHistoricalFiltering("color.specified=true", "color.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByColorContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where color contains
        defaultLabelPrintHistoricalFiltering("color.contains=" + DEFAULT_COLOR, "color.contains=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByColorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where color does not contain
        defaultLabelPrintHistoricalFiltering("color.doesNotContain=" + UPDATED_COLOR, "color.doesNotContain=" + DEFAULT_COLOR);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdBy equals to
        defaultLabelPrintHistoricalFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdBy in
        defaultLabelPrintHistoricalFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdBy is not null
        defaultLabelPrintHistoricalFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdBy contains
        defaultLabelPrintHistoricalFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdBy does not contain
        defaultLabelPrintHistoricalFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdDate equals to
        defaultLabelPrintHistoricalFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdDate in
        defaultLabelPrintHistoricalFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where createdDate is not null
        defaultLabelPrintHistoricalFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByGradeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where grade equals to
        defaultLabelPrintHistoricalFiltering("grade.equals=" + DEFAULT_GRADE, "grade.equals=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByGradeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where grade in
        defaultLabelPrintHistoricalFiltering("grade.in=" + DEFAULT_GRADE + "," + UPDATED_GRADE, "grade.in=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByGradeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where grade is not null
        defaultLabelPrintHistoricalFiltering("grade.specified=true", "grade.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByGradeContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where grade contains
        defaultLabelPrintHistoricalFiltering("grade.contains=" + DEFAULT_GRADE, "grade.contains=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByGradeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where grade does not contain
        defaultLabelPrintHistoricalFiltering("grade.doesNotContain=" + UPDATED_GRADE, "grade.doesNotContain=" + DEFAULT_GRADE);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLabelTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where labelText equals to
        defaultLabelPrintHistoricalFiltering("labelText.equals=" + DEFAULT_LABEL_TEXT, "labelText.equals=" + UPDATED_LABEL_TEXT);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLabelTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where labelText in
        defaultLabelPrintHistoricalFiltering(
            "labelText.in=" + DEFAULT_LABEL_TEXT + "," + UPDATED_LABEL_TEXT,
            "labelText.in=" + UPDATED_LABEL_TEXT
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLabelTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where labelText is not null
        defaultLabelPrintHistoricalFiltering("labelText.specified=true", "labelText.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLabelTextContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where labelText contains
        defaultLabelPrintHistoricalFiltering("labelText.contains=" + DEFAULT_LABEL_TEXT, "labelText.contains=" + UPDATED_LABEL_TEXT);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLabelTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where labelText does not contain
        defaultLabelPrintHistoricalFiltering(
            "labelText.doesNotContain=" + UPDATED_LABEL_TEXT,
            "labelText.doesNotContain=" + DEFAULT_LABEL_TEXT
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedBy equals to
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedBy in
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedBy is not null
        defaultLabelPrintHistoricalFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedBy contains
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedBy does not contain
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedDate equals to
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedDate in
        defaultLabelPrintHistoricalFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where lastModifiedDate is not null
        defaultLabelPrintHistoricalFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProcessOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where processOrder equals to
        defaultLabelPrintHistoricalFiltering(
            "processOrder.equals=" + DEFAULT_PROCESS_ORDER,
            "processOrder.equals=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProcessOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where processOrder in
        defaultLabelPrintHistoricalFiltering(
            "processOrder.in=" + DEFAULT_PROCESS_ORDER + "," + UPDATED_PROCESS_ORDER,
            "processOrder.in=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProcessOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where processOrder is not null
        defaultLabelPrintHistoricalFiltering("processOrder.specified=true", "processOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProcessOrderContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where processOrder contains
        defaultLabelPrintHistoricalFiltering(
            "processOrder.contains=" + DEFAULT_PROCESS_ORDER,
            "processOrder.contains=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProcessOrderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where processOrder does not contain
        defaultLabelPrintHistoricalFiltering(
            "processOrder.doesNotContain=" + UPDATED_PROCESS_ORDER,
            "processOrder.doesNotContain=" + DEFAULT_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductBatchIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productBatch equals to
        defaultLabelPrintHistoricalFiltering(
            "productBatch.equals=" + DEFAULT_PRODUCT_BATCH,
            "productBatch.equals=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductBatchIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productBatch in
        defaultLabelPrintHistoricalFiltering(
            "productBatch.in=" + DEFAULT_PRODUCT_BATCH + "," + UPDATED_PRODUCT_BATCH,
            "productBatch.in=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductBatchIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productBatch is not null
        defaultLabelPrintHistoricalFiltering("productBatch.specified=true", "productBatch.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductBatchContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productBatch contains
        defaultLabelPrintHistoricalFiltering(
            "productBatch.contains=" + DEFAULT_PRODUCT_BATCH,
            "productBatch.contains=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductBatchNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productBatch does not contain
        defaultLabelPrintHistoricalFiltering(
            "productBatch.doesNotContain=" + UPDATED_PRODUCT_BATCH,
            "productBatch.doesNotContain=" + DEFAULT_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterial equals to
        defaultLabelPrintHistoricalFiltering(
            "productMaterial.equals=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.equals=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterial in
        defaultLabelPrintHistoricalFiltering(
            "productMaterial.in=" + DEFAULT_PRODUCT_MATERIAL + "," + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.in=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterial is not null
        defaultLabelPrintHistoricalFiltering("productMaterial.specified=true", "productMaterial.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterial contains
        defaultLabelPrintHistoricalFiltering(
            "productMaterial.contains=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.contains=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterial does not contain
        defaultLabelPrintHistoricalFiltering(
            "productMaterial.doesNotContain=" + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterialDesc equals to
        defaultLabelPrintHistoricalFiltering(
            "productMaterialDesc.equals=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.equals=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterialDesc in
        defaultLabelPrintHistoricalFiltering(
            "productMaterialDesc.in=" + DEFAULT_PRODUCT_MATERIAL_DESC + "," + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.in=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterialDesc is not null
        defaultLabelPrintHistoricalFiltering("productMaterialDesc.specified=true", "productMaterialDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialDescContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterialDesc contains
        defaultLabelPrintHistoricalFiltering(
            "productMaterialDesc.contains=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.contains=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByProductMaterialDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where productMaterialDesc does not contain
        defaultLabelPrintHistoricalFiltering(
            "productMaterialDesc.doesNotContain=" + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroup equals to
        defaultLabelPrintHistoricalFiltering("recipeGroup.equals=" + DEFAULT_RECIPE_GROUP, "recipeGroup.equals=" + UPDATED_RECIPE_GROUP);
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroup in
        defaultLabelPrintHistoricalFiltering(
            "recipeGroup.in=" + DEFAULT_RECIPE_GROUP + "," + UPDATED_RECIPE_GROUP,
            "recipeGroup.in=" + UPDATED_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroup is not null
        defaultLabelPrintHistoricalFiltering("recipeGroup.specified=true", "recipeGroup.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroup contains
        defaultLabelPrintHistoricalFiltering(
            "recipeGroup.contains=" + DEFAULT_RECIPE_GROUP,
            "recipeGroup.contains=" + UPDATED_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroup does not contain
        defaultLabelPrintHistoricalFiltering(
            "recipeGroup.doesNotContain=" + UPDATED_RECIPE_GROUP,
            "recipeGroup.doesNotContain=" + DEFAULT_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroupDesc equals to
        defaultLabelPrintHistoricalFiltering(
            "recipeGroupDesc.equals=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.equals=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroupDesc in
        defaultLabelPrintHistoricalFiltering(
            "recipeGroupDesc.in=" + DEFAULT_RECIPE_GROUP_DESC + "," + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.in=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroupDesc is not null
        defaultLabelPrintHistoricalFiltering("recipeGroupDesc.specified=true", "recipeGroupDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupDescContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroupDesc contains
        defaultLabelPrintHistoricalFiltering(
            "recipeGroupDesc.contains=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.contains=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsByRecipeGroupDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where recipeGroupDesc does not contain
        defaultLabelPrintHistoricalFiltering(
            "recipeGroupDesc.doesNotContain=" + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.doesNotContain=" + DEFAULT_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber equals to
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.equals=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.equals=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber in
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber is not null
        defaultLabelPrintHistoricalFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber is greater than or equal to
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.greaterThanOrEqual=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.greaterThanOrEqual=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber is less than or equal to
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.lessThanOrEqual=" + DEFAULT_SERIAL_NUMBER,
            "serialNumber.lessThanOrEqual=" + SMALLER_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber is less than
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.lessThan=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.lessThan=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySerialNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where serialNumber is greater than
        defaultLabelPrintHistoricalFiltering(
            "serialNumber.greaterThan=" + SMALLER_SERIAL_NUMBER,
            "serialNumber.greaterThan=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySublotNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where sublotNumber equals to
        defaultLabelPrintHistoricalFiltering(
            "sublotNumber.equals=" + DEFAULT_SUBLOT_NUMBER,
            "sublotNumber.equals=" + UPDATED_SUBLOT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySublotNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where sublotNumber in
        defaultLabelPrintHistoricalFiltering(
            "sublotNumber.in=" + DEFAULT_SUBLOT_NUMBER + "," + UPDATED_SUBLOT_NUMBER,
            "sublotNumber.in=" + UPDATED_SUBLOT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySublotNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where sublotNumber is not null
        defaultLabelPrintHistoricalFiltering("sublotNumber.specified=true", "sublotNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySublotNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where sublotNumber contains
        defaultLabelPrintHistoricalFiltering(
            "sublotNumber.contains=" + DEFAULT_SUBLOT_NUMBER,
            "sublotNumber.contains=" + UPDATED_SUBLOT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllLabelPrintHistoricalsBySublotNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        // Get all the labelPrintHistoricalList where sublotNumber does not contain
        defaultLabelPrintHistoricalFiltering(
            "sublotNumber.doesNotContain=" + UPDATED_SUBLOT_NUMBER,
            "sublotNumber.doesNotContain=" + DEFAULT_SUBLOT_NUMBER
        );
    }

    private void defaultLabelPrintHistoricalFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLabelPrintHistoricalShouldBeFound(shouldBeFound);
        defaultLabelPrintHistoricalShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLabelPrintHistoricalShouldBeFound(String filter) throws Exception {
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(labelPrintHistorical.getId().intValue())))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].barcodeMessage").value(hasItem(DEFAULT_BARCODE_MESSAGE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].labelText").value(hasItem(DEFAULT_LABEL_TEXT)))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].sublotNumber").value(hasItem(DEFAULT_SUBLOT_NUMBER)));

        // Check, that the count call also returns 1
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLabelPrintHistoricalShouldNotBeFound(String filter) throws Exception {
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLabelPrintHistoricalMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLabelPrintHistorical() throws Exception {
        // Get the labelPrintHistorical
        restLabelPrintHistoricalMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLabelPrintHistorical() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the labelPrintHistorical
        LabelPrintHistorical updatedLabelPrintHistorical = labelPrintHistoricalRepository
            .findById(labelPrintHistorical.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedLabelPrintHistorical are not directly saved in db
        em.detach(updatedLabelPrintHistorical);
        updatedLabelPrintHistorical
            .mrpController(UPDATED_MRP_CONTROLLER)
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .grade(UPDATED_GRADE)
            .labelText(UPDATED_LABEL_TEXT)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .sublotNumber(UPDATED_SUBLOT_NUMBER);
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(updatedLabelPrintHistorical);

        restLabelPrintHistoricalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, labelPrintHistoricalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isOk());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLabelPrintHistoricalToMatchAllProperties(updatedLabelPrintHistorical);
    }

    @Test
    @Transactional
    void putNonExistingLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, labelPrintHistoricalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(labelPrintHistoricalDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLabelPrintHistoricalWithPatch() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the labelPrintHistorical using partial update
        LabelPrintHistorical partialUpdatedLabelPrintHistorical = new LabelPrintHistorical();
        partialUpdatedLabelPrintHistorical.setId(labelPrintHistorical.getId());

        partialUpdatedLabelPrintHistorical
            .color(UPDATED_COLOR)
            .createdDate(UPDATED_CREATED_DATE)
            .labelText(UPDATED_LABEL_TEXT)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .sublotNumber(UPDATED_SUBLOT_NUMBER);

        restLabelPrintHistoricalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLabelPrintHistorical.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLabelPrintHistorical))
            )
            .andExpect(status().isOk());

        // Validate the LabelPrintHistorical in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLabelPrintHistoricalUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLabelPrintHistorical, labelPrintHistorical),
            getPersistedLabelPrintHistorical(labelPrintHistorical)
        );
    }

    @Test
    @Transactional
    void fullUpdateLabelPrintHistoricalWithPatch() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the labelPrintHistorical using partial update
        LabelPrintHistorical partialUpdatedLabelPrintHistorical = new LabelPrintHistorical();
        partialUpdatedLabelPrintHistorical.setId(labelPrintHistorical.getId());

        partialUpdatedLabelPrintHistorical
            .mrpController(UPDATED_MRP_CONTROLLER)
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .grade(UPDATED_GRADE)
            .labelText(UPDATED_LABEL_TEXT)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .sublotNumber(UPDATED_SUBLOT_NUMBER);

        restLabelPrintHistoricalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLabelPrintHistorical.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLabelPrintHistorical))
            )
            .andExpect(status().isOk());

        // Validate the LabelPrintHistorical in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLabelPrintHistoricalUpdatableFieldsEquals(
            partialUpdatedLabelPrintHistorical,
            getPersistedLabelPrintHistorical(partialUpdatedLabelPrintHistorical)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, labelPrintHistoricalDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLabelPrintHistorical() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        labelPrintHistorical.setId(longCount.incrementAndGet());

        // Create the LabelPrintHistorical
        LabelPrintHistoricalDTO labelPrintHistoricalDTO = labelPrintHistoricalMapper.toDto(labelPrintHistorical);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLabelPrintHistoricalMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(labelPrintHistoricalDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LabelPrintHistorical in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLabelPrintHistorical() throws Exception {
        // Initialize the database
        insertedLabelPrintHistorical = labelPrintHistoricalRepository.saveAndFlush(labelPrintHistorical);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the labelPrintHistorical
        restLabelPrintHistoricalMockMvc
            .perform(delete(ENTITY_API_URL_ID, labelPrintHistorical.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return labelPrintHistoricalRepository.count();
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

    protected LabelPrintHistorical getPersistedLabelPrintHistorical(LabelPrintHistorical labelPrintHistorical) {
        return labelPrintHistoricalRepository.findById(labelPrintHistorical.getId()).orElseThrow();
    }

    protected void assertPersistedLabelPrintHistoricalToMatchAllProperties(LabelPrintHistorical expectedLabelPrintHistorical) {
        assertLabelPrintHistoricalAllPropertiesEquals(
            expectedLabelPrintHistorical,
            getPersistedLabelPrintHistorical(expectedLabelPrintHistorical)
        );
    }

    protected void assertPersistedLabelPrintHistoricalToMatchUpdatableProperties(LabelPrintHistorical expectedLabelPrintHistorical) {
        assertLabelPrintHistoricalAllUpdatablePropertiesEquals(
            expectedLabelPrintHistorical,
            getPersistedLabelPrintHistorical(expectedLabelPrintHistorical)
        );
    }
}
