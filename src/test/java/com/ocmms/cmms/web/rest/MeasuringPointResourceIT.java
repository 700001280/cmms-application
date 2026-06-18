package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MeasuringPointAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MeasuringPoint;
import com.ocmms.cmms.repository.MeasuringPointRepository;
import com.ocmms.cmms.service.dto.MeasuringPointDTO;
import com.ocmms.cmms.service.mapper.MeasuringPointMapper;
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
 * Integration tests for the {@link MeasuringPointResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MeasuringPointResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_TAG = "AAAAAAAAAA";
    private static final String UPDATED_TAG = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/measuring-points";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MeasuringPointRepository measuringPointRepository;

    @Autowired
    private MeasuringPointMapper measuringPointMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMeasuringPointMockMvc;

    private MeasuringPoint measuringPoint;

    private MeasuringPoint insertedMeasuringPoint;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MeasuringPoint createEntity() {
        return new MeasuringPoint().description(DEFAULT_DESCRIPTION).location(DEFAULT_LOCATION).tag(DEFAULT_TAG);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MeasuringPoint createUpdatedEntity() {
        return new MeasuringPoint().description(UPDATED_DESCRIPTION).location(UPDATED_LOCATION).tag(UPDATED_TAG);
    }

    @BeforeEach
    void initTest() {
        measuringPoint = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMeasuringPoint != null) {
            measuringPointRepository.delete(insertedMeasuringPoint);
            insertedMeasuringPoint = null;
        }
    }

    @Test
    @Transactional
    void createMeasuringPoint() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);
        var returnedMeasuringPointDTO = om.readValue(
            restMeasuringPointMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(measuringPointDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MeasuringPointDTO.class
        );

        // Validate the MeasuringPoint in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMeasuringPoint = measuringPointMapper.toEntity(returnedMeasuringPointDTO);
        assertMeasuringPointUpdatableFieldsEquals(returnedMeasuringPoint, getPersistedMeasuringPoint(returnedMeasuringPoint));

        insertedMeasuringPoint = returnedMeasuringPoint;
    }

    @Test
    @Transactional
    void createMeasuringPointWithExistingId() throws Exception {
        // Create the MeasuringPoint with an existing ID
        measuringPoint.setId(1L);
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMeasuringPointMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(measuringPointDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkTagIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        measuringPoint.setTag(null);

        // Create the MeasuringPoint, which fails.
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        restMeasuringPointMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(measuringPointDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMeasuringPoints() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(measuringPoint.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)));
    }

    @Test
    @Transactional
    void getMeasuringPoint() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get the measuringPoint
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL_ID, measuringPoint.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(measuringPoint.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.tag").value(DEFAULT_TAG));
    }

    @Test
    @Transactional
    void getMeasuringPointsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        Long id = measuringPoint.getId();

        defaultMeasuringPointFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMeasuringPointFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMeasuringPointFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where description equals to
        defaultMeasuringPointFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where description in
        defaultMeasuringPointFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where description is not null
        defaultMeasuringPointFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where description contains
        defaultMeasuringPointFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where description does not contain
        defaultMeasuringPointFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where location equals to
        defaultMeasuringPointFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where location in
        defaultMeasuringPointFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where location is not null
        defaultMeasuringPointFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where location contains
        defaultMeasuringPointFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where location does not contain
        defaultMeasuringPointFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByTagIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where tag equals to
        defaultMeasuringPointFiltering("tag.equals=" + DEFAULT_TAG, "tag.equals=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByTagIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where tag in
        defaultMeasuringPointFiltering("tag.in=" + DEFAULT_TAG + "," + UPDATED_TAG, "tag.in=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByTagIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where tag is not null
        defaultMeasuringPointFiltering("tag.specified=true", "tag.specified=false");
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByTagContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where tag contains
        defaultMeasuringPointFiltering("tag.contains=" + DEFAULT_TAG, "tag.contains=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllMeasuringPointsByTagNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        // Get all the measuringPointList where tag does not contain
        defaultMeasuringPointFiltering("tag.doesNotContain=" + UPDATED_TAG, "tag.doesNotContain=" + DEFAULT_TAG);
    }

    private void defaultMeasuringPointFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMeasuringPointShouldBeFound(shouldBeFound);
        defaultMeasuringPointShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMeasuringPointShouldBeFound(String filter) throws Exception {
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(measuringPoint.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)));

        // Check, that the count call also returns 1
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMeasuringPointShouldNotBeFound(String filter) throws Exception {
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMeasuringPointMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMeasuringPoint() throws Exception {
        // Get the measuringPoint
        restMeasuringPointMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMeasuringPoint() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the measuringPoint
        MeasuringPoint updatedMeasuringPoint = measuringPointRepository.findById(measuringPoint.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMeasuringPoint are not directly saved in db
        em.detach(updatedMeasuringPoint);
        updatedMeasuringPoint.description(UPDATED_DESCRIPTION).location(UPDATED_LOCATION).tag(UPDATED_TAG);
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(updatedMeasuringPoint);

        restMeasuringPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, measuringPointDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(measuringPointDTO))
            )
            .andExpect(status().isOk());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMeasuringPointToMatchAllProperties(updatedMeasuringPoint);
    }

    @Test
    @Transactional
    void putNonExistingMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, measuringPointDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(measuringPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(measuringPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(measuringPointDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMeasuringPointWithPatch() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the measuringPoint using partial update
        MeasuringPoint partialUpdatedMeasuringPoint = new MeasuringPoint();
        partialUpdatedMeasuringPoint.setId(measuringPoint.getId());

        partialUpdatedMeasuringPoint.description(UPDATED_DESCRIPTION).location(UPDATED_LOCATION).tag(UPDATED_TAG);

        restMeasuringPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMeasuringPoint.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMeasuringPoint))
            )
            .andExpect(status().isOk());

        // Validate the MeasuringPoint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMeasuringPointUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMeasuringPoint, measuringPoint),
            getPersistedMeasuringPoint(measuringPoint)
        );
    }

    @Test
    @Transactional
    void fullUpdateMeasuringPointWithPatch() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the measuringPoint using partial update
        MeasuringPoint partialUpdatedMeasuringPoint = new MeasuringPoint();
        partialUpdatedMeasuringPoint.setId(measuringPoint.getId());

        partialUpdatedMeasuringPoint.description(UPDATED_DESCRIPTION).location(UPDATED_LOCATION).tag(UPDATED_TAG);

        restMeasuringPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMeasuringPoint.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMeasuringPoint))
            )
            .andExpect(status().isOk());

        // Validate the MeasuringPoint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMeasuringPointUpdatableFieldsEquals(partialUpdatedMeasuringPoint, getPersistedMeasuringPoint(partialUpdatedMeasuringPoint));
    }

    @Test
    @Transactional
    void patchNonExistingMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, measuringPointDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(measuringPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(measuringPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMeasuringPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        measuringPoint.setId(longCount.incrementAndGet());

        // Create the MeasuringPoint
        MeasuringPointDTO measuringPointDTO = measuringPointMapper.toDto(measuringPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMeasuringPointMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(measuringPointDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MeasuringPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMeasuringPoint() throws Exception {
        // Initialize the database
        insertedMeasuringPoint = measuringPointRepository.saveAndFlush(measuringPoint);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the measuringPoint
        restMeasuringPointMockMvc
            .perform(delete(ENTITY_API_URL_ID, measuringPoint.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return measuringPointRepository.count();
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

    protected MeasuringPoint getPersistedMeasuringPoint(MeasuringPoint measuringPoint) {
        return measuringPointRepository.findById(measuringPoint.getId()).orElseThrow();
    }

    protected void assertPersistedMeasuringPointToMatchAllProperties(MeasuringPoint expectedMeasuringPoint) {
        assertMeasuringPointAllPropertiesEquals(expectedMeasuringPoint, getPersistedMeasuringPoint(expectedMeasuringPoint));
    }

    protected void assertPersistedMeasuringPointToMatchUpdatableProperties(MeasuringPoint expectedMeasuringPoint) {
        assertMeasuringPointAllUpdatablePropertiesEquals(expectedMeasuringPoint, getPersistedMeasuringPoint(expectedMeasuringPoint));
    }
}
