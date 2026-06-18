package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.KeyPerformanceIndexRepository;
import com.ocmms.cmms.service.KeyPerformanceIndexQueryService;
import com.ocmms.cmms.service.KeyPerformanceIndexService;
import com.ocmms.cmms.service.criteria.KeyPerformanceIndexCriteria;
import com.ocmms.cmms.service.dto.KeyPerformanceIndexDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.KeyPerformanceIndex}.
 */
@RestController
@RequestMapping("/api/key-performance-indices")
public class KeyPerformanceIndexResource {

    private static final Logger LOG = LoggerFactory.getLogger(KeyPerformanceIndexResource.class);

    private static final String ENTITY_NAME = "keyPerformanceIndex";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final KeyPerformanceIndexService keyPerformanceIndexService;

    private final KeyPerformanceIndexRepository keyPerformanceIndexRepository;

    private final KeyPerformanceIndexQueryService keyPerformanceIndexQueryService;

    public KeyPerformanceIndexResource(
        KeyPerformanceIndexService keyPerformanceIndexService,
        KeyPerformanceIndexRepository keyPerformanceIndexRepository,
        KeyPerformanceIndexQueryService keyPerformanceIndexQueryService
    ) {
        this.keyPerformanceIndexService = keyPerformanceIndexService;
        this.keyPerformanceIndexRepository = keyPerformanceIndexRepository;
        this.keyPerformanceIndexQueryService = keyPerformanceIndexQueryService;
    }

    /**
     * {@code POST  /key-performance-indices} : Create a new keyPerformanceIndex.
     *
     * @param keyPerformanceIndexDTO the keyPerformanceIndexDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new keyPerformanceIndexDTO, or with status {@code 400 (Bad Request)} if the keyPerformanceIndex has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<KeyPerformanceIndexDTO> createKeyPerformanceIndex(
        @Valid @RequestBody KeyPerformanceIndexDTO keyPerformanceIndexDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save KeyPerformanceIndex : {}", keyPerformanceIndexDTO);
        if (keyPerformanceIndexDTO.getId() != null) {
            throw new BadRequestAlertException("A new keyPerformanceIndex cannot already have an ID", ENTITY_NAME, "idexists");
        }
        keyPerformanceIndexDTO = keyPerformanceIndexService.save(keyPerformanceIndexDTO);
        return ResponseEntity.created(new URI("/api/key-performance-indices/" + keyPerformanceIndexDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, keyPerformanceIndexDTO.getId().toString()))
            .body(keyPerformanceIndexDTO);
    }

    /**
     * {@code PUT  /key-performance-indices/:id} : Updates an existing keyPerformanceIndex.
     *
     * @param id the id of the keyPerformanceIndexDTO to save.
     * @param keyPerformanceIndexDTO the keyPerformanceIndexDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated keyPerformanceIndexDTO,
     * or with status {@code 400 (Bad Request)} if the keyPerformanceIndexDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the keyPerformanceIndexDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<KeyPerformanceIndexDTO> updateKeyPerformanceIndex(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody KeyPerformanceIndexDTO keyPerformanceIndexDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update KeyPerformanceIndex : {}, {}", id, keyPerformanceIndexDTO);
        if (keyPerformanceIndexDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, keyPerformanceIndexDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!keyPerformanceIndexRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        keyPerformanceIndexDTO = keyPerformanceIndexService.update(keyPerformanceIndexDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, keyPerformanceIndexDTO.getId().toString()))
            .body(keyPerformanceIndexDTO);
    }

    /**
     * {@code PATCH  /key-performance-indices/:id} : Partial updates given fields of an existing keyPerformanceIndex, field will ignore if it is null
     *
     * @param id the id of the keyPerformanceIndexDTO to save.
     * @param keyPerformanceIndexDTO the keyPerformanceIndexDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated keyPerformanceIndexDTO,
     * or with status {@code 400 (Bad Request)} if the keyPerformanceIndexDTO is not valid,
     * or with status {@code 404 (Not Found)} if the keyPerformanceIndexDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the keyPerformanceIndexDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<KeyPerformanceIndexDTO> partialUpdateKeyPerformanceIndex(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody KeyPerformanceIndexDTO keyPerformanceIndexDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update KeyPerformanceIndex partially : {}, {}", id, keyPerformanceIndexDTO);
        if (keyPerformanceIndexDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, keyPerformanceIndexDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!keyPerformanceIndexRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<KeyPerformanceIndexDTO> result = keyPerformanceIndexService.partialUpdate(keyPerformanceIndexDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, keyPerformanceIndexDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /key-performance-indices} : get all the Key Performance Indices.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Key Performance Indices in body.
     */
    @GetMapping("")
    public ResponseEntity<List<KeyPerformanceIndexDTO>> getAllKeyPerformanceIndices(
        KeyPerformanceIndexCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get KeyPerformanceIndices by criteria: {}", criteria);

        Page<KeyPerformanceIndexDTO> page = keyPerformanceIndexQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /key-performance-indices/count} : count all the keyPerformanceIndices.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countKeyPerformanceIndices(KeyPerformanceIndexCriteria criteria) {
        LOG.debug("REST request to count KeyPerformanceIndices by criteria: {}", criteria);
        return ResponseEntity.ok().body(keyPerformanceIndexQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /key-performance-indices/:id} : get the "id" keyPerformanceIndex.
     *
     * @param id the id of the keyPerformanceIndexDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the keyPerformanceIndexDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<KeyPerformanceIndexDTO> getKeyPerformanceIndex(@PathVariable("id") Long id) {
        LOG.debug("REST request to get KeyPerformanceIndex : {}", id);
        Optional<KeyPerformanceIndexDTO> keyPerformanceIndexDTO = keyPerformanceIndexService.findOne(id);
        return ResponseUtil.wrapOrNotFound(keyPerformanceIndexDTO);
    }

    /**
     * {@code DELETE  /key-performance-indices/:id} : delete the "id" keyPerformanceIndex.
     *
     * @param id the id of the keyPerformanceIndexDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKeyPerformanceIndex(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete KeyPerformanceIndex : {}", id);
        keyPerformanceIndexService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
