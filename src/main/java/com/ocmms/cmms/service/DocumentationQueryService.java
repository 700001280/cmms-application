package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.Documentation;
import com.ocmms.cmms.repository.DocumentationRepository;
import com.ocmms.cmms.service.criteria.DocumentationCriteria;
import com.ocmms.cmms.service.dto.DocumentationDTO;
import com.ocmms.cmms.service.mapper.DocumentationMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Documentation} entities in the database.
 * The main input is a {@link DocumentationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DocumentationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DocumentationQueryService extends QueryService<Documentation> {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentationQueryService.class);

    private final DocumentationRepository documentationRepository;

    private final DocumentationMapper documentationMapper;

    public DocumentationQueryService(DocumentationRepository documentationRepository, DocumentationMapper documentationMapper) {
        this.documentationRepository = documentationRepository;
        this.documentationMapper = documentationMapper;
    }

    /**
     * Return a {@link Page} of {@link DocumentationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DocumentationDTO> findByCriteria(DocumentationCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Documentation> specification = createSpecification(criteria);
        return documentationRepository.findAll(specification, page).map(documentationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DocumentationCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Documentation> specification = createSpecification(criteria);
        return documentationRepository.count(specification);
    }

    /**
     * Function to convert {@link DocumentationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Documentation> createSpecification(DocumentationCriteria criteria) {
        Specification<Documentation> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), Documentation_.id),
                    buildStringSpecification(criteria.getFilename(), Documentation_.filename),
                    buildStringSpecification(criteria.getFilepath(), Documentation_.filepath),
                    buildStringSpecification(criteria.getFiletype(), Documentation_.filetype),
                    buildRangeSpecification(criteria.getLength(), Documentation_.length),
                    buildStringSpecification(criteria.getMd5code(), Documentation_.md5code),
                    buildStringSpecification(criteria.getOriginalFileName(), Documentation_.originalFileName),
                    buildStringSpecification(criteria.getShaValue(), Documentation_.shaValue),
                    buildRangeSpecification(criteria.getUploadDate(), Documentation_.uploadDate)
                )
            );
        }
        return specification;
    }
}
