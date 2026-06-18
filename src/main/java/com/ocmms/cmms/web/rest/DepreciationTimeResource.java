package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DepreciationTimeRepository;
import com.ocmms.cmms.service.DepreciationTimeQueryService;
import com.ocmms.cmms.service.DepreciationTimeService;
import com.ocmms.cmms.service.criteria.DepreciationTimeCriteria;
import com.ocmms.cmms.service.dto.DepreciationTimeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DepreciationTime}.
 */
@RestController
@RequestMapping("/api/depreciation-times")
public class DepreciationTimeResource {

    private static final Logger LOG = LoggerFactory.getLogger(DepreciationTimeResource.class);

    private static final String ENTITY_NAME = "depreciationTime";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final DepreciationTimeService depreciationTimeService;

    private final DepreciationTimeRepository depreciationTimeRepository;

    private final DepreciationTimeQueryService depreciationTimeQueryService;

    public DepreciationTimeResource(
        DepreciationTimeService depreciationTimeService,
        DepreciationTimeRepository depreciationTimeRepository,
        DepreciationTimeQueryService depreciationTimeQueryService
    ) {
        this.depreciationTimeService = depreciationTimeService;
        this.depreciationTimeRepository = depreciationTimeRepository;
        this.depreciationTimeQueryService = depreciationTimeQueryService;
    }

    /**
     * {@code POST  /depreciation-times} : Create a new depreciationTime.
     *
     * @param depreciationTimeDTO the depreciationTimeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new depreciationTimeDTO, or with status {@code 400 (Bad Request)} if the depreciationTime has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DepreciationTimeDTO> createDepreciationTime(@Valid @RequestBody DepreciationTimeDTO depreciationTimeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DepreciationTime : {}", depreciationTimeDTO);
        if (depreciationTimeDTO.getId() != null) {
            throw new BadRequestAlertException("A new depreciationTime cannot already have an ID", ENTITY_NAME, "idexists");
        }
        depreciationTimeDTO = depreciationTimeService.save(depreciationTimeDTO);
        return ResponseEntity.created(new URI("/api/depreciation-times/" + depreciationTimeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, depreciationTimeDTO.getId().toString()))
            .body(depreciationTimeDTO);
    }

    /**
     * {@code PUT  /depreciation-times/:id} : Updates an existing depreciationTime.
     *
     * @param id the id of the depreciationTimeDTO to save.
     * @param depreciationTimeDTO the depreciationTimeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated depreciationTimeDTO,
     * or with status {@code 400 (Bad Request)} if the depreciationTimeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the depreciationTimeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DepreciationTimeDTO> updateDepreciationTime(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DepreciationTimeDTO depreciationTimeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DepreciationTime : {}, {}", id, depreciationTimeDTO);
        if (depreciationTimeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, depreciationTimeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!depreciationTimeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        depreciationTimeDTO = depreciationTimeService.update(depreciationTimeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, depreciationTimeDTO.getId().toString()))
            .body(depreciationTimeDTO);
    }

    /**
     * {@code PATCH  /depreciation-times/:id} : Partial updates given fields of an existing depreciationTime, field will ignore if it is null
     *
     * @param id the id of the depreciationTimeDTO to save.
     * @param depreciationTimeDTO the depreciationTimeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated depreciationTimeDTO,
     * or with status {@code 400 (Bad Request)} if the depreciationTimeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the depreciationTimeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the depreciationTimeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DepreciationTimeDTO> partialUpdateDepreciationTime(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DepreciationTimeDTO depreciationTimeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DepreciationTime partially : {}, {}", id, depreciationTimeDTO);
        if (depreciationTimeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, depreciationTimeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!depreciationTimeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DepreciationTimeDTO> result = depreciationTimeService.partialUpdate(depreciationTimeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, depreciationTimeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /depreciation-times} : get all the Depreciation Times.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Depreciation Times in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DepreciationTimeDTO>> getAllDepreciationTimes(
        DepreciationTimeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DepreciationTimes by criteria: {}", criteria);

        Page<DepreciationTimeDTO> page = depreciationTimeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /depreciation-times/count} : count all the depreciationTimes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDepreciationTimes(DepreciationTimeCriteria criteria) {
        LOG.debug("REST request to count DepreciationTimes by criteria: {}", criteria);
        return ResponseEntity.ok().body(depreciationTimeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /depreciation-times/:id} : get the "id" depreciationTime.
     *
     * @param id the id of the depreciationTimeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the depreciationTimeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DepreciationTimeDTO> getDepreciationTime(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DepreciationTime : {}", id);
        Optional<DepreciationTimeDTO> depreciationTimeDTO = depreciationTimeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(depreciationTimeDTO);
    }

    /**
     * {@code DELETE  /depreciation-times/:id} : delete the "id" depreciationTime.
     *
     * @param id the id of the depreciationTimeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepreciationTime(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DepreciationTime : {}", id);
        depreciationTimeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
