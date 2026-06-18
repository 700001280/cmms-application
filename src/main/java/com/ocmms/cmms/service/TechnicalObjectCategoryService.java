package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.TechnicalObjectCategory;
import com.ocmms.cmms.repository.TechnicalObjectCategoryRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectCategoryDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.TechnicalObjectCategory}.
 */
@Service
@Transactional
public class TechnicalObjectCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(TechnicalObjectCategoryService.class);

    private final TechnicalObjectCategoryRepository technicalObjectCategoryRepository;

    private final TechnicalObjectCategoryMapper technicalObjectCategoryMapper;

    public TechnicalObjectCategoryService(
        TechnicalObjectCategoryRepository technicalObjectCategoryRepository,
        TechnicalObjectCategoryMapper technicalObjectCategoryMapper
    ) {
        this.technicalObjectCategoryRepository = technicalObjectCategoryRepository;
        this.technicalObjectCategoryMapper = technicalObjectCategoryMapper;
    }

    /**
     * Save a technicalObjectCategory.
     *
     * @param technicalObjectCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    public TechnicalObjectCategoryDTO save(TechnicalObjectCategoryDTO technicalObjectCategoryDTO) {
        LOG.debug("Request to save TechnicalObjectCategory : {}", technicalObjectCategoryDTO);
        TechnicalObjectCategory technicalObjectCategory = technicalObjectCategoryMapper.toEntity(technicalObjectCategoryDTO);
        technicalObjectCategory = technicalObjectCategoryRepository.save(technicalObjectCategory);
        return technicalObjectCategoryMapper.toDto(technicalObjectCategory);
    }

    /**
     * Update a technicalObjectCategory.
     *
     * @param technicalObjectCategoryDTO the entity to save.
     * @return the persisted entity.
     */
    public TechnicalObjectCategoryDTO update(TechnicalObjectCategoryDTO technicalObjectCategoryDTO) {
        LOG.debug("Request to update TechnicalObjectCategory : {}", technicalObjectCategoryDTO);
        TechnicalObjectCategory technicalObjectCategory = technicalObjectCategoryMapper.toEntity(technicalObjectCategoryDTO);
        technicalObjectCategory = technicalObjectCategoryRepository.save(technicalObjectCategory);
        return technicalObjectCategoryMapper.toDto(technicalObjectCategory);
    }

    /**
     * Partially update a technicalObjectCategory.
     *
     * @param technicalObjectCategoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TechnicalObjectCategoryDTO> partialUpdate(TechnicalObjectCategoryDTO technicalObjectCategoryDTO) {
        LOG.debug("Request to partially update TechnicalObjectCategory : {}", technicalObjectCategoryDTO);

        return technicalObjectCategoryRepository
            .findById(technicalObjectCategoryDTO.getId())
            .map(existingTechnicalObjectCategory -> {
                technicalObjectCategoryMapper.partialUpdate(existingTechnicalObjectCategory, technicalObjectCategoryDTO);

                return existingTechnicalObjectCategory;
            })
            .map(technicalObjectCategoryRepository::save)
            .map(technicalObjectCategoryMapper::toDto);
    }

    /**
     * Get one technicalObjectCategory by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TechnicalObjectCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get TechnicalObjectCategory : {}", id);
        return technicalObjectCategoryRepository.findById(id).map(technicalObjectCategoryMapper::toDto);
    }

    /**
     * Delete the technicalObjectCategory by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TechnicalObjectCategory : {}", id);
        technicalObjectCategoryRepository.deleteById(id);
    }
}
