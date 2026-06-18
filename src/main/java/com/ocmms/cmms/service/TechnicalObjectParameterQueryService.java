package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.TechnicalObjectParameter;
import com.ocmms.cmms.repository.TechnicalObjectParameterRepository;
import com.ocmms.cmms.service.criteria.TechnicalObjectParameterCriteria;
import com.ocmms.cmms.service.dto.TechnicalObjectParameterDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectParameterMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TechnicalObjectParameter} entities in the database.
 * The main input is a {@link TechnicalObjectParameterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TechnicalObjectParameterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TechnicalObjectParameterQueryService extends QueryService<TechnicalObjectParameter> {

    private static final Logger LOG = LoggerFactory.getLogger(TechnicalObjectParameterQueryService.class);

    private final TechnicalObjectParameterRepository technicalObjectParameterRepository;

    private final TechnicalObjectParameterMapper technicalObjectParameterMapper;

    public TechnicalObjectParameterQueryService(
        TechnicalObjectParameterRepository technicalObjectParameterRepository,
        TechnicalObjectParameterMapper technicalObjectParameterMapper
    ) {
        this.technicalObjectParameterRepository = technicalObjectParameterRepository;
        this.technicalObjectParameterMapper = technicalObjectParameterMapper;
    }

    /**
     * Return a {@link Page} of {@link TechnicalObjectParameterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TechnicalObjectParameterDTO> findByCriteria(TechnicalObjectParameterCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TechnicalObjectParameter> specification = createSpecification(criteria);
        return technicalObjectParameterRepository.findAll(specification, page).map(technicalObjectParameterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TechnicalObjectParameterCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TechnicalObjectParameter> specification = createSpecification(criteria);
        return technicalObjectParameterRepository.count(specification);
    }

    /**
     * Function to convert {@link TechnicalObjectParameterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TechnicalObjectParameter> createSpecification(TechnicalObjectParameterCriteria criteria) {
        Specification<TechnicalObjectParameter> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), TechnicalObjectParameter_.id),
                    buildStringSpecification(criteria.getParameterName(), TechnicalObjectParameter_.parameterName),
                    buildStringSpecification(criteria.getParameterValue(), TechnicalObjectParameter_.parameterValue)
                )
            );
        }
        return specification;
    }
}
