package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OrderInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrderInformation;
import com.ocmms.cmms.repository.OrderInformationRepository;
import com.ocmms.cmms.service.dto.OrderInformationDTO;
import com.ocmms.cmms.service.mapper.OrderInformationMapper;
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
 * Integration tests for the {@link OrderInformationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class OrderInformationResourceIT {

    private static final String DEFAULT_BARCODE_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_BARCODE_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR = "AAAAAAAAAA";
    private static final String UPDATED_COLOR = "BBBBBBBBBB";

    private static final String DEFAULT_GRADE = "AAAAAAAAAA";
    private static final String UPDATED_GRADE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_TEMPLATE = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_TEMPLATE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_URL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_URL = "BBBBBBBBBB";

    private static final String DEFAULT_MRP_CONTROLLER = "AAAAAAAAAA";
    private static final String UPDATED_MRP_CONTROLLER = "BBBBBBBBBB";

    private static final String DEFAULT_PROCESS_ORDER = "AAAAAAAAAA";
    private static final String UPDATED_PROCESS_ORDER = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_BATCH = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_BATCH = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL_DESC = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL_DESC = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_RECIPE_GROUP = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPE_GROUP_DESC = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP_DESC = "BBBBBBBBBB";

    private static final String DEFAULT_UOM = "AAAAAAAAAA";
    private static final String UPDATED_UOM = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/order-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OrderInformationRepository orderInformationRepository;

    @Autowired
    private OrderInformationMapper orderInformationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOrderInformationMockMvc;

    private OrderInformation orderInformation;

    private OrderInformation insertedOrderInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrderInformation createEntity() {
        return new OrderInformation()
            .barcodeMessage(DEFAULT_BARCODE_MESSAGE)
            .color(DEFAULT_COLOR)
            .grade(DEFAULT_GRADE)
            .labelTemplate(DEFAULT_LABEL_TEMPLATE)
            .labelUrl(DEFAULT_LABEL_URL)
            .mrpController(DEFAULT_MRP_CONTROLLER)
            .processOrder(DEFAULT_PROCESS_ORDER)
            .productBatch(DEFAULT_PRODUCT_BATCH)
            .productMaterial(DEFAULT_PRODUCT_MATERIAL)
            .productMaterialDesc(DEFAULT_PRODUCT_MATERIAL_DESC)
            .quantity(DEFAULT_QUANTITY)
            .recipeGroup(DEFAULT_RECIPE_GROUP)
            .recipeGroupDesc(DEFAULT_RECIPE_GROUP_DESC)
            .uom(DEFAULT_UOM);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrderInformation createUpdatedEntity() {
        return new OrderInformation()
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .grade(UPDATED_GRADE)
            .labelTemplate(UPDATED_LABEL_TEMPLATE)
            .labelUrl(UPDATED_LABEL_URL)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .quantity(UPDATED_QUANTITY)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .uom(UPDATED_UOM);
    }

    @BeforeEach
    void initTest() {
        orderInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOrderInformation != null) {
            orderInformationRepository.delete(insertedOrderInformation);
            insertedOrderInformation = null;
        }
    }

    @Test
    @Transactional
    void createOrderInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);
        var returnedOrderInformationDTO = om.readValue(
            restOrderInformationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(orderInformationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OrderInformationDTO.class
        );

        // Validate the OrderInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOrderInformation = orderInformationMapper.toEntity(returnedOrderInformationDTO);
        assertOrderInformationUpdatableFieldsEquals(returnedOrderInformation, getPersistedOrderInformation(returnedOrderInformation));

        insertedOrderInformation = returnedOrderInformation;
    }

    @Test
    @Transactional
    void createOrderInformationWithExistingId() throws Exception {
        // Create the OrderInformation with an existing ID
        orderInformation.setId(1L);
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrderInformationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(orderInformationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOrderInformations() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(orderInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].barcodeMessage").value(hasItem(DEFAULT_BARCODE_MESSAGE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].labelTemplate").value(hasItem(DEFAULT_LABEL_TEMPLATE)))
            .andExpect(jsonPath("$.[*].labelUrl").value(hasItem(DEFAULT_LABEL_URL)))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].uom").value(hasItem(DEFAULT_UOM)));
    }

    @Test
    @Transactional
    void getOrderInformation() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get the orderInformation
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, orderInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(orderInformation.getId().intValue()))
            .andExpect(jsonPath("$.barcodeMessage").value(DEFAULT_BARCODE_MESSAGE))
            .andExpect(jsonPath("$.color").value(DEFAULT_COLOR))
            .andExpect(jsonPath("$.grade").value(DEFAULT_GRADE))
            .andExpect(jsonPath("$.labelTemplate").value(DEFAULT_LABEL_TEMPLATE))
            .andExpect(jsonPath("$.labelUrl").value(DEFAULT_LABEL_URL))
            .andExpect(jsonPath("$.mrpController").value(DEFAULT_MRP_CONTROLLER))
            .andExpect(jsonPath("$.processOrder").value(DEFAULT_PROCESS_ORDER))
            .andExpect(jsonPath("$.productBatch").value(DEFAULT_PRODUCT_BATCH))
            .andExpect(jsonPath("$.productMaterial").value(DEFAULT_PRODUCT_MATERIAL))
            .andExpect(jsonPath("$.productMaterialDesc").value(DEFAULT_PRODUCT_MATERIAL_DESC))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.recipeGroup").value(DEFAULT_RECIPE_GROUP))
            .andExpect(jsonPath("$.recipeGroupDesc").value(DEFAULT_RECIPE_GROUP_DESC))
            .andExpect(jsonPath("$.uom").value(DEFAULT_UOM));
    }

    @Test
    @Transactional
    void getOrderInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        Long id = orderInformation.getId();

        defaultOrderInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOrderInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOrderInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByBarcodeMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where barcodeMessage equals to
        defaultOrderInformationFiltering(
            "barcodeMessage.equals=" + DEFAULT_BARCODE_MESSAGE,
            "barcodeMessage.equals=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByBarcodeMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where barcodeMessage in
        defaultOrderInformationFiltering(
            "barcodeMessage.in=" + DEFAULT_BARCODE_MESSAGE + "," + UPDATED_BARCODE_MESSAGE,
            "barcodeMessage.in=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByBarcodeMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where barcodeMessage is not null
        defaultOrderInformationFiltering("barcodeMessage.specified=true", "barcodeMessage.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByBarcodeMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where barcodeMessage contains
        defaultOrderInformationFiltering(
            "barcodeMessage.contains=" + DEFAULT_BARCODE_MESSAGE,
            "barcodeMessage.contains=" + UPDATED_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByBarcodeMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where barcodeMessage does not contain
        defaultOrderInformationFiltering(
            "barcodeMessage.doesNotContain=" + UPDATED_BARCODE_MESSAGE,
            "barcodeMessage.doesNotContain=" + DEFAULT_BARCODE_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByColorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where color equals to
        defaultOrderInformationFiltering("color.equals=" + DEFAULT_COLOR, "color.equals=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByColorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where color in
        defaultOrderInformationFiltering("color.in=" + DEFAULT_COLOR + "," + UPDATED_COLOR, "color.in=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByColorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where color is not null
        defaultOrderInformationFiltering("color.specified=true", "color.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByColorContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where color contains
        defaultOrderInformationFiltering("color.contains=" + DEFAULT_COLOR, "color.contains=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByColorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where color does not contain
        defaultOrderInformationFiltering("color.doesNotContain=" + UPDATED_COLOR, "color.doesNotContain=" + DEFAULT_COLOR);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByGradeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where grade equals to
        defaultOrderInformationFiltering("grade.equals=" + DEFAULT_GRADE, "grade.equals=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByGradeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where grade in
        defaultOrderInformationFiltering("grade.in=" + DEFAULT_GRADE + "," + UPDATED_GRADE, "grade.in=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByGradeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where grade is not null
        defaultOrderInformationFiltering("grade.specified=true", "grade.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByGradeContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where grade contains
        defaultOrderInformationFiltering("grade.contains=" + DEFAULT_GRADE, "grade.contains=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByGradeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where grade does not contain
        defaultOrderInformationFiltering("grade.doesNotContain=" + UPDATED_GRADE, "grade.doesNotContain=" + DEFAULT_GRADE);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelTemplateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelTemplate equals to
        defaultOrderInformationFiltering(
            "labelTemplate.equals=" + DEFAULT_LABEL_TEMPLATE,
            "labelTemplate.equals=" + UPDATED_LABEL_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelTemplateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelTemplate in
        defaultOrderInformationFiltering(
            "labelTemplate.in=" + DEFAULT_LABEL_TEMPLATE + "," + UPDATED_LABEL_TEMPLATE,
            "labelTemplate.in=" + UPDATED_LABEL_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelTemplateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelTemplate is not null
        defaultOrderInformationFiltering("labelTemplate.specified=true", "labelTemplate.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelTemplateContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelTemplate contains
        defaultOrderInformationFiltering(
            "labelTemplate.contains=" + DEFAULT_LABEL_TEMPLATE,
            "labelTemplate.contains=" + UPDATED_LABEL_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelTemplateNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelTemplate does not contain
        defaultOrderInformationFiltering(
            "labelTemplate.doesNotContain=" + UPDATED_LABEL_TEMPLATE,
            "labelTemplate.doesNotContain=" + DEFAULT_LABEL_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelUrl equals to
        defaultOrderInformationFiltering("labelUrl.equals=" + DEFAULT_LABEL_URL, "labelUrl.equals=" + UPDATED_LABEL_URL);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelUrl in
        defaultOrderInformationFiltering("labelUrl.in=" + DEFAULT_LABEL_URL + "," + UPDATED_LABEL_URL, "labelUrl.in=" + UPDATED_LABEL_URL);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelUrl is not null
        defaultOrderInformationFiltering("labelUrl.specified=true", "labelUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelUrl contains
        defaultOrderInformationFiltering("labelUrl.contains=" + DEFAULT_LABEL_URL, "labelUrl.contains=" + UPDATED_LABEL_URL);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByLabelUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where labelUrl does not contain
        defaultOrderInformationFiltering("labelUrl.doesNotContain=" + UPDATED_LABEL_URL, "labelUrl.doesNotContain=" + DEFAULT_LABEL_URL);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByMrpControllerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where mrpController equals to
        defaultOrderInformationFiltering(
            "mrpController.equals=" + DEFAULT_MRP_CONTROLLER,
            "mrpController.equals=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByMrpControllerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where mrpController in
        defaultOrderInformationFiltering(
            "mrpController.in=" + DEFAULT_MRP_CONTROLLER + "," + UPDATED_MRP_CONTROLLER,
            "mrpController.in=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByMrpControllerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where mrpController is not null
        defaultOrderInformationFiltering("mrpController.specified=true", "mrpController.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByMrpControllerContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where mrpController contains
        defaultOrderInformationFiltering(
            "mrpController.contains=" + DEFAULT_MRP_CONTROLLER,
            "mrpController.contains=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByMrpControllerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where mrpController does not contain
        defaultOrderInformationFiltering(
            "mrpController.doesNotContain=" + UPDATED_MRP_CONTROLLER,
            "mrpController.doesNotContain=" + DEFAULT_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProcessOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where processOrder equals to
        defaultOrderInformationFiltering("processOrder.equals=" + DEFAULT_PROCESS_ORDER, "processOrder.equals=" + UPDATED_PROCESS_ORDER);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProcessOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where processOrder in
        defaultOrderInformationFiltering(
            "processOrder.in=" + DEFAULT_PROCESS_ORDER + "," + UPDATED_PROCESS_ORDER,
            "processOrder.in=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProcessOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where processOrder is not null
        defaultOrderInformationFiltering("processOrder.specified=true", "processOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProcessOrderContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where processOrder contains
        defaultOrderInformationFiltering(
            "processOrder.contains=" + DEFAULT_PROCESS_ORDER,
            "processOrder.contains=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProcessOrderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where processOrder does not contain
        defaultOrderInformationFiltering(
            "processOrder.doesNotContain=" + UPDATED_PROCESS_ORDER,
            "processOrder.doesNotContain=" + DEFAULT_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductBatchIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productBatch equals to
        defaultOrderInformationFiltering("productBatch.equals=" + DEFAULT_PRODUCT_BATCH, "productBatch.equals=" + UPDATED_PRODUCT_BATCH);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductBatchIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productBatch in
        defaultOrderInformationFiltering(
            "productBatch.in=" + DEFAULT_PRODUCT_BATCH + "," + UPDATED_PRODUCT_BATCH,
            "productBatch.in=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductBatchIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productBatch is not null
        defaultOrderInformationFiltering("productBatch.specified=true", "productBatch.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductBatchContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productBatch contains
        defaultOrderInformationFiltering(
            "productBatch.contains=" + DEFAULT_PRODUCT_BATCH,
            "productBatch.contains=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductBatchNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productBatch does not contain
        defaultOrderInformationFiltering(
            "productBatch.doesNotContain=" + UPDATED_PRODUCT_BATCH,
            "productBatch.doesNotContain=" + DEFAULT_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterial equals to
        defaultOrderInformationFiltering(
            "productMaterial.equals=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.equals=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterial in
        defaultOrderInformationFiltering(
            "productMaterial.in=" + DEFAULT_PRODUCT_MATERIAL + "," + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.in=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterial is not null
        defaultOrderInformationFiltering("productMaterial.specified=true", "productMaterial.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterial contains
        defaultOrderInformationFiltering(
            "productMaterial.contains=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.contains=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterial does not contain
        defaultOrderInformationFiltering(
            "productMaterial.doesNotContain=" + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterialDesc equals to
        defaultOrderInformationFiltering(
            "productMaterialDesc.equals=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.equals=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterialDesc in
        defaultOrderInformationFiltering(
            "productMaterialDesc.in=" + DEFAULT_PRODUCT_MATERIAL_DESC + "," + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.in=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterialDesc is not null
        defaultOrderInformationFiltering("productMaterialDesc.specified=true", "productMaterialDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialDescContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterialDesc contains
        defaultOrderInformationFiltering(
            "productMaterialDesc.contains=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.contains=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByProductMaterialDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where productMaterialDesc does not contain
        defaultOrderInformationFiltering(
            "productMaterialDesc.doesNotContain=" + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity equals to
        defaultOrderInformationFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity in
        defaultOrderInformationFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity is not null
        defaultOrderInformationFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity is greater than or equal to
        defaultOrderInformationFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity is less than or equal to
        defaultOrderInformationFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity is less than
        defaultOrderInformationFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where quantity is greater than
        defaultOrderInformationFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroup equals to
        defaultOrderInformationFiltering("recipeGroup.equals=" + DEFAULT_RECIPE_GROUP, "recipeGroup.equals=" + UPDATED_RECIPE_GROUP);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroup in
        defaultOrderInformationFiltering(
            "recipeGroup.in=" + DEFAULT_RECIPE_GROUP + "," + UPDATED_RECIPE_GROUP,
            "recipeGroup.in=" + UPDATED_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroup is not null
        defaultOrderInformationFiltering("recipeGroup.specified=true", "recipeGroup.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroup contains
        defaultOrderInformationFiltering("recipeGroup.contains=" + DEFAULT_RECIPE_GROUP, "recipeGroup.contains=" + UPDATED_RECIPE_GROUP);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroup does not contain
        defaultOrderInformationFiltering(
            "recipeGroup.doesNotContain=" + UPDATED_RECIPE_GROUP,
            "recipeGroup.doesNotContain=" + DEFAULT_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroupDesc equals to
        defaultOrderInformationFiltering(
            "recipeGroupDesc.equals=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.equals=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroupDesc in
        defaultOrderInformationFiltering(
            "recipeGroupDesc.in=" + DEFAULT_RECIPE_GROUP_DESC + "," + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.in=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroupDesc is not null
        defaultOrderInformationFiltering("recipeGroupDesc.specified=true", "recipeGroupDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupDescContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroupDesc contains
        defaultOrderInformationFiltering(
            "recipeGroupDesc.contains=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.contains=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByRecipeGroupDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where recipeGroupDesc does not contain
        defaultOrderInformationFiltering(
            "recipeGroupDesc.doesNotContain=" + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.doesNotContain=" + DEFAULT_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllOrderInformationsByUomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where uom equals to
        defaultOrderInformationFiltering("uom.equals=" + DEFAULT_UOM, "uom.equals=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByUomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where uom in
        defaultOrderInformationFiltering("uom.in=" + DEFAULT_UOM + "," + UPDATED_UOM, "uom.in=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByUomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where uom is not null
        defaultOrderInformationFiltering("uom.specified=true", "uom.specified=false");
    }

    @Test
    @Transactional
    void getAllOrderInformationsByUomContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where uom contains
        defaultOrderInformationFiltering("uom.contains=" + DEFAULT_UOM, "uom.contains=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllOrderInformationsByUomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        // Get all the orderInformationList where uom does not contain
        defaultOrderInformationFiltering("uom.doesNotContain=" + UPDATED_UOM, "uom.doesNotContain=" + DEFAULT_UOM);
    }

    private void defaultOrderInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOrderInformationShouldBeFound(shouldBeFound);
        defaultOrderInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOrderInformationShouldBeFound(String filter) throws Exception {
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(orderInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].barcodeMessage").value(hasItem(DEFAULT_BARCODE_MESSAGE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].labelTemplate").value(hasItem(DEFAULT_LABEL_TEMPLATE)))
            .andExpect(jsonPath("$.[*].labelUrl").value(hasItem(DEFAULT_LABEL_URL)))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].uom").value(hasItem(DEFAULT_UOM)));

        // Check, that the count call also returns 1
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOrderInformationShouldNotBeFound(String filter) throws Exception {
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOrderInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOrderInformation() throws Exception {
        // Get the orderInformation
        restOrderInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOrderInformation() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the orderInformation
        OrderInformation updatedOrderInformation = orderInformationRepository.findById(orderInformation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOrderInformation are not directly saved in db
        em.detach(updatedOrderInformation);
        updatedOrderInformation
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .grade(UPDATED_GRADE)
            .labelTemplate(UPDATED_LABEL_TEMPLATE)
            .labelUrl(UPDATED_LABEL_URL)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .quantity(UPDATED_QUANTITY)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .uom(UPDATED_UOM);
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(updatedOrderInformation);

        restOrderInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, orderInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(orderInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOrderInformationToMatchAllProperties(updatedOrderInformation);
    }

    @Test
    @Transactional
    void putNonExistingOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, orderInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(orderInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(orderInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(orderInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOrderInformationWithPatch() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the orderInformation using partial update
        OrderInformation partialUpdatedOrderInformation = new OrderInformation();
        partialUpdatedOrderInformation.setId(orderInformation.getId());

        partialUpdatedOrderInformation
            .labelTemplate(UPDATED_LABEL_TEMPLATE)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .quantity(UPDATED_QUANTITY)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC);

        restOrderInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrderInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrderInformation))
            )
            .andExpect(status().isOk());

        // Validate the OrderInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrderInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOrderInformation, orderInformation),
            getPersistedOrderInformation(orderInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateOrderInformationWithPatch() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the orderInformation using partial update
        OrderInformation partialUpdatedOrderInformation = new OrderInformation();
        partialUpdatedOrderInformation.setId(orderInformation.getId());

        partialUpdatedOrderInformation
            .barcodeMessage(UPDATED_BARCODE_MESSAGE)
            .color(UPDATED_COLOR)
            .grade(UPDATED_GRADE)
            .labelTemplate(UPDATED_LABEL_TEMPLATE)
            .labelUrl(UPDATED_LABEL_URL)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .processOrder(UPDATED_PROCESS_ORDER)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .quantity(UPDATED_QUANTITY)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .uom(UPDATED_UOM);

        restOrderInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrderInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrderInformation))
            )
            .andExpect(status().isOk());

        // Validate the OrderInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrderInformationUpdatableFieldsEquals(
            partialUpdatedOrderInformation,
            getPersistedOrderInformation(partialUpdatedOrderInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, orderInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(orderInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(orderInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOrderInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        orderInformation.setId(longCount.incrementAndGet());

        // Create the OrderInformation
        OrderInformationDTO orderInformationDTO = orderInformationMapper.toDto(orderInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrderInformationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(orderInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrderInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOrderInformation() throws Exception {
        // Initialize the database
        insertedOrderInformation = orderInformationRepository.saveAndFlush(orderInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the orderInformation
        restOrderInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, orderInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return orderInformationRepository.count();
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

    protected OrderInformation getPersistedOrderInformation(OrderInformation orderInformation) {
        return orderInformationRepository.findById(orderInformation.getId()).orElseThrow();
    }

    protected void assertPersistedOrderInformationToMatchAllProperties(OrderInformation expectedOrderInformation) {
        assertOrderInformationAllPropertiesEquals(expectedOrderInformation, getPersistedOrderInformation(expectedOrderInformation));
    }

    protected void assertPersistedOrderInformationToMatchUpdatableProperties(OrderInformation expectedOrderInformation) {
        assertOrderInformationAllUpdatablePropertiesEquals(
            expectedOrderInformation,
            getPersistedOrderInformation(expectedOrderInformation)
        );
    }
}
