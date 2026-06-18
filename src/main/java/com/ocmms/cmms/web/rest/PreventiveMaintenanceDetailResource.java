package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PreventiveMaintenanceDetailRepository;
import com.ocmms.cmms.service.PreventiveMaintenanceDetailQueryService;
import com.ocmms.cmms.service.PreventiveMaintenanceDetailService;
import com.ocmms.cmms.service.criteria.PreventiveMaintenanceDetailCriteria;
import com.ocmms.cmms.service.dto.PreventiveMaintenanceDetailDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PreventiveMaintenanceDetail}.
 */
@RestController
@RequestMapping("/api/preventive-maintenance-details")
public class PreventiveMaintenanceDetailResource {

    private static final Logger LOG = LoggerFactory.getLogger(PreventiveMaintenanceDetailResource.class);

    private static final String ENTITY_NAME = "preventiveMaintenanceDetail";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final PreventiveMaintenanceDetailService preventiveMaintenanceDetailService;

    private final PreventiveMaintenanceDetailRepository preventiveMaintenanceDetailRepository;

    private final PreventiveMaintenanceDetailQueryService preventiveMaintenanceDetailQueryService;

    public PreventiveMaintenanceDetailResource(
        PreventiveMaintenanceDetailService preventiveMaintenanceDetailService,
        PreventiveMaintenanceDetailRepository preventiveMaintenanceDetailRepository,
        PreventiveMaintenanceDetailQueryService preventiveMaintenanceDetailQueryService
    ) {
        this.preventiveMaintenanceDetailService = preventiveMaintenanceDetailService;
        this.preventiveMaintenanceDetailRepository = preventiveMaintenanceDetailRepository;
        this.preventiveMaintenanceDetailQueryService = preventiveMaintenanceDetailQueryService;
    }

    /**
     * {@code POST  /preventive-maintenance-details} : Create a new preventiveMaintenanceDetail.
     *
     * @param preventiveMaintenanceDetailDTO the preventiveMaintenanceDetailDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new preventiveMaintenanceDetailDTO, or with status {@code 400 (Bad Request)} if the preventiveMaintenanceDetail has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PreventiveMaintenanceDetailDTO> createPreventiveMaintenanceDetail(
        @Valid @RequestBody PreventiveMaintenanceDetailDTO preventiveMaintenanceDetailDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save PreventiveMaintenanceDetail : {}", preventiveMaintenanceDetailDTO);
        if (preventiveMaintenanceDetailDTO.getId() != null) {
            throw new BadRequestAlertException("A new preventiveMaintenanceDetail cannot already have an ID", ENTITY_NAME, "idexists");
        }
        preventiveMaintenanceDetailDTO = preventiveMaintenanceDetailService.save(preventiveMaintenanceDetailDTO);
        return ResponseEntity.created(new URI("/api/preventive-maintenance-details/" + preventiveMaintenanceDetailDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, preventiveMaintenanceDetailDTO.getId().toString())
            )
            .body(preventiveMaintenanceDetailDTO);
    }

    /**
     * {@code PUT  /preventive-maintenance-details/:id} : Updates an existing preventiveMaintenanceDetail.
     *
     * @param id the id of the preventiveMaintenanceDetailDTO to save.
     * @param preventiveMaintenanceDetailDTO the preventiveMaintenanceDetailDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated preventiveMaintenanceDetailDTO,
     * or with status {@code 400 (Bad Request)} if the preventiveMaintenanceDetailDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the preventiveMaintenanceDetailDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PreventiveMaintenanceDetailDTO> updatePreventiveMaintenanceDetail(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PreventiveMaintenanceDetailDTO preventiveMaintenanceDetailDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PreventiveMaintenanceDetail : {}, {}", id, preventiveMaintenanceDetailDTO);
        if (preventiveMaintenanceDetailDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, preventiveMaintenanceDetailDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!preventiveMaintenanceDetailRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        preventiveMaintenanceDetailDTO = preventiveMaintenanceDetailService.update(preventiveMaintenanceDetailDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, preventiveMaintenanceDetailDTO.getId().toString())
            )
            .body(preventiveMaintenanceDetailDTO);
    }

    /**
     * {@code PATCH  /preventive-maintenance-details/:id} : Partial updates given fields of an existing preventiveMaintenanceDetail, field will ignore if it is null
     *
     * @param id the id of the preventiveMaintenanceDetailDTO to save.
     * @param preventiveMaintenanceDetailDTO the preventiveMaintenanceDetailDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated preventiveMaintenanceDetailDTO,
     * or with status {@code 400 (Bad Request)} if the preventiveMaintenanceDetailDTO is not valid,
     * or with status {@code 404 (Not Found)} if the preventiveMaintenanceDetailDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the preventiveMaintenanceDetailDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PreventiveMaintenanceDetailDTO> partialUpdatePreventiveMaintenanceDetail(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PreventiveMaintenanceDetailDTO preventiveMaintenanceDetailDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PreventiveMaintenanceDetail partially : {}, {}", id, preventiveMaintenanceDetailDTO);
        if (preventiveMaintenanceDetailDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, preventiveMaintenanceDetailDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!preventiveMaintenanceDetailRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PreventiveMaintenanceDetailDTO> result = preventiveMaintenanceDetailService.partialUpdate(preventiveMaintenanceDetailDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, preventiveMaintenanceDetailDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /preventive-maintenance-details} : get all the Preventive Maintenance Details.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Preventive Maintenance Details in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PreventiveMaintenanceDetailDTO>> getAllPreventiveMaintenanceDetails(
        PreventiveMaintenanceDetailCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PreventiveMaintenanceDetails by criteria: {}", criteria);

        Page<PreventiveMaintenanceDetailDTO> page = preventiveMaintenanceDetailQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /preventive-maintenance-details/count} : count all the preventiveMaintenanceDetails.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPreventiveMaintenanceDetails(PreventiveMaintenanceDetailCriteria criteria) {
        LOG.debug("REST request to count PreventiveMaintenanceDetails by criteria: {}", criteria);
        return ResponseEntity.ok().body(preventiveMaintenanceDetailQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /preventive-maintenance-details/:id} : get the "id" preventiveMaintenanceDetail.
     *
     * @param id the id of the preventiveMaintenanceDetailDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the preventiveMaintenanceDetailDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PreventiveMaintenanceDetailDTO> getPreventiveMaintenanceDetail(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PreventiveMaintenanceDetail : {}", id);
        Optional<PreventiveMaintenanceDetailDTO> preventiveMaintenanceDetailDTO = preventiveMaintenanceDetailService.findOne(id);
        return ResponseUtil.wrapOrNotFound(preventiveMaintenanceDetailDTO);
    }

    /**
     * {@code DELETE  /preventive-maintenance-details/:id} : delete the "id" preventiveMaintenanceDetail.
     *
     * @param id the id of the preventiveMaintenanceDetailDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePreventiveMaintenanceDetail(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PreventiveMaintenanceDetail : {}", id);
        preventiveMaintenanceDetailService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
