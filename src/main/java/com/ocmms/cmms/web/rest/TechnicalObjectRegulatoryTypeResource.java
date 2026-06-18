package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.TechnicalObjectRegulatoryTypeRepository;
import com.ocmms.cmms.service.TechnicalObjectRegulatoryTypeQueryService;
import com.ocmms.cmms.service.TechnicalObjectRegulatoryTypeService;
import com.ocmms.cmms.service.criteria.TechnicalObjectRegulatoryTypeCriteria;
import com.ocmms.cmms.service.dto.TechnicalObjectRegulatoryTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.TechnicalObjectRegulatoryType}.
 */
@RestController
@RequestMapping("/api/technical-object-regulatory-types")
public class TechnicalObjectRegulatoryTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(TechnicalObjectRegulatoryTypeResource.class);

    private static final String ENTITY_NAME = "technicalObjectRegulatoryType";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final TechnicalObjectRegulatoryTypeService technicalObjectRegulatoryTypeService;

    private final TechnicalObjectRegulatoryTypeRepository technicalObjectRegulatoryTypeRepository;

    private final TechnicalObjectRegulatoryTypeQueryService technicalObjectRegulatoryTypeQueryService;

    public TechnicalObjectRegulatoryTypeResource(
        TechnicalObjectRegulatoryTypeService technicalObjectRegulatoryTypeService,
        TechnicalObjectRegulatoryTypeRepository technicalObjectRegulatoryTypeRepository,
        TechnicalObjectRegulatoryTypeQueryService technicalObjectRegulatoryTypeQueryService
    ) {
        this.technicalObjectRegulatoryTypeService = technicalObjectRegulatoryTypeService;
        this.technicalObjectRegulatoryTypeRepository = technicalObjectRegulatoryTypeRepository;
        this.technicalObjectRegulatoryTypeQueryService = technicalObjectRegulatoryTypeQueryService;
    }

    /**
     * {@code POST  /technical-object-regulatory-types} : Create a new technicalObjectRegulatoryType.
     *
     * @param technicalObjectRegulatoryTypeDTO the technicalObjectRegulatoryTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new technicalObjectRegulatoryTypeDTO, or with status {@code 400 (Bad Request)} if the technicalObjectRegulatoryType has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TechnicalObjectRegulatoryTypeDTO> createTechnicalObjectRegulatoryType(
        @Valid @RequestBody TechnicalObjectRegulatoryTypeDTO technicalObjectRegulatoryTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save TechnicalObjectRegulatoryType : {}", technicalObjectRegulatoryTypeDTO);
        if (technicalObjectRegulatoryTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new technicalObjectRegulatoryType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        technicalObjectRegulatoryTypeDTO = technicalObjectRegulatoryTypeService.save(technicalObjectRegulatoryTypeDTO);
        return ResponseEntity.created(new URI("/api/technical-object-regulatory-types/" + technicalObjectRegulatoryTypeDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(
                    applicationName,
                    true,
                    ENTITY_NAME,
                    technicalObjectRegulatoryTypeDTO.getId().toString()
                )
            )
            .body(technicalObjectRegulatoryTypeDTO);
    }

    /**
     * {@code PUT  /technical-object-regulatory-types/:id} : Updates an existing technicalObjectRegulatoryType.
     *
     * @param id the id of the technicalObjectRegulatoryTypeDTO to save.
     * @param technicalObjectRegulatoryTypeDTO the technicalObjectRegulatoryTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated technicalObjectRegulatoryTypeDTO,
     * or with status {@code 400 (Bad Request)} if the technicalObjectRegulatoryTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the technicalObjectRegulatoryTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TechnicalObjectRegulatoryTypeDTO> updateTechnicalObjectRegulatoryType(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TechnicalObjectRegulatoryTypeDTO technicalObjectRegulatoryTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TechnicalObjectRegulatoryType : {}, {}", id, technicalObjectRegulatoryTypeDTO);
        if (technicalObjectRegulatoryTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, technicalObjectRegulatoryTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!technicalObjectRegulatoryTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        technicalObjectRegulatoryTypeDTO = technicalObjectRegulatoryTypeService.update(technicalObjectRegulatoryTypeDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, technicalObjectRegulatoryTypeDTO.getId().toString())
            )
            .body(technicalObjectRegulatoryTypeDTO);
    }

    /**
     * {@code PATCH  /technical-object-regulatory-types/:id} : Partial updates given fields of an existing technicalObjectRegulatoryType, field will ignore if it is null
     *
     * @param id the id of the technicalObjectRegulatoryTypeDTO to save.
     * @param technicalObjectRegulatoryTypeDTO the technicalObjectRegulatoryTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated technicalObjectRegulatoryTypeDTO,
     * or with status {@code 400 (Bad Request)} if the technicalObjectRegulatoryTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the technicalObjectRegulatoryTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the technicalObjectRegulatoryTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TechnicalObjectRegulatoryTypeDTO> partialUpdateTechnicalObjectRegulatoryType(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TechnicalObjectRegulatoryTypeDTO technicalObjectRegulatoryTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TechnicalObjectRegulatoryType partially : {}, {}", id, technicalObjectRegulatoryTypeDTO);
        if (technicalObjectRegulatoryTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, technicalObjectRegulatoryTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!technicalObjectRegulatoryTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TechnicalObjectRegulatoryTypeDTO> result = technicalObjectRegulatoryTypeService.partialUpdate(
            technicalObjectRegulatoryTypeDTO
        );

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, technicalObjectRegulatoryTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /technical-object-regulatory-types} : get all the Technical Object Regulatory Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Technical Object Regulatory Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TechnicalObjectRegulatoryTypeDTO>> getAllTechnicalObjectRegulatoryTypes(
        TechnicalObjectRegulatoryTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TechnicalObjectRegulatoryTypes by criteria: {}", criteria);

        Page<TechnicalObjectRegulatoryTypeDTO> page = technicalObjectRegulatoryTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /technical-object-regulatory-types/count} : count all the technicalObjectRegulatoryTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTechnicalObjectRegulatoryTypes(TechnicalObjectRegulatoryTypeCriteria criteria) {
        LOG.debug("REST request to count TechnicalObjectRegulatoryTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(technicalObjectRegulatoryTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /technical-object-regulatory-types/:id} : get the "id" technicalObjectRegulatoryType.
     *
     * @param id the id of the technicalObjectRegulatoryTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the technicalObjectRegulatoryTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TechnicalObjectRegulatoryTypeDTO> getTechnicalObjectRegulatoryType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TechnicalObjectRegulatoryType : {}", id);
        Optional<TechnicalObjectRegulatoryTypeDTO> technicalObjectRegulatoryTypeDTO = technicalObjectRegulatoryTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(technicalObjectRegulatoryTypeDTO);
    }

    /**
     * {@code DELETE  /technical-object-regulatory-types/:id} : delete the "id" technicalObjectRegulatoryType.
     *
     * @param id the id of the technicalObjectRegulatoryTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTechnicalObjectRegulatoryType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TechnicalObjectRegulatoryType : {}", id);
        technicalObjectRegulatoryTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
