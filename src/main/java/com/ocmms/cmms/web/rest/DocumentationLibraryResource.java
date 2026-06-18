package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DocumentationLibraryRepository;
import com.ocmms.cmms.service.DocumentationLibraryQueryService;
import com.ocmms.cmms.service.DocumentationLibraryService;
import com.ocmms.cmms.service.criteria.DocumentationLibraryCriteria;
import com.ocmms.cmms.service.dto.DocumentationLibraryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DocumentationLibrary}.
 */
@RestController
@RequestMapping("/api/documentation-libraries")
public class DocumentationLibraryResource {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentationLibraryResource.class);

    private static final String ENTITY_NAME = "documentationLibrary";

    @Value("${jhipster.clientApp.name:cmmsApplication}")
    private String applicationName;

    private final DocumentationLibraryService documentationLibraryService;

    private final DocumentationLibraryRepository documentationLibraryRepository;

    private final DocumentationLibraryQueryService documentationLibraryQueryService;

    public DocumentationLibraryResource(
        DocumentationLibraryService documentationLibraryService,
        DocumentationLibraryRepository documentationLibraryRepository,
        DocumentationLibraryQueryService documentationLibraryQueryService
    ) {
        this.documentationLibraryService = documentationLibraryService;
        this.documentationLibraryRepository = documentationLibraryRepository;
        this.documentationLibraryQueryService = documentationLibraryQueryService;
    }

    /**
     * {@code POST  /documentation-libraries} : Create a new documentationLibrary.
     *
     * @param documentationLibraryDTO the documentationLibraryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new documentationLibraryDTO, or with status {@code 400 (Bad Request)} if the documentationLibrary has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DocumentationLibraryDTO> createDocumentationLibrary(
        @Valid @RequestBody DocumentationLibraryDTO documentationLibraryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save DocumentationLibrary : {}", documentationLibraryDTO);
        if (documentationLibraryDTO.getId() != null) {
            throw new BadRequestAlertException("A new documentationLibrary cannot already have an ID", ENTITY_NAME, "idexists");
        }
        documentationLibraryDTO = documentationLibraryService.save(documentationLibraryDTO);
        return ResponseEntity.created(new URI("/api/documentation-libraries/" + documentationLibraryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, documentationLibraryDTO.getId().toString()))
            .body(documentationLibraryDTO);
    }

    /**
     * {@code PUT  /documentation-libraries/:id} : Updates an existing documentationLibrary.
     *
     * @param id the id of the documentationLibraryDTO to save.
     * @param documentationLibraryDTO the documentationLibraryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentationLibraryDTO,
     * or with status {@code 400 (Bad Request)} if the documentationLibraryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the documentationLibraryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DocumentationLibraryDTO> updateDocumentationLibrary(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DocumentationLibraryDTO documentationLibraryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DocumentationLibrary : {}, {}", id, documentationLibraryDTO);
        if (documentationLibraryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentationLibraryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentationLibraryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        documentationLibraryDTO = documentationLibraryService.update(documentationLibraryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentationLibraryDTO.getId().toString()))
            .body(documentationLibraryDTO);
    }

    /**
     * {@code PATCH  /documentation-libraries/:id} : Partial updates given fields of an existing documentationLibrary, field will ignore if it is null
     *
     * @param id the id of the documentationLibraryDTO to save.
     * @param documentationLibraryDTO the documentationLibraryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentationLibraryDTO,
     * or with status {@code 400 (Bad Request)} if the documentationLibraryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the documentationLibraryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the documentationLibraryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DocumentationLibraryDTO> partialUpdateDocumentationLibrary(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DocumentationLibraryDTO documentationLibraryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DocumentationLibrary partially : {}, {}", id, documentationLibraryDTO);
        if (documentationLibraryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentationLibraryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentationLibraryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DocumentationLibraryDTO> result = documentationLibraryService.partialUpdate(documentationLibraryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentationLibraryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /documentation-libraries} : get all the Documentation Libraries.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Documentation Libraries in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DocumentationLibraryDTO>> getAllDocumentationLibraries(
        DocumentationLibraryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DocumentationLibraries by criteria: {}", criteria);

        Page<DocumentationLibraryDTO> page = documentationLibraryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /documentation-libraries/count} : count all the documentationLibraries.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDocumentationLibraries(DocumentationLibraryCriteria criteria) {
        LOG.debug("REST request to count DocumentationLibraries by criteria: {}", criteria);
        return ResponseEntity.ok().body(documentationLibraryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /documentation-libraries/:id} : get the "id" documentationLibrary.
     *
     * @param id the id of the documentationLibraryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the documentationLibraryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DocumentationLibraryDTO> getDocumentationLibrary(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DocumentationLibrary : {}", id);
        Optional<DocumentationLibraryDTO> documentationLibraryDTO = documentationLibraryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(documentationLibraryDTO);
    }

    /**
     * {@code DELETE  /documentation-libraries/:id} : delete the "id" documentationLibrary.
     *
     * @param id the id of the documentationLibraryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocumentationLibrary(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DocumentationLibrary : {}", id);
        documentationLibraryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
