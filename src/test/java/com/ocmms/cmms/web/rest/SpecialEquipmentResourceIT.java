package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SpecialEquipmentAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SpecialEquipment;
import com.ocmms.cmms.domain.enumeration.EquipmentStatus;
import com.ocmms.cmms.repository.SpecialEquipmentRepository;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import com.ocmms.cmms.service.mapper.SpecialEquipmentMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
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
 * Integration tests for the {@link SpecialEquipmentResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SpecialEquipmentResourceIT {

    private static final LocalDate DEFAULT_BUILD_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_BUILD_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_BUILD_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_BUILD_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_BUILD_UNIT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_BUILD_UNIT_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_BUILD_UNIT_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_UNIT_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_DES_USE_DATE = 1;
    private static final Integer UPDATED_DES_USE_DATE = 2;
    private static final Integer SMALLER_DES_USE_DATE = 1 - 1;

    private static final LocalDate DEFAULT_DESIGN_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DESIGN_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DESIGN_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_DESIGN_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_DESIGN_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESIGN_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DESIGN_UNIT_NAME = "BBBBBBBBBB";

    private static final Instant DEFAULT_DISPOSED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DISPOSED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_EQUIPMENT_CATEGORY = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_CATEGORY = "BBBBBBBBBB";

    private static final String DEFAULT_EQUIPMENT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_EQUIPMENT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EQUIPMENT_REG_CODE = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_REG_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_EQUIPMENT_RET_CODE = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_RET_CODE = "BBBBBBBBBB";

    private static final EquipmentStatus DEFAULT_EQUIPMENT_STATUS = EquipmentStatus.OFFLINE;
    private static final EquipmentStatus UPDATED_EQUIPMENT_STATUS = EquipmentStatus.STARTING;

    private static final String DEFAULT_EQUIPMENT_TYPE = "AAAA";
    private static final String UPDATED_EQUIPMENT_TYPE = "BBBB";

    private static final String DEFAULT_EQUIPMENT_VARIETY = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_VARIETY = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_INS_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INS_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_INS_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_INS_ORG = "AAAAAAAAAA";
    private static final String UPDATED_INS_ORG = "BBBBBBBBBB";

    private static final String DEFAULT_INS_ORG_NAME = "AAAAAAAAAA";
    private static final String UPDATED_INS_ORG_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_INS_ORG_NUM = "AAAAAAAAAA";
    private static final String UPDATED_INS_ORG_NUM = "BBBBBBBBBB";

    private static final String DEFAULT_INS_ORG_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_INS_ORG_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_INS_REP_NUM = "AAAAAAAAAA";
    private static final String UPDATED_INS_REP_NUM = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_MAN_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MAN_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_MAN_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_MAN_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_MAN_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_MAN_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_MAN_UNIT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_MNU_INS_ORG_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_MNU_INS_ORG_UNIT_CODE = "BBBBBBBBBB";

    private static final Instant DEFAULT_ON_SERVICE_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ON_SERVICE_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_PRO_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PRO_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_PROD_NUM = "AAAAAAAAAA";
    private static final String UPDATED_PROD_NUM = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_REP_UNIT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_REP_UNIT_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_REP_UNIT_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_REP_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_REP_UNIT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_SAFETY_LEVEL = "AAAAAAAAAA";
    private static final String UPDATED_SAFETY_LEVEL = "BBBBBBBBBB";

    private static final String DEFAULT_TEST_LIC_NUM = "AAAAAAAAAA";
    private static final String UPDATED_TEST_LIC_NUM = "BBBBBBBBBB";

    private static final String DEFAULT_TEST_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_TEST_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_TEST_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_TEST_UNIT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE_SPEC = "AAAAAAAAAA";
    private static final String UPDATED_TYPE_SPEC = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_USE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_USE_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_USE_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_USE_REG_NUM = "AAAAAAAAAA";
    private static final String UPDATED_USE_REG_NUM = "BBBBBBBBBB";

    private static final String DEFAULT_USE_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_USE_STATUS = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_USE_STATUS_UPDATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_USE_STATUS_UPDATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_USE_STATUS_UPDATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_USE_UNIT_ADDR = "AAAAAAAAAA";
    private static final String UPDATED_USE_UNIT_ADDR = "BBBBBBBBBB";

    private static final String DEFAULT_USE_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_USE_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_USE_UNIT_NUM = "AAAAAAAAAA";
    private static final String UPDATED_USE_UNIT_NUM = "BBBBBBBBBB";

    private static final String DEFAULT_USE_UNIT_SITE_ADDR = "AAAAAAAAAA";
    private static final String UPDATED_USE_UNIT_SITE_ADDR = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/special-equipments";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SpecialEquipmentRepository specialEquipmentRepository;

    @Autowired
    private SpecialEquipmentMapper specialEquipmentMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSpecialEquipmentMockMvc;

    private SpecialEquipment specialEquipment;

    private SpecialEquipment insertedSpecialEquipment;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SpecialEquipment createEntity() {
        return new SpecialEquipment()
            .buildDate(DEFAULT_BUILD_DATE)
            .buildUnitName(DEFAULT_BUILD_UNIT_NAME)
            .buildUnitUnitCode(DEFAULT_BUILD_UNIT_UNIT_CODE)
            .unitName(DEFAULT_UNIT_NAME)
            .desUseDate(DEFAULT_DES_USE_DATE)
            .designDate(DEFAULT_DESIGN_DATE)
            .designUnitCode(DEFAULT_DESIGN_UNIT_CODE)
            .designUnitName(DEFAULT_DESIGN_UNIT_NAME)
            .disposedDate(DEFAULT_DISPOSED_DATE)
            .equipmentCategory(DEFAULT_EQUIPMENT_CATEGORY)
            .equipmentCode(DEFAULT_EQUIPMENT_CODE)
            .equipmentName(DEFAULT_EQUIPMENT_NAME)
            .equipmentRegCode(DEFAULT_EQUIPMENT_REG_CODE)
            .equipmentRetCode(DEFAULT_EQUIPMENT_RET_CODE)
            .equipmentStatus(DEFAULT_EQUIPMENT_STATUS)
            .equipmentType(DEFAULT_EQUIPMENT_TYPE)
            .equipmentVariety(DEFAULT_EQUIPMENT_VARIETY)
            .insDate(DEFAULT_INS_DATE)
            .insOrg(DEFAULT_INS_ORG)
            .insOrgName(DEFAULT_INS_ORG_NAME)
            .insOrgNum(DEFAULT_INS_ORG_NUM)
            .insOrgUnitCode(DEFAULT_INS_ORG_UNIT_CODE)
            .insRepNum(DEFAULT_INS_REP_NUM)
            .manDate(DEFAULT_MAN_DATE)
            .manUnitCode(DEFAULT_MAN_UNIT_CODE)
            .manUnitName(DEFAULT_MAN_UNIT_NAME)
            .memo(DEFAULT_MEMO)
            .mnuInsOrgUnitCode(DEFAULT_MNU_INS_ORG_UNIT_CODE)
            .onServiceDate(DEFAULT_ON_SERVICE_DATE)
            .proUnitCode(DEFAULT_PRO_UNIT_CODE)
            .prodNum(DEFAULT_PROD_NUM)
            .repUnitDate(DEFAULT_REP_UNIT_DATE)
            .repUnitName(DEFAULT_REP_UNIT_NAME)
            .safetyLevel(DEFAULT_SAFETY_LEVEL)
            .testLicNum(DEFAULT_TEST_LIC_NUM)
            .testUnitCode(DEFAULT_TEST_UNIT_CODE)
            .testUnitName(DEFAULT_TEST_UNIT_NAME)
            .typeSpec(DEFAULT_TYPE_SPEC)
            .useDate(DEFAULT_USE_DATE)
            .useRegNum(DEFAULT_USE_REG_NUM)
            .useStatus(DEFAULT_USE_STATUS)
            .useStatusUpdate(DEFAULT_USE_STATUS_UPDATE)
            .useUnitAddr(DEFAULT_USE_UNIT_ADDR)
            .useUnitCode(DEFAULT_USE_UNIT_CODE)
            .useUnitNum(DEFAULT_USE_UNIT_NUM)
            .useUnitSiteAddr(DEFAULT_USE_UNIT_SITE_ADDR);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SpecialEquipment createUpdatedEntity() {
        return new SpecialEquipment()
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .designDate(UPDATED_DESIGN_DATE)
            .designUnitCode(UPDATED_DESIGN_UNIT_CODE)
            .designUnitName(UPDATED_DESIGN_UNIT_NAME)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .equipmentCategory(UPDATED_EQUIPMENT_CATEGORY)
            .equipmentCode(UPDATED_EQUIPMENT_CODE)
            .equipmentName(UPDATED_EQUIPMENT_NAME)
            .equipmentRegCode(UPDATED_EQUIPMENT_REG_CODE)
            .equipmentRetCode(UPDATED_EQUIPMENT_RET_CODE)
            .equipmentStatus(UPDATED_EQUIPMENT_STATUS)
            .equipmentType(UPDATED_EQUIPMENT_TYPE)
            .equipmentVariety(UPDATED_EQUIPMENT_VARIETY)
            .insDate(UPDATED_INS_DATE)
            .insOrg(UPDATED_INS_ORG)
            .insOrgName(UPDATED_INS_ORG_NAME)
            .insOrgNum(UPDATED_INS_ORG_NUM)
            .insOrgUnitCode(UPDATED_INS_ORG_UNIT_CODE)
            .insRepNum(UPDATED_INS_REP_NUM)
            .manDate(UPDATED_MAN_DATE)
            .manUnitCode(UPDATED_MAN_UNIT_CODE)
            .manUnitName(UPDATED_MAN_UNIT_NAME)
            .memo(UPDATED_MEMO)
            .mnuInsOrgUnitCode(UPDATED_MNU_INS_ORG_UNIT_CODE)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .proUnitCode(UPDATED_PRO_UNIT_CODE)
            .prodNum(UPDATED_PROD_NUM)
            .repUnitDate(UPDATED_REP_UNIT_DATE)
            .repUnitName(UPDATED_REP_UNIT_NAME)
            .safetyLevel(UPDATED_SAFETY_LEVEL)
            .testLicNum(UPDATED_TEST_LIC_NUM)
            .testUnitCode(UPDATED_TEST_UNIT_CODE)
            .testUnitName(UPDATED_TEST_UNIT_NAME)
            .typeSpec(UPDATED_TYPE_SPEC)
            .useDate(UPDATED_USE_DATE)
            .useRegNum(UPDATED_USE_REG_NUM)
            .useStatus(UPDATED_USE_STATUS)
            .useStatusUpdate(UPDATED_USE_STATUS_UPDATE)
            .useUnitAddr(UPDATED_USE_UNIT_ADDR)
            .useUnitCode(UPDATED_USE_UNIT_CODE)
            .useUnitNum(UPDATED_USE_UNIT_NUM)
            .useUnitSiteAddr(UPDATED_USE_UNIT_SITE_ADDR);
    }

    @BeforeEach
    void initTest() {
        specialEquipment = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSpecialEquipment != null) {
            specialEquipmentRepository.delete(insertedSpecialEquipment);
            insertedSpecialEquipment = null;
        }
    }

    @Test
    @Transactional
    void createSpecialEquipment() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);
        var returnedSpecialEquipmentDTO = om.readValue(
            restSpecialEquipmentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SpecialEquipmentDTO.class
        );

        // Validate the SpecialEquipment in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSpecialEquipment = specialEquipmentMapper.toEntity(returnedSpecialEquipmentDTO);
        assertSpecialEquipmentUpdatableFieldsEquals(returnedSpecialEquipment, getPersistedSpecialEquipment(returnedSpecialEquipment));

        insertedSpecialEquipment = returnedSpecialEquipment;
    }

    @Test
    @Transactional
    void createSpecialEquipmentWithExistingId() throws Exception {
        // Create the SpecialEquipment with an existing ID
        specialEquipment.setId(1L);
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSpecialEquipmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllSpecialEquipments() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(specialEquipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].buildDate").value(hasItem(DEFAULT_BUILD_DATE.toString())))
            .andExpect(jsonPath("$.[*].buildUnitName").value(hasItem(DEFAULT_BUILD_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].buildUnitUnitCode").value(hasItem(DEFAULT_BUILD_UNIT_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].unitName").value(hasItem(DEFAULT_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].desUseDate").value(hasItem(DEFAULT_DES_USE_DATE)))
            .andExpect(jsonPath("$.[*].designDate").value(hasItem(DEFAULT_DESIGN_DATE.toString())))
            .andExpect(jsonPath("$.[*].designUnitCode").value(hasItem(DEFAULT_DESIGN_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].designUnitName").value(hasItem(DEFAULT_DESIGN_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].equipmentCategory").value(hasItem(DEFAULT_EQUIPMENT_CATEGORY)))
            .andExpect(jsonPath("$.[*].equipmentCode").value(hasItem(DEFAULT_EQUIPMENT_CODE)))
            .andExpect(jsonPath("$.[*].equipmentName").value(hasItem(DEFAULT_EQUIPMENT_NAME)))
            .andExpect(jsonPath("$.[*].equipmentRegCode").value(hasItem(DEFAULT_EQUIPMENT_REG_CODE)))
            .andExpect(jsonPath("$.[*].equipmentRetCode").value(hasItem(DEFAULT_EQUIPMENT_RET_CODE)))
            .andExpect(jsonPath("$.[*].equipmentStatus").value(hasItem(DEFAULT_EQUIPMENT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].equipmentType").value(hasItem(DEFAULT_EQUIPMENT_TYPE)))
            .andExpect(jsonPath("$.[*].equipmentVariety").value(hasItem(DEFAULT_EQUIPMENT_VARIETY)))
            .andExpect(jsonPath("$.[*].insDate").value(hasItem(DEFAULT_INS_DATE.toString())))
            .andExpect(jsonPath("$.[*].insOrg").value(hasItem(DEFAULT_INS_ORG)))
            .andExpect(jsonPath("$.[*].insOrgName").value(hasItem(DEFAULT_INS_ORG_NAME)))
            .andExpect(jsonPath("$.[*].insOrgNum").value(hasItem(DEFAULT_INS_ORG_NUM)))
            .andExpect(jsonPath("$.[*].insOrgUnitCode").value(hasItem(DEFAULT_INS_ORG_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].insRepNum").value(hasItem(DEFAULT_INS_REP_NUM)))
            .andExpect(jsonPath("$.[*].manDate").value(hasItem(DEFAULT_MAN_DATE.toString())))
            .andExpect(jsonPath("$.[*].manUnitCode").value(hasItem(DEFAULT_MAN_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].manUnitName").value(hasItem(DEFAULT_MAN_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].mnuInsOrgUnitCode").value(hasItem(DEFAULT_MNU_INS_ORG_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].onServiceDate").value(hasItem(DEFAULT_ON_SERVICE_DATE.toString())))
            .andExpect(jsonPath("$.[*].proUnitCode").value(hasItem(DEFAULT_PRO_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].prodNum").value(hasItem(DEFAULT_PROD_NUM)))
            .andExpect(jsonPath("$.[*].repUnitDate").value(hasItem(DEFAULT_REP_UNIT_DATE.toString())))
            .andExpect(jsonPath("$.[*].repUnitName").value(hasItem(DEFAULT_REP_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].safetyLevel").value(hasItem(DEFAULT_SAFETY_LEVEL)))
            .andExpect(jsonPath("$.[*].testLicNum").value(hasItem(DEFAULT_TEST_LIC_NUM)))
            .andExpect(jsonPath("$.[*].testUnitCode").value(hasItem(DEFAULT_TEST_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].testUnitName").value(hasItem(DEFAULT_TEST_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].typeSpec").value(hasItem(DEFAULT_TYPE_SPEC)))
            .andExpect(jsonPath("$.[*].useDate").value(hasItem(DEFAULT_USE_DATE.toString())))
            .andExpect(jsonPath("$.[*].useRegNum").value(hasItem(DEFAULT_USE_REG_NUM)))
            .andExpect(jsonPath("$.[*].useStatus").value(hasItem(DEFAULT_USE_STATUS)))
            .andExpect(jsonPath("$.[*].useStatusUpdate").value(hasItem(DEFAULT_USE_STATUS_UPDATE.toString())))
            .andExpect(jsonPath("$.[*].useUnitAddr").value(hasItem(DEFAULT_USE_UNIT_ADDR)))
            .andExpect(jsonPath("$.[*].useUnitCode").value(hasItem(DEFAULT_USE_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].useUnitNum").value(hasItem(DEFAULT_USE_UNIT_NUM)))
            .andExpect(jsonPath("$.[*].useUnitSiteAddr").value(hasItem(DEFAULT_USE_UNIT_SITE_ADDR)));
    }

    @Test
    @Transactional
    void getSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get the specialEquipment
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL_ID, specialEquipment.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(specialEquipment.getId().intValue()))
            .andExpect(jsonPath("$.buildDate").value(DEFAULT_BUILD_DATE.toString()))
            .andExpect(jsonPath("$.buildUnitName").value(DEFAULT_BUILD_UNIT_NAME))
            .andExpect(jsonPath("$.buildUnitUnitCode").value(DEFAULT_BUILD_UNIT_UNIT_CODE))
            .andExpect(jsonPath("$.unitName").value(DEFAULT_UNIT_NAME))
            .andExpect(jsonPath("$.desUseDate").value(DEFAULT_DES_USE_DATE))
            .andExpect(jsonPath("$.designDate").value(DEFAULT_DESIGN_DATE.toString()))
            .andExpect(jsonPath("$.designUnitCode").value(DEFAULT_DESIGN_UNIT_CODE))
            .andExpect(jsonPath("$.designUnitName").value(DEFAULT_DESIGN_UNIT_NAME))
            .andExpect(jsonPath("$.disposedDate").value(DEFAULT_DISPOSED_DATE.toString()))
            .andExpect(jsonPath("$.equipmentCategory").value(DEFAULT_EQUIPMENT_CATEGORY))
            .andExpect(jsonPath("$.equipmentCode").value(DEFAULT_EQUIPMENT_CODE))
            .andExpect(jsonPath("$.equipmentName").value(DEFAULT_EQUIPMENT_NAME))
            .andExpect(jsonPath("$.equipmentRegCode").value(DEFAULT_EQUIPMENT_REG_CODE))
            .andExpect(jsonPath("$.equipmentRetCode").value(DEFAULT_EQUIPMENT_RET_CODE))
            .andExpect(jsonPath("$.equipmentStatus").value(DEFAULT_EQUIPMENT_STATUS.toString()))
            .andExpect(jsonPath("$.equipmentType").value(DEFAULT_EQUIPMENT_TYPE))
            .andExpect(jsonPath("$.equipmentVariety").value(DEFAULT_EQUIPMENT_VARIETY))
            .andExpect(jsonPath("$.insDate").value(DEFAULT_INS_DATE.toString()))
            .andExpect(jsonPath("$.insOrg").value(DEFAULT_INS_ORG))
            .andExpect(jsonPath("$.insOrgName").value(DEFAULT_INS_ORG_NAME))
            .andExpect(jsonPath("$.insOrgNum").value(DEFAULT_INS_ORG_NUM))
            .andExpect(jsonPath("$.insOrgUnitCode").value(DEFAULT_INS_ORG_UNIT_CODE))
            .andExpect(jsonPath("$.insRepNum").value(DEFAULT_INS_REP_NUM))
            .andExpect(jsonPath("$.manDate").value(DEFAULT_MAN_DATE.toString()))
            .andExpect(jsonPath("$.manUnitCode").value(DEFAULT_MAN_UNIT_CODE))
            .andExpect(jsonPath("$.manUnitName").value(DEFAULT_MAN_UNIT_NAME))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.mnuInsOrgUnitCode").value(DEFAULT_MNU_INS_ORG_UNIT_CODE))
            .andExpect(jsonPath("$.onServiceDate").value(DEFAULT_ON_SERVICE_DATE.toString()))
            .andExpect(jsonPath("$.proUnitCode").value(DEFAULT_PRO_UNIT_CODE))
            .andExpect(jsonPath("$.prodNum").value(DEFAULT_PROD_NUM))
            .andExpect(jsonPath("$.repUnitDate").value(DEFAULT_REP_UNIT_DATE.toString()))
            .andExpect(jsonPath("$.repUnitName").value(DEFAULT_REP_UNIT_NAME))
            .andExpect(jsonPath("$.safetyLevel").value(DEFAULT_SAFETY_LEVEL))
            .andExpect(jsonPath("$.testLicNum").value(DEFAULT_TEST_LIC_NUM))
            .andExpect(jsonPath("$.testUnitCode").value(DEFAULT_TEST_UNIT_CODE))
            .andExpect(jsonPath("$.testUnitName").value(DEFAULT_TEST_UNIT_NAME))
            .andExpect(jsonPath("$.typeSpec").value(DEFAULT_TYPE_SPEC))
            .andExpect(jsonPath("$.useDate").value(DEFAULT_USE_DATE.toString()))
            .andExpect(jsonPath("$.useRegNum").value(DEFAULT_USE_REG_NUM))
            .andExpect(jsonPath("$.useStatus").value(DEFAULT_USE_STATUS))
            .andExpect(jsonPath("$.useStatusUpdate").value(DEFAULT_USE_STATUS_UPDATE.toString()))
            .andExpect(jsonPath("$.useUnitAddr").value(DEFAULT_USE_UNIT_ADDR))
            .andExpect(jsonPath("$.useUnitCode").value(DEFAULT_USE_UNIT_CODE))
            .andExpect(jsonPath("$.useUnitNum").value(DEFAULT_USE_UNIT_NUM))
            .andExpect(jsonPath("$.useUnitSiteAddr").value(DEFAULT_USE_UNIT_SITE_ADDR));
    }

    @Test
    @Transactional
    void getSpecialEquipmentsByIdFiltering() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        Long id = specialEquipment.getId();

        defaultSpecialEquipmentFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSpecialEquipmentFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSpecialEquipmentFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate equals to
        defaultSpecialEquipmentFiltering("buildDate.equals=" + DEFAULT_BUILD_DATE, "buildDate.equals=" + UPDATED_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate in
        defaultSpecialEquipmentFiltering(
            "buildDate.in=" + DEFAULT_BUILD_DATE + "," + UPDATED_BUILD_DATE,
            "buildDate.in=" + UPDATED_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is not null
        defaultSpecialEquipmentFiltering("buildDate.specified=true", "buildDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "buildDate.greaterThanOrEqual=" + DEFAULT_BUILD_DATE,
            "buildDate.greaterThanOrEqual=" + UPDATED_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "buildDate.lessThanOrEqual=" + DEFAULT_BUILD_DATE,
            "buildDate.lessThanOrEqual=" + SMALLER_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is less than
        defaultSpecialEquipmentFiltering("buildDate.lessThan=" + UPDATED_BUILD_DATE, "buildDate.lessThan=" + DEFAULT_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is greater than
        defaultSpecialEquipmentFiltering("buildDate.greaterThan=" + SMALLER_BUILD_DATE, "buildDate.greaterThan=" + DEFAULT_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName equals to
        defaultSpecialEquipmentFiltering(
            "buildUnitName.equals=" + DEFAULT_BUILD_UNIT_NAME,
            "buildUnitName.equals=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName in
        defaultSpecialEquipmentFiltering(
            "buildUnitName.in=" + DEFAULT_BUILD_UNIT_NAME + "," + UPDATED_BUILD_UNIT_NAME,
            "buildUnitName.in=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName is not null
        defaultSpecialEquipmentFiltering("buildUnitName.specified=true", "buildUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName contains
        defaultSpecialEquipmentFiltering(
            "buildUnitName.contains=" + DEFAULT_BUILD_UNIT_NAME,
            "buildUnitName.contains=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "buildUnitName.doesNotContain=" + UPDATED_BUILD_UNIT_NAME,
            "buildUnitName.doesNotContain=" + DEFAULT_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode equals to
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.equals=" + DEFAULT_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.equals=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode in
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.in=" + DEFAULT_BUILD_UNIT_UNIT_CODE + "," + UPDATED_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.in=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode is not null
        defaultSpecialEquipmentFiltering("buildUnitUnitCode.specified=true", "buildUnitUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode contains
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.contains=" + DEFAULT_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.contains=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.doesNotContain=" + UPDATED_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.doesNotContain=" + DEFAULT_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName equals to
        defaultSpecialEquipmentFiltering("unitName.equals=" + DEFAULT_UNIT_NAME, "unitName.equals=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName in
        defaultSpecialEquipmentFiltering("unitName.in=" + DEFAULT_UNIT_NAME + "," + UPDATED_UNIT_NAME, "unitName.in=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName is not null
        defaultSpecialEquipmentFiltering("unitName.specified=true", "unitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName contains
        defaultSpecialEquipmentFiltering("unitName.contains=" + DEFAULT_UNIT_NAME, "unitName.contains=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName does not contain
        defaultSpecialEquipmentFiltering("unitName.doesNotContain=" + UPDATED_UNIT_NAME, "unitName.doesNotContain=" + DEFAULT_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate equals to
        defaultSpecialEquipmentFiltering("desUseDate.equals=" + DEFAULT_DES_USE_DATE, "desUseDate.equals=" + UPDATED_DES_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate in
        defaultSpecialEquipmentFiltering(
            "desUseDate.in=" + DEFAULT_DES_USE_DATE + "," + UPDATED_DES_USE_DATE,
            "desUseDate.in=" + UPDATED_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is not null
        defaultSpecialEquipmentFiltering("desUseDate.specified=true", "desUseDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "desUseDate.greaterThanOrEqual=" + DEFAULT_DES_USE_DATE,
            "desUseDate.greaterThanOrEqual=" + UPDATED_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "desUseDate.lessThanOrEqual=" + DEFAULT_DES_USE_DATE,
            "desUseDate.lessThanOrEqual=" + SMALLER_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is less than
        defaultSpecialEquipmentFiltering("desUseDate.lessThan=" + UPDATED_DES_USE_DATE, "desUseDate.lessThan=" + DEFAULT_DES_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is greater than
        defaultSpecialEquipmentFiltering(
            "desUseDate.greaterThan=" + SMALLER_DES_USE_DATE,
            "desUseDate.greaterThan=" + DEFAULT_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate equals to
        defaultSpecialEquipmentFiltering("designDate.equals=" + DEFAULT_DESIGN_DATE, "designDate.equals=" + UPDATED_DESIGN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate in
        defaultSpecialEquipmentFiltering(
            "designDate.in=" + DEFAULT_DESIGN_DATE + "," + UPDATED_DESIGN_DATE,
            "designDate.in=" + UPDATED_DESIGN_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate is not null
        defaultSpecialEquipmentFiltering("designDate.specified=true", "designDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "designDate.greaterThanOrEqual=" + DEFAULT_DESIGN_DATE,
            "designDate.greaterThanOrEqual=" + UPDATED_DESIGN_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "designDate.lessThanOrEqual=" + DEFAULT_DESIGN_DATE,
            "designDate.lessThanOrEqual=" + SMALLER_DESIGN_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate is less than
        defaultSpecialEquipmentFiltering("designDate.lessThan=" + UPDATED_DESIGN_DATE, "designDate.lessThan=" + DEFAULT_DESIGN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designDate is greater than
        defaultSpecialEquipmentFiltering("designDate.greaterThan=" + SMALLER_DESIGN_DATE, "designDate.greaterThan=" + DEFAULT_DESIGN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitCode equals to
        defaultSpecialEquipmentFiltering(
            "designUnitCode.equals=" + DEFAULT_DESIGN_UNIT_CODE,
            "designUnitCode.equals=" + UPDATED_DESIGN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitCode in
        defaultSpecialEquipmentFiltering(
            "designUnitCode.in=" + DEFAULT_DESIGN_UNIT_CODE + "," + UPDATED_DESIGN_UNIT_CODE,
            "designUnitCode.in=" + UPDATED_DESIGN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitCode is not null
        defaultSpecialEquipmentFiltering("designUnitCode.specified=true", "designUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitCode contains
        defaultSpecialEquipmentFiltering(
            "designUnitCode.contains=" + DEFAULT_DESIGN_UNIT_CODE,
            "designUnitCode.contains=" + UPDATED_DESIGN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "designUnitCode.doesNotContain=" + UPDATED_DESIGN_UNIT_CODE,
            "designUnitCode.doesNotContain=" + DEFAULT_DESIGN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitName equals to
        defaultSpecialEquipmentFiltering(
            "designUnitName.equals=" + DEFAULT_DESIGN_UNIT_NAME,
            "designUnitName.equals=" + UPDATED_DESIGN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitName in
        defaultSpecialEquipmentFiltering(
            "designUnitName.in=" + DEFAULT_DESIGN_UNIT_NAME + "," + UPDATED_DESIGN_UNIT_NAME,
            "designUnitName.in=" + UPDATED_DESIGN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitName is not null
        defaultSpecialEquipmentFiltering("designUnitName.specified=true", "designUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitName contains
        defaultSpecialEquipmentFiltering(
            "designUnitName.contains=" + DEFAULT_DESIGN_UNIT_NAME,
            "designUnitName.contains=" + UPDATED_DESIGN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesignUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where designUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "designUnitName.doesNotContain=" + UPDATED_DESIGN_UNIT_NAME,
            "designUnitName.doesNotContain=" + DEFAULT_DESIGN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDisposedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where disposedDate equals to
        defaultSpecialEquipmentFiltering("disposedDate.equals=" + DEFAULT_DISPOSED_DATE, "disposedDate.equals=" + UPDATED_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDisposedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where disposedDate in
        defaultSpecialEquipmentFiltering(
            "disposedDate.in=" + DEFAULT_DISPOSED_DATE + "," + UPDATED_DISPOSED_DATE,
            "disposedDate.in=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDisposedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where disposedDate is not null
        defaultSpecialEquipmentFiltering("disposedDate.specified=true", "disposedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCategory equals to
        defaultSpecialEquipmentFiltering(
            "equipmentCategory.equals=" + DEFAULT_EQUIPMENT_CATEGORY,
            "equipmentCategory.equals=" + UPDATED_EQUIPMENT_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCategory in
        defaultSpecialEquipmentFiltering(
            "equipmentCategory.in=" + DEFAULT_EQUIPMENT_CATEGORY + "," + UPDATED_EQUIPMENT_CATEGORY,
            "equipmentCategory.in=" + UPDATED_EQUIPMENT_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCategory is not null
        defaultSpecialEquipmentFiltering("equipmentCategory.specified=true", "equipmentCategory.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCategoryContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCategory contains
        defaultSpecialEquipmentFiltering(
            "equipmentCategory.contains=" + DEFAULT_EQUIPMENT_CATEGORY,
            "equipmentCategory.contains=" + UPDATED_EQUIPMENT_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCategoryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCategory does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentCategory.doesNotContain=" + UPDATED_EQUIPMENT_CATEGORY,
            "equipmentCategory.doesNotContain=" + DEFAULT_EQUIPMENT_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCode equals to
        defaultSpecialEquipmentFiltering(
            "equipmentCode.equals=" + DEFAULT_EQUIPMENT_CODE,
            "equipmentCode.equals=" + UPDATED_EQUIPMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCode in
        defaultSpecialEquipmentFiltering(
            "equipmentCode.in=" + DEFAULT_EQUIPMENT_CODE + "," + UPDATED_EQUIPMENT_CODE,
            "equipmentCode.in=" + UPDATED_EQUIPMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCode is not null
        defaultSpecialEquipmentFiltering("equipmentCode.specified=true", "equipmentCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCode contains
        defaultSpecialEquipmentFiltering(
            "equipmentCode.contains=" + DEFAULT_EQUIPMENT_CODE,
            "equipmentCode.contains=" + UPDATED_EQUIPMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentCode does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentCode.doesNotContain=" + UPDATED_EQUIPMENT_CODE,
            "equipmentCode.doesNotContain=" + DEFAULT_EQUIPMENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentName equals to
        defaultSpecialEquipmentFiltering(
            "equipmentName.equals=" + DEFAULT_EQUIPMENT_NAME,
            "equipmentName.equals=" + UPDATED_EQUIPMENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentName in
        defaultSpecialEquipmentFiltering(
            "equipmentName.in=" + DEFAULT_EQUIPMENT_NAME + "," + UPDATED_EQUIPMENT_NAME,
            "equipmentName.in=" + UPDATED_EQUIPMENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentName is not null
        defaultSpecialEquipmentFiltering("equipmentName.specified=true", "equipmentName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentName contains
        defaultSpecialEquipmentFiltering(
            "equipmentName.contains=" + DEFAULT_EQUIPMENT_NAME,
            "equipmentName.contains=" + UPDATED_EQUIPMENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentName does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentName.doesNotContain=" + UPDATED_EQUIPMENT_NAME,
            "equipmentName.doesNotContain=" + DEFAULT_EQUIPMENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRegCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRegCode equals to
        defaultSpecialEquipmentFiltering(
            "equipmentRegCode.equals=" + DEFAULT_EQUIPMENT_REG_CODE,
            "equipmentRegCode.equals=" + UPDATED_EQUIPMENT_REG_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRegCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRegCode in
        defaultSpecialEquipmentFiltering(
            "equipmentRegCode.in=" + DEFAULT_EQUIPMENT_REG_CODE + "," + UPDATED_EQUIPMENT_REG_CODE,
            "equipmentRegCode.in=" + UPDATED_EQUIPMENT_REG_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRegCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRegCode is not null
        defaultSpecialEquipmentFiltering("equipmentRegCode.specified=true", "equipmentRegCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRegCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRegCode contains
        defaultSpecialEquipmentFiltering(
            "equipmentRegCode.contains=" + DEFAULT_EQUIPMENT_REG_CODE,
            "equipmentRegCode.contains=" + UPDATED_EQUIPMENT_REG_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRegCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRegCode does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentRegCode.doesNotContain=" + UPDATED_EQUIPMENT_REG_CODE,
            "equipmentRegCode.doesNotContain=" + DEFAULT_EQUIPMENT_REG_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRetCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRetCode equals to
        defaultSpecialEquipmentFiltering(
            "equipmentRetCode.equals=" + DEFAULT_EQUIPMENT_RET_CODE,
            "equipmentRetCode.equals=" + UPDATED_EQUIPMENT_RET_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRetCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRetCode in
        defaultSpecialEquipmentFiltering(
            "equipmentRetCode.in=" + DEFAULT_EQUIPMENT_RET_CODE + "," + UPDATED_EQUIPMENT_RET_CODE,
            "equipmentRetCode.in=" + UPDATED_EQUIPMENT_RET_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRetCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRetCode is not null
        defaultSpecialEquipmentFiltering("equipmentRetCode.specified=true", "equipmentRetCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRetCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRetCode contains
        defaultSpecialEquipmentFiltering(
            "equipmentRetCode.contains=" + DEFAULT_EQUIPMENT_RET_CODE,
            "equipmentRetCode.contains=" + UPDATED_EQUIPMENT_RET_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentRetCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentRetCode does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentRetCode.doesNotContain=" + UPDATED_EQUIPMENT_RET_CODE,
            "equipmentRetCode.doesNotContain=" + DEFAULT_EQUIPMENT_RET_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentStatus equals to
        defaultSpecialEquipmentFiltering(
            "equipmentStatus.equals=" + DEFAULT_EQUIPMENT_STATUS,
            "equipmentStatus.equals=" + UPDATED_EQUIPMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentStatus in
        defaultSpecialEquipmentFiltering(
            "equipmentStatus.in=" + DEFAULT_EQUIPMENT_STATUS + "," + UPDATED_EQUIPMENT_STATUS,
            "equipmentStatus.in=" + UPDATED_EQUIPMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentStatus is not null
        defaultSpecialEquipmentFiltering("equipmentStatus.specified=true", "equipmentStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentType equals to
        defaultSpecialEquipmentFiltering(
            "equipmentType.equals=" + DEFAULT_EQUIPMENT_TYPE,
            "equipmentType.equals=" + UPDATED_EQUIPMENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentType in
        defaultSpecialEquipmentFiltering(
            "equipmentType.in=" + DEFAULT_EQUIPMENT_TYPE + "," + UPDATED_EQUIPMENT_TYPE,
            "equipmentType.in=" + UPDATED_EQUIPMENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentType is not null
        defaultSpecialEquipmentFiltering("equipmentType.specified=true", "equipmentType.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentType contains
        defaultSpecialEquipmentFiltering(
            "equipmentType.contains=" + DEFAULT_EQUIPMENT_TYPE,
            "equipmentType.contains=" + UPDATED_EQUIPMENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentType does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentType.doesNotContain=" + UPDATED_EQUIPMENT_TYPE,
            "equipmentType.doesNotContain=" + DEFAULT_EQUIPMENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentVarietyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentVariety equals to
        defaultSpecialEquipmentFiltering(
            "equipmentVariety.equals=" + DEFAULT_EQUIPMENT_VARIETY,
            "equipmentVariety.equals=" + UPDATED_EQUIPMENT_VARIETY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentVarietyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentVariety in
        defaultSpecialEquipmentFiltering(
            "equipmentVariety.in=" + DEFAULT_EQUIPMENT_VARIETY + "," + UPDATED_EQUIPMENT_VARIETY,
            "equipmentVariety.in=" + UPDATED_EQUIPMENT_VARIETY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentVarietyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentVariety is not null
        defaultSpecialEquipmentFiltering("equipmentVariety.specified=true", "equipmentVariety.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentVarietyContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentVariety contains
        defaultSpecialEquipmentFiltering(
            "equipmentVariety.contains=" + DEFAULT_EQUIPMENT_VARIETY,
            "equipmentVariety.contains=" + UPDATED_EQUIPMENT_VARIETY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByEquipmentVarietyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where equipmentVariety does not contain
        defaultSpecialEquipmentFiltering(
            "equipmentVariety.doesNotContain=" + UPDATED_EQUIPMENT_VARIETY,
            "equipmentVariety.doesNotContain=" + DEFAULT_EQUIPMENT_VARIETY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate equals to
        defaultSpecialEquipmentFiltering("insDate.equals=" + DEFAULT_INS_DATE, "insDate.equals=" + UPDATED_INS_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate in
        defaultSpecialEquipmentFiltering("insDate.in=" + DEFAULT_INS_DATE + "," + UPDATED_INS_DATE, "insDate.in=" + UPDATED_INS_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate is not null
        defaultSpecialEquipmentFiltering("insDate.specified=true", "insDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "insDate.greaterThanOrEqual=" + DEFAULT_INS_DATE,
            "insDate.greaterThanOrEqual=" + UPDATED_INS_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate is less than or equal to
        defaultSpecialEquipmentFiltering("insDate.lessThanOrEqual=" + DEFAULT_INS_DATE, "insDate.lessThanOrEqual=" + SMALLER_INS_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate is less than
        defaultSpecialEquipmentFiltering("insDate.lessThan=" + UPDATED_INS_DATE, "insDate.lessThan=" + DEFAULT_INS_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insDate is greater than
        defaultSpecialEquipmentFiltering("insDate.greaterThan=" + SMALLER_INS_DATE, "insDate.greaterThan=" + DEFAULT_INS_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrg equals to
        defaultSpecialEquipmentFiltering("insOrg.equals=" + DEFAULT_INS_ORG, "insOrg.equals=" + UPDATED_INS_ORG);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrg in
        defaultSpecialEquipmentFiltering("insOrg.in=" + DEFAULT_INS_ORG + "," + UPDATED_INS_ORG, "insOrg.in=" + UPDATED_INS_ORG);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrg is not null
        defaultSpecialEquipmentFiltering("insOrg.specified=true", "insOrg.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrg contains
        defaultSpecialEquipmentFiltering("insOrg.contains=" + DEFAULT_INS_ORG, "insOrg.contains=" + UPDATED_INS_ORG);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrg does not contain
        defaultSpecialEquipmentFiltering("insOrg.doesNotContain=" + UPDATED_INS_ORG, "insOrg.doesNotContain=" + DEFAULT_INS_ORG);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgName equals to
        defaultSpecialEquipmentFiltering("insOrgName.equals=" + DEFAULT_INS_ORG_NAME, "insOrgName.equals=" + UPDATED_INS_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgName in
        defaultSpecialEquipmentFiltering(
            "insOrgName.in=" + DEFAULT_INS_ORG_NAME + "," + UPDATED_INS_ORG_NAME,
            "insOrgName.in=" + UPDATED_INS_ORG_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgName is not null
        defaultSpecialEquipmentFiltering("insOrgName.specified=true", "insOrgName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgName contains
        defaultSpecialEquipmentFiltering("insOrgName.contains=" + DEFAULT_INS_ORG_NAME, "insOrgName.contains=" + UPDATED_INS_ORG_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgName does not contain
        defaultSpecialEquipmentFiltering(
            "insOrgName.doesNotContain=" + UPDATED_INS_ORG_NAME,
            "insOrgName.doesNotContain=" + DEFAULT_INS_ORG_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgNum equals to
        defaultSpecialEquipmentFiltering("insOrgNum.equals=" + DEFAULT_INS_ORG_NUM, "insOrgNum.equals=" + UPDATED_INS_ORG_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgNum in
        defaultSpecialEquipmentFiltering(
            "insOrgNum.in=" + DEFAULT_INS_ORG_NUM + "," + UPDATED_INS_ORG_NUM,
            "insOrgNum.in=" + UPDATED_INS_ORG_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgNum is not null
        defaultSpecialEquipmentFiltering("insOrgNum.specified=true", "insOrgNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgNum contains
        defaultSpecialEquipmentFiltering("insOrgNum.contains=" + DEFAULT_INS_ORG_NUM, "insOrgNum.contains=" + UPDATED_INS_ORG_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgNum does not contain
        defaultSpecialEquipmentFiltering(
            "insOrgNum.doesNotContain=" + UPDATED_INS_ORG_NUM,
            "insOrgNum.doesNotContain=" + DEFAULT_INS_ORG_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgUnitCode equals to
        defaultSpecialEquipmentFiltering(
            "insOrgUnitCode.equals=" + DEFAULT_INS_ORG_UNIT_CODE,
            "insOrgUnitCode.equals=" + UPDATED_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgUnitCode in
        defaultSpecialEquipmentFiltering(
            "insOrgUnitCode.in=" + DEFAULT_INS_ORG_UNIT_CODE + "," + UPDATED_INS_ORG_UNIT_CODE,
            "insOrgUnitCode.in=" + UPDATED_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgUnitCode is not null
        defaultSpecialEquipmentFiltering("insOrgUnitCode.specified=true", "insOrgUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgUnitCode contains
        defaultSpecialEquipmentFiltering(
            "insOrgUnitCode.contains=" + DEFAULT_INS_ORG_UNIT_CODE,
            "insOrgUnitCode.contains=" + UPDATED_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsOrgUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insOrgUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "insOrgUnitCode.doesNotContain=" + UPDATED_INS_ORG_UNIT_CODE,
            "insOrgUnitCode.doesNotContain=" + DEFAULT_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsRepNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insRepNum equals to
        defaultSpecialEquipmentFiltering("insRepNum.equals=" + DEFAULT_INS_REP_NUM, "insRepNum.equals=" + UPDATED_INS_REP_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsRepNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insRepNum in
        defaultSpecialEquipmentFiltering(
            "insRepNum.in=" + DEFAULT_INS_REP_NUM + "," + UPDATED_INS_REP_NUM,
            "insRepNum.in=" + UPDATED_INS_REP_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsRepNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insRepNum is not null
        defaultSpecialEquipmentFiltering("insRepNum.specified=true", "insRepNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsRepNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insRepNum contains
        defaultSpecialEquipmentFiltering("insRepNum.contains=" + DEFAULT_INS_REP_NUM, "insRepNum.contains=" + UPDATED_INS_REP_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByInsRepNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where insRepNum does not contain
        defaultSpecialEquipmentFiltering(
            "insRepNum.doesNotContain=" + UPDATED_INS_REP_NUM,
            "insRepNum.doesNotContain=" + DEFAULT_INS_REP_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate equals to
        defaultSpecialEquipmentFiltering("manDate.equals=" + DEFAULT_MAN_DATE, "manDate.equals=" + UPDATED_MAN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate in
        defaultSpecialEquipmentFiltering("manDate.in=" + DEFAULT_MAN_DATE + "," + UPDATED_MAN_DATE, "manDate.in=" + UPDATED_MAN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate is not null
        defaultSpecialEquipmentFiltering("manDate.specified=true", "manDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "manDate.greaterThanOrEqual=" + DEFAULT_MAN_DATE,
            "manDate.greaterThanOrEqual=" + UPDATED_MAN_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate is less than or equal to
        defaultSpecialEquipmentFiltering("manDate.lessThanOrEqual=" + DEFAULT_MAN_DATE, "manDate.lessThanOrEqual=" + SMALLER_MAN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate is less than
        defaultSpecialEquipmentFiltering("manDate.lessThan=" + UPDATED_MAN_DATE, "manDate.lessThan=" + DEFAULT_MAN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manDate is greater than
        defaultSpecialEquipmentFiltering("manDate.greaterThan=" + SMALLER_MAN_DATE, "manDate.greaterThan=" + DEFAULT_MAN_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitCode equals to
        defaultSpecialEquipmentFiltering("manUnitCode.equals=" + DEFAULT_MAN_UNIT_CODE, "manUnitCode.equals=" + UPDATED_MAN_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitCode in
        defaultSpecialEquipmentFiltering(
            "manUnitCode.in=" + DEFAULT_MAN_UNIT_CODE + "," + UPDATED_MAN_UNIT_CODE,
            "manUnitCode.in=" + UPDATED_MAN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitCode is not null
        defaultSpecialEquipmentFiltering("manUnitCode.specified=true", "manUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitCode contains
        defaultSpecialEquipmentFiltering("manUnitCode.contains=" + DEFAULT_MAN_UNIT_CODE, "manUnitCode.contains=" + UPDATED_MAN_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "manUnitCode.doesNotContain=" + UPDATED_MAN_UNIT_CODE,
            "manUnitCode.doesNotContain=" + DEFAULT_MAN_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitName equals to
        defaultSpecialEquipmentFiltering("manUnitName.equals=" + DEFAULT_MAN_UNIT_NAME, "manUnitName.equals=" + UPDATED_MAN_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitName in
        defaultSpecialEquipmentFiltering(
            "manUnitName.in=" + DEFAULT_MAN_UNIT_NAME + "," + UPDATED_MAN_UNIT_NAME,
            "manUnitName.in=" + UPDATED_MAN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitName is not null
        defaultSpecialEquipmentFiltering("manUnitName.specified=true", "manUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitName contains
        defaultSpecialEquipmentFiltering("manUnitName.contains=" + DEFAULT_MAN_UNIT_NAME, "manUnitName.contains=" + UPDATED_MAN_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByManUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where manUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "manUnitName.doesNotContain=" + UPDATED_MAN_UNIT_NAME,
            "manUnitName.doesNotContain=" + DEFAULT_MAN_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where memo equals to
        defaultSpecialEquipmentFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where memo in
        defaultSpecialEquipmentFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where memo is not null
        defaultSpecialEquipmentFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where memo contains
        defaultSpecialEquipmentFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where memo does not contain
        defaultSpecialEquipmentFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMnuInsOrgUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where mnuInsOrgUnitCode equals to
        defaultSpecialEquipmentFiltering(
            "mnuInsOrgUnitCode.equals=" + DEFAULT_MNU_INS_ORG_UNIT_CODE,
            "mnuInsOrgUnitCode.equals=" + UPDATED_MNU_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMnuInsOrgUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where mnuInsOrgUnitCode in
        defaultSpecialEquipmentFiltering(
            "mnuInsOrgUnitCode.in=" + DEFAULT_MNU_INS_ORG_UNIT_CODE + "," + UPDATED_MNU_INS_ORG_UNIT_CODE,
            "mnuInsOrgUnitCode.in=" + UPDATED_MNU_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMnuInsOrgUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where mnuInsOrgUnitCode is not null
        defaultSpecialEquipmentFiltering("mnuInsOrgUnitCode.specified=true", "mnuInsOrgUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMnuInsOrgUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where mnuInsOrgUnitCode contains
        defaultSpecialEquipmentFiltering(
            "mnuInsOrgUnitCode.contains=" + DEFAULT_MNU_INS_ORG_UNIT_CODE,
            "mnuInsOrgUnitCode.contains=" + UPDATED_MNU_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByMnuInsOrgUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where mnuInsOrgUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "mnuInsOrgUnitCode.doesNotContain=" + UPDATED_MNU_INS_ORG_UNIT_CODE,
            "mnuInsOrgUnitCode.doesNotContain=" + DEFAULT_MNU_INS_ORG_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByOnServiceDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where onServiceDate equals to
        defaultSpecialEquipmentFiltering(
            "onServiceDate.equals=" + DEFAULT_ON_SERVICE_DATE,
            "onServiceDate.equals=" + UPDATED_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByOnServiceDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where onServiceDate in
        defaultSpecialEquipmentFiltering(
            "onServiceDate.in=" + DEFAULT_ON_SERVICE_DATE + "," + UPDATED_ON_SERVICE_DATE,
            "onServiceDate.in=" + UPDATED_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByOnServiceDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where onServiceDate is not null
        defaultSpecialEquipmentFiltering("onServiceDate.specified=true", "onServiceDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where proUnitCode equals to
        defaultSpecialEquipmentFiltering("proUnitCode.equals=" + DEFAULT_PRO_UNIT_CODE, "proUnitCode.equals=" + UPDATED_PRO_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where proUnitCode in
        defaultSpecialEquipmentFiltering(
            "proUnitCode.in=" + DEFAULT_PRO_UNIT_CODE + "," + UPDATED_PRO_UNIT_CODE,
            "proUnitCode.in=" + UPDATED_PRO_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where proUnitCode is not null
        defaultSpecialEquipmentFiltering("proUnitCode.specified=true", "proUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where proUnitCode contains
        defaultSpecialEquipmentFiltering("proUnitCode.contains=" + DEFAULT_PRO_UNIT_CODE, "proUnitCode.contains=" + UPDATED_PRO_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where proUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "proUnitCode.doesNotContain=" + UPDATED_PRO_UNIT_CODE,
            "proUnitCode.doesNotContain=" + DEFAULT_PRO_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProdNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where prodNum equals to
        defaultSpecialEquipmentFiltering("prodNum.equals=" + DEFAULT_PROD_NUM, "prodNum.equals=" + UPDATED_PROD_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProdNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where prodNum in
        defaultSpecialEquipmentFiltering("prodNum.in=" + DEFAULT_PROD_NUM + "," + UPDATED_PROD_NUM, "prodNum.in=" + UPDATED_PROD_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProdNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where prodNum is not null
        defaultSpecialEquipmentFiltering("prodNum.specified=true", "prodNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProdNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where prodNum contains
        defaultSpecialEquipmentFiltering("prodNum.contains=" + DEFAULT_PROD_NUM, "prodNum.contains=" + UPDATED_PROD_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByProdNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where prodNum does not contain
        defaultSpecialEquipmentFiltering("prodNum.doesNotContain=" + UPDATED_PROD_NUM, "prodNum.doesNotContain=" + DEFAULT_PROD_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate equals to
        defaultSpecialEquipmentFiltering("repUnitDate.equals=" + DEFAULT_REP_UNIT_DATE, "repUnitDate.equals=" + UPDATED_REP_UNIT_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate in
        defaultSpecialEquipmentFiltering(
            "repUnitDate.in=" + DEFAULT_REP_UNIT_DATE + "," + UPDATED_REP_UNIT_DATE,
            "repUnitDate.in=" + UPDATED_REP_UNIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate is not null
        defaultSpecialEquipmentFiltering("repUnitDate.specified=true", "repUnitDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "repUnitDate.greaterThanOrEqual=" + DEFAULT_REP_UNIT_DATE,
            "repUnitDate.greaterThanOrEqual=" + UPDATED_REP_UNIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "repUnitDate.lessThanOrEqual=" + DEFAULT_REP_UNIT_DATE,
            "repUnitDate.lessThanOrEqual=" + SMALLER_REP_UNIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate is less than
        defaultSpecialEquipmentFiltering("repUnitDate.lessThan=" + UPDATED_REP_UNIT_DATE, "repUnitDate.lessThan=" + DEFAULT_REP_UNIT_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitDate is greater than
        defaultSpecialEquipmentFiltering(
            "repUnitDate.greaterThan=" + SMALLER_REP_UNIT_DATE,
            "repUnitDate.greaterThan=" + DEFAULT_REP_UNIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitName equals to
        defaultSpecialEquipmentFiltering("repUnitName.equals=" + DEFAULT_REP_UNIT_NAME, "repUnitName.equals=" + UPDATED_REP_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitName in
        defaultSpecialEquipmentFiltering(
            "repUnitName.in=" + DEFAULT_REP_UNIT_NAME + "," + UPDATED_REP_UNIT_NAME,
            "repUnitName.in=" + UPDATED_REP_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitName is not null
        defaultSpecialEquipmentFiltering("repUnitName.specified=true", "repUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitName contains
        defaultSpecialEquipmentFiltering("repUnitName.contains=" + DEFAULT_REP_UNIT_NAME, "repUnitName.contains=" + UPDATED_REP_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByRepUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where repUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "repUnitName.doesNotContain=" + UPDATED_REP_UNIT_NAME,
            "repUnitName.doesNotContain=" + DEFAULT_REP_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsBySafetyLevelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where safetyLevel equals to
        defaultSpecialEquipmentFiltering("safetyLevel.equals=" + DEFAULT_SAFETY_LEVEL, "safetyLevel.equals=" + UPDATED_SAFETY_LEVEL);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsBySafetyLevelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where safetyLevel in
        defaultSpecialEquipmentFiltering(
            "safetyLevel.in=" + DEFAULT_SAFETY_LEVEL + "," + UPDATED_SAFETY_LEVEL,
            "safetyLevel.in=" + UPDATED_SAFETY_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsBySafetyLevelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where safetyLevel is not null
        defaultSpecialEquipmentFiltering("safetyLevel.specified=true", "safetyLevel.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsBySafetyLevelContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where safetyLevel contains
        defaultSpecialEquipmentFiltering("safetyLevel.contains=" + DEFAULT_SAFETY_LEVEL, "safetyLevel.contains=" + UPDATED_SAFETY_LEVEL);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsBySafetyLevelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where safetyLevel does not contain
        defaultSpecialEquipmentFiltering(
            "safetyLevel.doesNotContain=" + UPDATED_SAFETY_LEVEL,
            "safetyLevel.doesNotContain=" + DEFAULT_SAFETY_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestLicNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testLicNum equals to
        defaultSpecialEquipmentFiltering("testLicNum.equals=" + DEFAULT_TEST_LIC_NUM, "testLicNum.equals=" + UPDATED_TEST_LIC_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestLicNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testLicNum in
        defaultSpecialEquipmentFiltering(
            "testLicNum.in=" + DEFAULT_TEST_LIC_NUM + "," + UPDATED_TEST_LIC_NUM,
            "testLicNum.in=" + UPDATED_TEST_LIC_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestLicNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testLicNum is not null
        defaultSpecialEquipmentFiltering("testLicNum.specified=true", "testLicNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestLicNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testLicNum contains
        defaultSpecialEquipmentFiltering("testLicNum.contains=" + DEFAULT_TEST_LIC_NUM, "testLicNum.contains=" + UPDATED_TEST_LIC_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestLicNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testLicNum does not contain
        defaultSpecialEquipmentFiltering(
            "testLicNum.doesNotContain=" + UPDATED_TEST_LIC_NUM,
            "testLicNum.doesNotContain=" + DEFAULT_TEST_LIC_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitCode equals to
        defaultSpecialEquipmentFiltering("testUnitCode.equals=" + DEFAULT_TEST_UNIT_CODE, "testUnitCode.equals=" + UPDATED_TEST_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitCode in
        defaultSpecialEquipmentFiltering(
            "testUnitCode.in=" + DEFAULT_TEST_UNIT_CODE + "," + UPDATED_TEST_UNIT_CODE,
            "testUnitCode.in=" + UPDATED_TEST_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitCode is not null
        defaultSpecialEquipmentFiltering("testUnitCode.specified=true", "testUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitCode contains
        defaultSpecialEquipmentFiltering(
            "testUnitCode.contains=" + DEFAULT_TEST_UNIT_CODE,
            "testUnitCode.contains=" + UPDATED_TEST_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "testUnitCode.doesNotContain=" + UPDATED_TEST_UNIT_CODE,
            "testUnitCode.doesNotContain=" + DEFAULT_TEST_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitName equals to
        defaultSpecialEquipmentFiltering("testUnitName.equals=" + DEFAULT_TEST_UNIT_NAME, "testUnitName.equals=" + UPDATED_TEST_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitName in
        defaultSpecialEquipmentFiltering(
            "testUnitName.in=" + DEFAULT_TEST_UNIT_NAME + "," + UPDATED_TEST_UNIT_NAME,
            "testUnitName.in=" + UPDATED_TEST_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitName is not null
        defaultSpecialEquipmentFiltering("testUnitName.specified=true", "testUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitName contains
        defaultSpecialEquipmentFiltering(
            "testUnitName.contains=" + DEFAULT_TEST_UNIT_NAME,
            "testUnitName.contains=" + UPDATED_TEST_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTestUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where testUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "testUnitName.doesNotContain=" + UPDATED_TEST_UNIT_NAME,
            "testUnitName.doesNotContain=" + DEFAULT_TEST_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTypeSpecIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where typeSpec equals to
        defaultSpecialEquipmentFiltering("typeSpec.equals=" + DEFAULT_TYPE_SPEC, "typeSpec.equals=" + UPDATED_TYPE_SPEC);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTypeSpecIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where typeSpec in
        defaultSpecialEquipmentFiltering("typeSpec.in=" + DEFAULT_TYPE_SPEC + "," + UPDATED_TYPE_SPEC, "typeSpec.in=" + UPDATED_TYPE_SPEC);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTypeSpecIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where typeSpec is not null
        defaultSpecialEquipmentFiltering("typeSpec.specified=true", "typeSpec.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTypeSpecContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where typeSpec contains
        defaultSpecialEquipmentFiltering("typeSpec.contains=" + DEFAULT_TYPE_SPEC, "typeSpec.contains=" + UPDATED_TYPE_SPEC);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByTypeSpecNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where typeSpec does not contain
        defaultSpecialEquipmentFiltering("typeSpec.doesNotContain=" + UPDATED_TYPE_SPEC, "typeSpec.doesNotContain=" + DEFAULT_TYPE_SPEC);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate equals to
        defaultSpecialEquipmentFiltering("useDate.equals=" + DEFAULT_USE_DATE, "useDate.equals=" + UPDATED_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate in
        defaultSpecialEquipmentFiltering("useDate.in=" + DEFAULT_USE_DATE + "," + UPDATED_USE_DATE, "useDate.in=" + UPDATED_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate is not null
        defaultSpecialEquipmentFiltering("useDate.specified=true", "useDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "useDate.greaterThanOrEqual=" + DEFAULT_USE_DATE,
            "useDate.greaterThanOrEqual=" + UPDATED_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate is less than or equal to
        defaultSpecialEquipmentFiltering("useDate.lessThanOrEqual=" + DEFAULT_USE_DATE, "useDate.lessThanOrEqual=" + SMALLER_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate is less than
        defaultSpecialEquipmentFiltering("useDate.lessThan=" + UPDATED_USE_DATE, "useDate.lessThan=" + DEFAULT_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useDate is greater than
        defaultSpecialEquipmentFiltering("useDate.greaterThan=" + SMALLER_USE_DATE, "useDate.greaterThan=" + DEFAULT_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseRegNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useRegNum equals to
        defaultSpecialEquipmentFiltering("useRegNum.equals=" + DEFAULT_USE_REG_NUM, "useRegNum.equals=" + UPDATED_USE_REG_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseRegNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useRegNum in
        defaultSpecialEquipmentFiltering(
            "useRegNum.in=" + DEFAULT_USE_REG_NUM + "," + UPDATED_USE_REG_NUM,
            "useRegNum.in=" + UPDATED_USE_REG_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseRegNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useRegNum is not null
        defaultSpecialEquipmentFiltering("useRegNum.specified=true", "useRegNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseRegNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useRegNum contains
        defaultSpecialEquipmentFiltering("useRegNum.contains=" + DEFAULT_USE_REG_NUM, "useRegNum.contains=" + UPDATED_USE_REG_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseRegNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useRegNum does not contain
        defaultSpecialEquipmentFiltering(
            "useRegNum.doesNotContain=" + UPDATED_USE_REG_NUM,
            "useRegNum.doesNotContain=" + DEFAULT_USE_REG_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatus equals to
        defaultSpecialEquipmentFiltering("useStatus.equals=" + DEFAULT_USE_STATUS, "useStatus.equals=" + UPDATED_USE_STATUS);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatus in
        defaultSpecialEquipmentFiltering(
            "useStatus.in=" + DEFAULT_USE_STATUS + "," + UPDATED_USE_STATUS,
            "useStatus.in=" + UPDATED_USE_STATUS
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatus is not null
        defaultSpecialEquipmentFiltering("useStatus.specified=true", "useStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatus contains
        defaultSpecialEquipmentFiltering("useStatus.contains=" + DEFAULT_USE_STATUS, "useStatus.contains=" + UPDATED_USE_STATUS);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatus does not contain
        defaultSpecialEquipmentFiltering(
            "useStatus.doesNotContain=" + UPDATED_USE_STATUS,
            "useStatus.doesNotContain=" + DEFAULT_USE_STATUS
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate equals to
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.equals=" + DEFAULT_USE_STATUS_UPDATE,
            "useStatusUpdate.equals=" + UPDATED_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate in
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.in=" + DEFAULT_USE_STATUS_UPDATE + "," + UPDATED_USE_STATUS_UPDATE,
            "useStatusUpdate.in=" + UPDATED_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate is not null
        defaultSpecialEquipmentFiltering("useStatusUpdate.specified=true", "useStatusUpdate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.greaterThanOrEqual=" + DEFAULT_USE_STATUS_UPDATE,
            "useStatusUpdate.greaterThanOrEqual=" + UPDATED_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.lessThanOrEqual=" + DEFAULT_USE_STATUS_UPDATE,
            "useStatusUpdate.lessThanOrEqual=" + SMALLER_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate is less than
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.lessThan=" + UPDATED_USE_STATUS_UPDATE,
            "useStatusUpdate.lessThan=" + DEFAULT_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseStatusUpdateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useStatusUpdate is greater than
        defaultSpecialEquipmentFiltering(
            "useStatusUpdate.greaterThan=" + SMALLER_USE_STATUS_UPDATE,
            "useStatusUpdate.greaterThan=" + DEFAULT_USE_STATUS_UPDATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitAddrIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitAddr equals to
        defaultSpecialEquipmentFiltering("useUnitAddr.equals=" + DEFAULT_USE_UNIT_ADDR, "useUnitAddr.equals=" + UPDATED_USE_UNIT_ADDR);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitAddrIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitAddr in
        defaultSpecialEquipmentFiltering(
            "useUnitAddr.in=" + DEFAULT_USE_UNIT_ADDR + "," + UPDATED_USE_UNIT_ADDR,
            "useUnitAddr.in=" + UPDATED_USE_UNIT_ADDR
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitAddrIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitAddr is not null
        defaultSpecialEquipmentFiltering("useUnitAddr.specified=true", "useUnitAddr.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitAddrContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitAddr contains
        defaultSpecialEquipmentFiltering("useUnitAddr.contains=" + DEFAULT_USE_UNIT_ADDR, "useUnitAddr.contains=" + UPDATED_USE_UNIT_ADDR);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitAddrNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitAddr does not contain
        defaultSpecialEquipmentFiltering(
            "useUnitAddr.doesNotContain=" + UPDATED_USE_UNIT_ADDR,
            "useUnitAddr.doesNotContain=" + DEFAULT_USE_UNIT_ADDR
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitCode equals to
        defaultSpecialEquipmentFiltering("useUnitCode.equals=" + DEFAULT_USE_UNIT_CODE, "useUnitCode.equals=" + UPDATED_USE_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitCode in
        defaultSpecialEquipmentFiltering(
            "useUnitCode.in=" + DEFAULT_USE_UNIT_CODE + "," + UPDATED_USE_UNIT_CODE,
            "useUnitCode.in=" + UPDATED_USE_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitCode is not null
        defaultSpecialEquipmentFiltering("useUnitCode.specified=true", "useUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitCode contains
        defaultSpecialEquipmentFiltering("useUnitCode.contains=" + DEFAULT_USE_UNIT_CODE, "useUnitCode.contains=" + UPDATED_USE_UNIT_CODE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "useUnitCode.doesNotContain=" + UPDATED_USE_UNIT_CODE,
            "useUnitCode.doesNotContain=" + DEFAULT_USE_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitNumIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitNum equals to
        defaultSpecialEquipmentFiltering("useUnitNum.equals=" + DEFAULT_USE_UNIT_NUM, "useUnitNum.equals=" + UPDATED_USE_UNIT_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitNumIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitNum in
        defaultSpecialEquipmentFiltering(
            "useUnitNum.in=" + DEFAULT_USE_UNIT_NUM + "," + UPDATED_USE_UNIT_NUM,
            "useUnitNum.in=" + UPDATED_USE_UNIT_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitNumIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitNum is not null
        defaultSpecialEquipmentFiltering("useUnitNum.specified=true", "useUnitNum.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitNumContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitNum contains
        defaultSpecialEquipmentFiltering("useUnitNum.contains=" + DEFAULT_USE_UNIT_NUM, "useUnitNum.contains=" + UPDATED_USE_UNIT_NUM);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitNumNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitNum does not contain
        defaultSpecialEquipmentFiltering(
            "useUnitNum.doesNotContain=" + UPDATED_USE_UNIT_NUM,
            "useUnitNum.doesNotContain=" + DEFAULT_USE_UNIT_NUM
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitSiteAddrIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitSiteAddr equals to
        defaultSpecialEquipmentFiltering(
            "useUnitSiteAddr.equals=" + DEFAULT_USE_UNIT_SITE_ADDR,
            "useUnitSiteAddr.equals=" + UPDATED_USE_UNIT_SITE_ADDR
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitSiteAddrIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitSiteAddr in
        defaultSpecialEquipmentFiltering(
            "useUnitSiteAddr.in=" + DEFAULT_USE_UNIT_SITE_ADDR + "," + UPDATED_USE_UNIT_SITE_ADDR,
            "useUnitSiteAddr.in=" + UPDATED_USE_UNIT_SITE_ADDR
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitSiteAddrIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitSiteAddr is not null
        defaultSpecialEquipmentFiltering("useUnitSiteAddr.specified=true", "useUnitSiteAddr.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitSiteAddrContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitSiteAddr contains
        defaultSpecialEquipmentFiltering(
            "useUnitSiteAddr.contains=" + DEFAULT_USE_UNIT_SITE_ADDR,
            "useUnitSiteAddr.contains=" + UPDATED_USE_UNIT_SITE_ADDR
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUseUnitSiteAddrNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where useUnitSiteAddr does not contain
        defaultSpecialEquipmentFiltering(
            "useUnitSiteAddr.doesNotContain=" + UPDATED_USE_UNIT_SITE_ADDR,
            "useUnitSiteAddr.doesNotContain=" + DEFAULT_USE_UNIT_SITE_ADDR
        );
    }

    private void defaultSpecialEquipmentFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSpecialEquipmentShouldBeFound(shouldBeFound);
        defaultSpecialEquipmentShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSpecialEquipmentShouldBeFound(String filter) throws Exception {
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(specialEquipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].buildDate").value(hasItem(DEFAULT_BUILD_DATE.toString())))
            .andExpect(jsonPath("$.[*].buildUnitName").value(hasItem(DEFAULT_BUILD_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].buildUnitUnitCode").value(hasItem(DEFAULT_BUILD_UNIT_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].unitName").value(hasItem(DEFAULT_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].desUseDate").value(hasItem(DEFAULT_DES_USE_DATE)))
            .andExpect(jsonPath("$.[*].designDate").value(hasItem(DEFAULT_DESIGN_DATE.toString())))
            .andExpect(jsonPath("$.[*].designUnitCode").value(hasItem(DEFAULT_DESIGN_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].designUnitName").value(hasItem(DEFAULT_DESIGN_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].equipmentCategory").value(hasItem(DEFAULT_EQUIPMENT_CATEGORY)))
            .andExpect(jsonPath("$.[*].equipmentCode").value(hasItem(DEFAULT_EQUIPMENT_CODE)))
            .andExpect(jsonPath("$.[*].equipmentName").value(hasItem(DEFAULT_EQUIPMENT_NAME)))
            .andExpect(jsonPath("$.[*].equipmentRegCode").value(hasItem(DEFAULT_EQUIPMENT_REG_CODE)))
            .andExpect(jsonPath("$.[*].equipmentRetCode").value(hasItem(DEFAULT_EQUIPMENT_RET_CODE)))
            .andExpect(jsonPath("$.[*].equipmentStatus").value(hasItem(DEFAULT_EQUIPMENT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].equipmentType").value(hasItem(DEFAULT_EQUIPMENT_TYPE)))
            .andExpect(jsonPath("$.[*].equipmentVariety").value(hasItem(DEFAULT_EQUIPMENT_VARIETY)))
            .andExpect(jsonPath("$.[*].insDate").value(hasItem(DEFAULT_INS_DATE.toString())))
            .andExpect(jsonPath("$.[*].insOrg").value(hasItem(DEFAULT_INS_ORG)))
            .andExpect(jsonPath("$.[*].insOrgName").value(hasItem(DEFAULT_INS_ORG_NAME)))
            .andExpect(jsonPath("$.[*].insOrgNum").value(hasItem(DEFAULT_INS_ORG_NUM)))
            .andExpect(jsonPath("$.[*].insOrgUnitCode").value(hasItem(DEFAULT_INS_ORG_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].insRepNum").value(hasItem(DEFAULT_INS_REP_NUM)))
            .andExpect(jsonPath("$.[*].manDate").value(hasItem(DEFAULT_MAN_DATE.toString())))
            .andExpect(jsonPath("$.[*].manUnitCode").value(hasItem(DEFAULT_MAN_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].manUnitName").value(hasItem(DEFAULT_MAN_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].mnuInsOrgUnitCode").value(hasItem(DEFAULT_MNU_INS_ORG_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].onServiceDate").value(hasItem(DEFAULT_ON_SERVICE_DATE.toString())))
            .andExpect(jsonPath("$.[*].proUnitCode").value(hasItem(DEFAULT_PRO_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].prodNum").value(hasItem(DEFAULT_PROD_NUM)))
            .andExpect(jsonPath("$.[*].repUnitDate").value(hasItem(DEFAULT_REP_UNIT_DATE.toString())))
            .andExpect(jsonPath("$.[*].repUnitName").value(hasItem(DEFAULT_REP_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].safetyLevel").value(hasItem(DEFAULT_SAFETY_LEVEL)))
            .andExpect(jsonPath("$.[*].testLicNum").value(hasItem(DEFAULT_TEST_LIC_NUM)))
            .andExpect(jsonPath("$.[*].testUnitCode").value(hasItem(DEFAULT_TEST_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].testUnitName").value(hasItem(DEFAULT_TEST_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].typeSpec").value(hasItem(DEFAULT_TYPE_SPEC)))
            .andExpect(jsonPath("$.[*].useDate").value(hasItem(DEFAULT_USE_DATE.toString())))
            .andExpect(jsonPath("$.[*].useRegNum").value(hasItem(DEFAULT_USE_REG_NUM)))
            .andExpect(jsonPath("$.[*].useStatus").value(hasItem(DEFAULT_USE_STATUS)))
            .andExpect(jsonPath("$.[*].useStatusUpdate").value(hasItem(DEFAULT_USE_STATUS_UPDATE.toString())))
            .andExpect(jsonPath("$.[*].useUnitAddr").value(hasItem(DEFAULT_USE_UNIT_ADDR)))
            .andExpect(jsonPath("$.[*].useUnitCode").value(hasItem(DEFAULT_USE_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].useUnitNum").value(hasItem(DEFAULT_USE_UNIT_NUM)))
            .andExpect(jsonPath("$.[*].useUnitSiteAddr").value(hasItem(DEFAULT_USE_UNIT_SITE_ADDR)));

        // Check, that the count call also returns 1
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSpecialEquipmentShouldNotBeFound(String filter) throws Exception {
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSpecialEquipment() throws Exception {
        // Get the specialEquipment
        restSpecialEquipmentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment
        SpecialEquipment updatedSpecialEquipment = specialEquipmentRepository.findById(specialEquipment.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSpecialEquipment are not directly saved in db
        em.detach(updatedSpecialEquipment);
        updatedSpecialEquipment
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .designDate(UPDATED_DESIGN_DATE)
            .designUnitCode(UPDATED_DESIGN_UNIT_CODE)
            .designUnitName(UPDATED_DESIGN_UNIT_NAME)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .equipmentCategory(UPDATED_EQUIPMENT_CATEGORY)
            .equipmentCode(UPDATED_EQUIPMENT_CODE)
            .equipmentName(UPDATED_EQUIPMENT_NAME)
            .equipmentRegCode(UPDATED_EQUIPMENT_REG_CODE)
            .equipmentRetCode(UPDATED_EQUIPMENT_RET_CODE)
            .equipmentStatus(UPDATED_EQUIPMENT_STATUS)
            .equipmentType(UPDATED_EQUIPMENT_TYPE)
            .equipmentVariety(UPDATED_EQUIPMENT_VARIETY)
            .insDate(UPDATED_INS_DATE)
            .insOrg(UPDATED_INS_ORG)
            .insOrgName(UPDATED_INS_ORG_NAME)
            .insOrgNum(UPDATED_INS_ORG_NUM)
            .insOrgUnitCode(UPDATED_INS_ORG_UNIT_CODE)
            .insRepNum(UPDATED_INS_REP_NUM)
            .manDate(UPDATED_MAN_DATE)
            .manUnitCode(UPDATED_MAN_UNIT_CODE)
            .manUnitName(UPDATED_MAN_UNIT_NAME)
            .memo(UPDATED_MEMO)
            .mnuInsOrgUnitCode(UPDATED_MNU_INS_ORG_UNIT_CODE)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .proUnitCode(UPDATED_PRO_UNIT_CODE)
            .prodNum(UPDATED_PROD_NUM)
            .repUnitDate(UPDATED_REP_UNIT_DATE)
            .repUnitName(UPDATED_REP_UNIT_NAME)
            .safetyLevel(UPDATED_SAFETY_LEVEL)
            .testLicNum(UPDATED_TEST_LIC_NUM)
            .testUnitCode(UPDATED_TEST_UNIT_CODE)
            .testUnitName(UPDATED_TEST_UNIT_NAME)
            .typeSpec(UPDATED_TYPE_SPEC)
            .useDate(UPDATED_USE_DATE)
            .useRegNum(UPDATED_USE_REG_NUM)
            .useStatus(UPDATED_USE_STATUS)
            .useStatusUpdate(UPDATED_USE_STATUS_UPDATE)
            .useUnitAddr(UPDATED_USE_UNIT_ADDR)
            .useUnitCode(UPDATED_USE_UNIT_CODE)
            .useUnitNum(UPDATED_USE_UNIT_NUM)
            .useUnitSiteAddr(UPDATED_USE_UNIT_SITE_ADDR);
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(updatedSpecialEquipment);

        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSpecialEquipmentToMatchAllProperties(updatedSpecialEquipment);
    }

    @Test
    @Transactional
    void putNonExistingSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSpecialEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment using partial update
        SpecialEquipment partialUpdatedSpecialEquipment = new SpecialEquipment();
        partialUpdatedSpecialEquipment.setId(specialEquipment.getId());

        partialUpdatedSpecialEquipment
            .desUseDate(UPDATED_DES_USE_DATE)
            .designDate(UPDATED_DESIGN_DATE)
            .designUnitCode(UPDATED_DESIGN_UNIT_CODE)
            .equipmentCategory(UPDATED_EQUIPMENT_CATEGORY)
            .equipmentRegCode(UPDATED_EQUIPMENT_REG_CODE)
            .equipmentRetCode(UPDATED_EQUIPMENT_RET_CODE)
            .equipmentStatus(UPDATED_EQUIPMENT_STATUS)
            .insOrgNum(UPDATED_INS_ORG_NUM)
            .insOrgUnitCode(UPDATED_INS_ORG_UNIT_CODE)
            .manUnitCode(UPDATED_MAN_UNIT_CODE)
            .manUnitName(UPDATED_MAN_UNIT_NAME)
            .mnuInsOrgUnitCode(UPDATED_MNU_INS_ORG_UNIT_CODE)
            .prodNum(UPDATED_PROD_NUM)
            .repUnitDate(UPDATED_REP_UNIT_DATE)
            .repUnitName(UPDATED_REP_UNIT_NAME)
            .safetyLevel(UPDATED_SAFETY_LEVEL)
            .testLicNum(UPDATED_TEST_LIC_NUM)
            .testUnitCode(UPDATED_TEST_UNIT_CODE)
            .useRegNum(UPDATED_USE_REG_NUM)
            .useStatusUpdate(UPDATED_USE_STATUS_UPDATE)
            .useUnitAddr(UPDATED_USE_UNIT_ADDR)
            .useUnitCode(UPDATED_USE_UNIT_CODE)
            .useUnitNum(UPDATED_USE_UNIT_NUM)
            .useUnitSiteAddr(UPDATED_USE_UNIT_SITE_ADDR);

        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSpecialEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSpecialEquipment))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSpecialEquipmentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSpecialEquipment, specialEquipment),
            getPersistedSpecialEquipment(specialEquipment)
        );
    }

    @Test
    @Transactional
    void fullUpdateSpecialEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment using partial update
        SpecialEquipment partialUpdatedSpecialEquipment = new SpecialEquipment();
        partialUpdatedSpecialEquipment.setId(specialEquipment.getId());

        partialUpdatedSpecialEquipment
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .designDate(UPDATED_DESIGN_DATE)
            .designUnitCode(UPDATED_DESIGN_UNIT_CODE)
            .designUnitName(UPDATED_DESIGN_UNIT_NAME)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .equipmentCategory(UPDATED_EQUIPMENT_CATEGORY)
            .equipmentCode(UPDATED_EQUIPMENT_CODE)
            .equipmentName(UPDATED_EQUIPMENT_NAME)
            .equipmentRegCode(UPDATED_EQUIPMENT_REG_CODE)
            .equipmentRetCode(UPDATED_EQUIPMENT_RET_CODE)
            .equipmentStatus(UPDATED_EQUIPMENT_STATUS)
            .equipmentType(UPDATED_EQUIPMENT_TYPE)
            .equipmentVariety(UPDATED_EQUIPMENT_VARIETY)
            .insDate(UPDATED_INS_DATE)
            .insOrg(UPDATED_INS_ORG)
            .insOrgName(UPDATED_INS_ORG_NAME)
            .insOrgNum(UPDATED_INS_ORG_NUM)
            .insOrgUnitCode(UPDATED_INS_ORG_UNIT_CODE)
            .insRepNum(UPDATED_INS_REP_NUM)
            .manDate(UPDATED_MAN_DATE)
            .manUnitCode(UPDATED_MAN_UNIT_CODE)
            .manUnitName(UPDATED_MAN_UNIT_NAME)
            .memo(UPDATED_MEMO)
            .mnuInsOrgUnitCode(UPDATED_MNU_INS_ORG_UNIT_CODE)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .proUnitCode(UPDATED_PRO_UNIT_CODE)
            .prodNum(UPDATED_PROD_NUM)
            .repUnitDate(UPDATED_REP_UNIT_DATE)
            .repUnitName(UPDATED_REP_UNIT_NAME)
            .safetyLevel(UPDATED_SAFETY_LEVEL)
            .testLicNum(UPDATED_TEST_LIC_NUM)
            .testUnitCode(UPDATED_TEST_UNIT_CODE)
            .testUnitName(UPDATED_TEST_UNIT_NAME)
            .typeSpec(UPDATED_TYPE_SPEC)
            .useDate(UPDATED_USE_DATE)
            .useRegNum(UPDATED_USE_REG_NUM)
            .useStatus(UPDATED_USE_STATUS)
            .useStatusUpdate(UPDATED_USE_STATUS_UPDATE)
            .useUnitAddr(UPDATED_USE_UNIT_ADDR)
            .useUnitCode(UPDATED_USE_UNIT_CODE)
            .useUnitNum(UPDATED_USE_UNIT_NUM)
            .useUnitSiteAddr(UPDATED_USE_UNIT_SITE_ADDR);

        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSpecialEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSpecialEquipment))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSpecialEquipmentUpdatableFieldsEquals(
            partialUpdatedSpecialEquipment,
            getPersistedSpecialEquipment(partialUpdatedSpecialEquipment)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the specialEquipment
        restSpecialEquipmentMockMvc
            .perform(delete(ENTITY_API_URL_ID, specialEquipment.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return specialEquipmentRepository.count();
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

    protected SpecialEquipment getPersistedSpecialEquipment(SpecialEquipment specialEquipment) {
        return specialEquipmentRepository.findById(specialEquipment.getId()).orElseThrow();
    }

    protected void assertPersistedSpecialEquipmentToMatchAllProperties(SpecialEquipment expectedSpecialEquipment) {
        assertSpecialEquipmentAllPropertiesEquals(expectedSpecialEquipment, getPersistedSpecialEquipment(expectedSpecialEquipment));
    }

    protected void assertPersistedSpecialEquipmentToMatchUpdatableProperties(SpecialEquipment expectedSpecialEquipment) {
        assertSpecialEquipmentAllUpdatablePropertiesEquals(
            expectedSpecialEquipment,
            getPersistedSpecialEquipment(expectedSpecialEquipment)
        );
    }
}
