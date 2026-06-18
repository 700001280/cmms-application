package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PreventiveMaintenancePlanRepository;
import com.ocmms.cmms.service.PreventiveMaintenancePlanQueryService;
import com.ocmms.cmms.service.PreventiveMaintenancePlanService;
import com.ocmms.cmms.service.criteria.PreventiveMaintenancePlanCriteria;
import com.ocmms.cmms.service.dto.PreventiveMaintenancePlanDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PreventiveMaintenancePlan}.
 */
@RestController
@RequestMapping("/api/preventive-maintenance-plans")
public class PreventiveMaintenancePlanResource {

    private static final Logger LOG = LoggerFactory.getLogger(PreventiveMaintenancePlanResource.class);

    private static final String ENTITY_NAME = "preventiveMaintenancePlan";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final PreventiveMaintenancePlanService preventiveMaintenancePlanService;

    private final PreventiveMaintenancePlanRepository preventiveMaintenancePlanRepository;

    private final PreventiveMaintenancePlanQueryService preventiveMaintenancePlanQueryService;

    public PreventiveMaintenancePlanResource(
        PreventiveMaintenancePlanService preventiveMaintenancePlanService,
        PreventiveMaintenancePlanRepository preventiveMaintenancePlanRepository,
        PreventiveMaintenancePlanQueryService preventiveMaintenancePlanQueryService
    ) {
        this.preventiveMaintenancePlanService = preventiveMaintenancePlanService;
        this.preventiveMaintenancePlanRepository = preventiveMaintenancePlanRepository;
        this.preventiveMaintenancePlanQueryService = preventiveMaintenancePlanQueryService;
    }

    /**
     * {@code POST  /preventive-maintenance-plans} : Create a new preventiveMaintenancePlan.
     *
     * @param preventiveMaintenancePlanDTO the preventiveMaintenancePlanDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new preventiveMaintenancePlanDTO, or with status {@code 400 (Bad Request)} if the preventiveMaintenancePlan has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PreventiveMaintenancePlanDTO> createPreventiveMaintenancePlan(
        @Valid @RequestBody PreventiveMaintenancePlanDTO preventiveMaintenancePlanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save PreventiveMaintenancePlan : {}", preventiveMaintenancePlanDTO);
        if (preventiveMaintenancePlanDTO.getId() != null) {
            throw new BadRequestAlertException("A new preventiveMaintenancePlan cannot already have an ID", ENTITY_NAME, "idexists");
        }
        preventiveMaintenancePlanDTO = preventiveMaintenancePlanService.save(preventiveMaintenancePlanDTO);
        return ResponseEntity.created(new URI("/api/preventive-maintenance-plans/" + preventiveMaintenancePlanDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, preventiveMaintenancePlanDTO.getId().toString())
            )
            .body(preventiveMaintenancePlanDTO);
    }

    /**
     * {@code PUT  /preventive-maintenance-plans/:id} : Updates an existing preventiveMaintenancePlan.
     *
     * @param id the id of the preventiveMaintenancePlanDTO to save.
     * @param preventiveMaintenancePlanDTO the preventiveMaintenancePlanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated preventiveMaintenancePlanDTO,
     * or with status {@code 400 (Bad Request)} if the preventiveMaintenancePlanDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the preventiveMaintenancePlanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PreventiveMaintenancePlanDTO> updatePreventiveMaintenancePlan(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PreventiveMaintenancePlanDTO preventiveMaintenancePlanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PreventiveMaintenancePlan : {}, {}", id, preventiveMaintenancePlanDTO);
        if (preventiveMaintenancePlanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, preventiveMaintenancePlanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!preventiveMaintenancePlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        preventiveMaintenancePlanDTO = preventiveMaintenancePlanService.update(preventiveMaintenancePlanDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, preventiveMaintenancePlanDTO.getId().toString())
            )
            .body(preventiveMaintenancePlanDTO);
    }

    /**
     * {@code PATCH  /preventive-maintenance-plans/:id} : Partial updates given fields of an existing preventiveMaintenancePlan, field will ignore if it is null
     *
     * @param id the id of the preventiveMaintenancePlanDTO to save.
     * @param preventiveMaintenancePlanDTO the preventiveMaintenancePlanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated preventiveMaintenancePlanDTO,
     * or with status {@code 400 (Bad Request)} if the preventiveMaintenancePlanDTO is not valid,
     * or with status {@code 404 (Not Found)} if the preventiveMaintenancePlanDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the preventiveMaintenancePlanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PreventiveMaintenancePlanDTO> partialUpdatePreventiveMaintenancePlan(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PreventiveMaintenancePlanDTO preventiveMaintenancePlanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PreventiveMaintenancePlan partially : {}, {}", id, preventiveMaintenancePlanDTO);
        if (preventiveMaintenancePlanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, preventiveMaintenancePlanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!preventiveMaintenancePlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PreventiveMaintenancePlanDTO> result = preventiveMaintenancePlanService.partialUpdate(preventiveMaintenancePlanDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, preventiveMaintenancePlanDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /preventive-maintenance-plans} : get all the Preventive Maintenance Plans.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Preventive Maintenance Plans in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PreventiveMaintenancePlanDTO>> getAllPreventiveMaintenancePlans(
        PreventiveMaintenancePlanCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PreventiveMaintenancePlans by criteria: {}", criteria);

        Page<PreventiveMaintenancePlanDTO> page = preventiveMaintenancePlanQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /preventive-maintenance-plans/count} : count all the preventiveMaintenancePlans.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPreventiveMaintenancePlans(PreventiveMaintenancePlanCriteria criteria) {
        LOG.debug("REST request to count PreventiveMaintenancePlans by criteria: {}", criteria);
        return ResponseEntity.ok().body(preventiveMaintenancePlanQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /preventive-maintenance-plans/:id} : get the "id" preventiveMaintenancePlan.
     *
     * @param id the id of the preventiveMaintenancePlanDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the preventiveMaintenancePlanDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PreventiveMaintenancePlanDTO> getPreventiveMaintenancePlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PreventiveMaintenancePlan : {}", id);
        Optional<PreventiveMaintenancePlanDTO> preventiveMaintenancePlanDTO = preventiveMaintenancePlanService.findOne(id);
        return ResponseUtil.wrapOrNotFound(preventiveMaintenancePlanDTO);
    }

    /**
     * {@code DELETE  /preventive-maintenance-plans/:id} : delete the "id" preventiveMaintenancePlan.
     *
     * @param id the id of the preventiveMaintenancePlanDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePreventiveMaintenancePlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PreventiveMaintenancePlan : {}", id);
        preventiveMaintenancePlanService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
