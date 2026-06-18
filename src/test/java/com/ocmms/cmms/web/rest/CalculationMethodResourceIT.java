package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.CalculationMethodAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.CalculationMethod;
import com.ocmms.cmms.repository.CalculationMethodRepository;
import com.ocmms.cmms.service.dto.CalculationMethodDTO;
import com.ocmms.cmms.service.mapper.CalculationMethodMapper;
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
 * Integration tests for the {@link CalculationMethodResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CalculationMethodResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/calculation-methods";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CalculationMethodRepository calculationMethodRepository;

    @Autowired
    private CalculationMethodMapper calculationMethodMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCalculationMethodMockMvc;

    private CalculationMethod calculationMethod;

    private CalculationMethod insertedCalculationMethod;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalculationMethod createEntity() {
        return new CalculationMethod().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION).memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CalculationMethod createUpdatedEntity() {
        return new CalculationMethod().code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        calculationMethod = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCalculationMethod != null) {
            calculationMethodRepository.delete(insertedCalculationMethod);
            insertedCalculationMethod = null;
        }
    }

    @Test
    @Transactional
    void createCalculationMethod() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);
        var returnedCalculationMethodDTO = om.readValue(
            restCalculationMethodMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calculationMethodDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CalculationMethodDTO.class
        );

        // Validate the CalculationMethod in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCalculationMethod = calculationMethodMapper.toEntity(returnedCalculationMethodDTO);
        assertCalculationMethodUpdatableFieldsEquals(returnedCalculationMethod, getPersistedCalculationMethod(returnedCalculationMethod));

        insertedCalculationMethod = returnedCalculationMethod;
    }

    @Test
    @Transactional
    void createCalculationMethodWithExistingId() throws Exception {
        // Create the CalculationMethod with an existing ID
        calculationMethod.setId(1L);
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCalculationMethodMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calculationMethodDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calculationMethod.setCode(null);

        // Create the CalculationMethod, which fails.
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        restCalculationMethodMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calculationMethodDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        calculationMethod.setDescription(null);

        // Create the CalculationMethod, which fails.
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        restCalculationMethodMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calculationMethodDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCalculationMethods() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calculationMethod.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @Test
    @Transactional
    void getCalculationMethod() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get the calculationMethod
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL_ID, calculationMethod.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(calculationMethod.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getCalculationMethodsByIdFiltering() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        Long id = calculationMethod.getId();

        defaultCalculationMethodFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCalculationMethodFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCalculationMethodFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where code equals to
        defaultCalculationMethodFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where code in
        defaultCalculationMethodFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where code is not null
        defaultCalculationMethodFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where code contains
        defaultCalculationMethodFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where code does not contain
        defaultCalculationMethodFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where description equals to
        defaultCalculationMethodFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where description in
        defaultCalculationMethodFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where description is not null
        defaultCalculationMethodFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where description contains
        defaultCalculationMethodFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where description does not contain
        defaultCalculationMethodFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where memo equals to
        defaultCalculationMethodFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where memo in
        defaultCalculationMethodFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where memo is not null
        defaultCalculationMethodFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where memo contains
        defaultCalculationMethodFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCalculationMethodsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        // Get all the calculationMethodList where memo does not contain
        defaultCalculationMethodFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    private void defaultCalculationMethodFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCalculationMethodShouldBeFound(shouldBeFound);
        defaultCalculationMethodShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCalculationMethodShouldBeFound(String filter) throws Exception {
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(calculationMethod.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCalculationMethodShouldNotBeFound(String filter) throws Exception {
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCalculationMethodMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCalculationMethod() throws Exception {
        // Get the calculationMethod
        restCalculationMethodMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCalculationMethod() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calculationMethod
        CalculationMethod updatedCalculationMethod = calculationMethodRepository.findById(calculationMethod.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCalculationMethod are not directly saved in db
        em.detach(updatedCalculationMethod);
        updatedCalculationMethod.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(updatedCalculationMethod);

        restCalculationMethodMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calculationMethodDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calculationMethodDTO))
            )
            .andExpect(status().isOk());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCalculationMethodToMatchAllProperties(updatedCalculationMethod);
    }

    @Test
    @Transactional
    void putNonExistingCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(
                put(ENTITY_API_URL_ID, calculationMethodDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calculationMethodDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(calculationMethodDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(calculationMethodDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCalculationMethodWithPatch() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calculationMethod using partial update
        CalculationMethod partialUpdatedCalculationMethod = new CalculationMethod();
        partialUpdatedCalculationMethod.setId(calculationMethod.getId());

        restCalculationMethodMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalculationMethod.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalculationMethod))
            )
            .andExpect(status().isOk());

        // Validate the CalculationMethod in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalculationMethodUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCalculationMethod, calculationMethod),
            getPersistedCalculationMethod(calculationMethod)
        );
    }

    @Test
    @Transactional
    void fullUpdateCalculationMethodWithPatch() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the calculationMethod using partial update
        CalculationMethod partialUpdatedCalculationMethod = new CalculationMethod();
        partialUpdatedCalculationMethod.setId(calculationMethod.getId());

        partialUpdatedCalculationMethod.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);

        restCalculationMethodMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCalculationMethod.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCalculationMethod))
            )
            .andExpect(status().isOk());

        // Validate the CalculationMethod in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCalculationMethodUpdatableFieldsEquals(
            partialUpdatedCalculationMethod,
            getPersistedCalculationMethod(partialUpdatedCalculationMethod)
        );
    }

    @Test
    @Transactional
    void patchNonExistingCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, calculationMethodDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calculationMethodDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(calculationMethodDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCalculationMethod() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        calculationMethod.setId(longCount.incrementAndGet());

        // Create the CalculationMethod
        CalculationMethodDTO calculationMethodDTO = calculationMethodMapper.toDto(calculationMethod);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCalculationMethodMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(calculationMethodDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CalculationMethod in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCalculationMethod() throws Exception {
        // Initialize the database
        insertedCalculationMethod = calculationMethodRepository.saveAndFlush(calculationMethod);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the calculationMethod
        restCalculationMethodMockMvc
            .perform(delete(ENTITY_API_URL_ID, calculationMethod.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return calculationMethodRepository.count();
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

    protected CalculationMethod getPersistedCalculationMethod(CalculationMethod calculationMethod) {
        return calculationMethodRepository.findById(calculationMethod.getId()).orElseThrow();
    }

    protected void assertPersistedCalculationMethodToMatchAllProperties(CalculationMethod expectedCalculationMethod) {
        assertCalculationMethodAllPropertiesEquals(expectedCalculationMethod, getPersistedCalculationMethod(expectedCalculationMethod));
    }

    protected void assertPersistedCalculationMethodToMatchUpdatableProperties(CalculationMethod expectedCalculationMethod) {
        assertCalculationMethodAllUpdatablePropertiesEquals(
            expectedCalculationMethod,
            getPersistedCalculationMethod(expectedCalculationMethod)
        );
    }
}
