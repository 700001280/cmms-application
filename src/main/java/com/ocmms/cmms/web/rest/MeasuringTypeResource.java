package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MeasuringTypeRepository;
import com.ocmms.cmms.service.MeasuringTypeQueryService;
import com.ocmms.cmms.service.MeasuringTypeService;
import com.ocmms.cmms.service.criteria.MeasuringTypeCriteria;
import com.ocmms.cmms.service.dto.MeasuringTypeDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.MeasuringType}.
 */
@RestController
@RequestMapping("/api/measuring-types")
public class MeasuringTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(MeasuringTypeResource.class);

    private static final String ENTITY_NAME = "measuringType";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final MeasuringTypeService measuringTypeService;

    private final MeasuringTypeRepository measuringTypeRepository;

    private final MeasuringTypeQueryService measuringTypeQueryService;

    public MeasuringTypeResource(
        MeasuringTypeService measuringTypeService,
        MeasuringTypeRepository measuringTypeRepository,
        MeasuringTypeQueryService measuringTypeQueryService
    ) {
        this.measuringTypeService = measuringTypeService;
        this.measuringTypeRepository = measuringTypeRepository;
        this.measuringTypeQueryService = measuringTypeQueryService;
    }

    /**
     * {@code POST  /measuring-types} : Create a new measuringType.
     *
     * @param measuringTypeDTO the measuringTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new measuringTypeDTO, or with status {@code 400 (Bad Request)} if the measuringType has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MeasuringTypeDTO> createMeasuringType(@Valid @RequestBody MeasuringTypeDTO measuringTypeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MeasuringType : {}", measuringTypeDTO);
        if (measuringTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new measuringType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        measuringTypeDTO = measuringTypeService.save(measuringTypeDTO);
        return ResponseEntity.created(new URI("/api/measuring-types/" + measuringTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, measuringTypeDTO.getId().toString()))
            .body(measuringTypeDTO);
    }

    /**
     * {@code PUT  /measuring-types/:id} : Updates an existing measuringType.
     *
     * @param id the id of the measuringTypeDTO to save.
     * @param measuringTypeDTO the measuringTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated measuringTypeDTO,
     * or with status {@code 400 (Bad Request)} if the measuringTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the measuringTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MeasuringTypeDTO> updateMeasuringType(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MeasuringTypeDTO measuringTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MeasuringType : {}, {}", id, measuringTypeDTO);
        if (measuringTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, measuringTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!measuringTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        measuringTypeDTO = measuringTypeService.update(measuringTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, measuringTypeDTO.getId().toString()))
            .body(measuringTypeDTO);
    }

    /**
     * {@code PATCH  /measuring-types/:id} : Partial updates given fields of an existing measuringType, field will ignore if it is null
     *
     * @param id the id of the measuringTypeDTO to save.
     * @param measuringTypeDTO the measuringTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated measuringTypeDTO,
     * or with status {@code 400 (Bad Request)} if the measuringTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the measuringTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the measuringTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MeasuringTypeDTO> partialUpdateMeasuringType(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MeasuringTypeDTO measuringTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update MeasuringType partially : {}, {}", id, measuringTypeDTO);
        if (measuringTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, measuringTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!measuringTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MeasuringTypeDTO> result = measuringTypeService.partialUpdate(measuringTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, measuringTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /measuring-types} : get all the Measuring Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Measuring Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MeasuringTypeDTO>> getAllMeasuringTypes(
        MeasuringTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MeasuringTypes by criteria: {}", criteria);

        Page<MeasuringTypeDTO> page = measuringTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /measuring-types/count} : count all the measuringTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMeasuringTypes(MeasuringTypeCriteria criteria) {
        LOG.debug("REST request to count MeasuringTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(measuringTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /measuring-types/:id} : get the "id" measuringType.
     *
     * @param id the id of the measuringTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the measuringTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MeasuringTypeDTO> getMeasuringType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MeasuringType : {}", id);
        Optional<MeasuringTypeDTO> measuringTypeDTO = measuringTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(measuringTypeDTO);
    }

    /**
     * {@code DELETE  /measuring-types/:id} : delete the "id" measuringType.
     *
     * @param id the id of the measuringTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeasuringType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MeasuringType : {}", id);
        measuringTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
