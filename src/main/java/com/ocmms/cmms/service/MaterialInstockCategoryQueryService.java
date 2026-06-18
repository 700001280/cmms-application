package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.MaterialInstockCategory;
import com.ocmms.cmms.repository.MaterialInstockCategoryRepository;
import com.ocmms.cmms.service.criteria.MaterialInstockCategoryCriteria;
import com.ocmms.cmms.service.dto.MaterialInstockCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockCategoryMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link MaterialInstockCategory} entities in the database.
 * The main input is a {@link MaterialInstockCategoryCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MaterialInstockCategoryDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MaterialInstockCategoryQueryService extends QueryService<MaterialInstockCategory> {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInstockCategoryQueryService.class);

    private final MaterialInstockCategoryRepository materialInstockCategoryRepository;

    private final MaterialInstockCategoryMapper materialInstockCategoryMapper;

    public MaterialInstockCategoryQueryService(
        MaterialInstockCategoryRepository materialInstockCategoryRepository,
        MaterialInstockCategoryMapper materialInstockCategoryMapper
    ) {
        this.materialInstockCategoryRepository = materialInstockCategoryRepository;
        this.materialInstockCategoryMapper = materialInstockCategoryMapper;
    }

    /**
     * Return a {@link Page} of {@link MaterialInstockCategoryDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MaterialInstockCategoryDTO> findByCriteria(MaterialInstockCategoryCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MaterialInstockCategory> specification = createSpecification(criteria);
        return materialInstockCategoryRepository.findAll(specification, page).map(materialInstockCategoryMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MaterialInstockCategoryCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MaterialInstockCategory> specification = createSpecification(criteria);
        return materialInstockCategoryRepository.count(specification);
    }

    /**
     * Function to convert {@link MaterialInstockCategoryCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MaterialInstockCategory> createSpecification(MaterialInstockCategoryCriteria criteria) {
        Specification<MaterialInstockCategory> specification = Specification.unrestricted();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), MaterialInstockCategory_.id),
                    buildStringSpecification(criteria.getDescription(), MaterialInstockCategory_.description),
                    buildStringSpecification(criteria.getType(), MaterialInstockCategory_.type)
                )
            );
        }
        return specification;
    }
}
