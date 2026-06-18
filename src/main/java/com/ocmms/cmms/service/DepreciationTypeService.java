package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.DepreciationType;
import com.ocmms.cmms.repository.DepreciationTypeRepository;
import com.ocmms.cmms.service.dto.DepreciationTypeDTO;
import com.ocmms.cmms.service.mapper.DepreciationTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DepreciationType}.
 */
@Service
@Transactional
public class DepreciationTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(DepreciationTypeService.class);

    private final DepreciationTypeRepository depreciationTypeRepository;

    private final DepreciationTypeMapper depreciationTypeMapper;

    public DepreciationTypeService(DepreciationTypeRepository depreciationTypeRepository, DepreciationTypeMapper depreciationTypeMapper) {
        this.depreciationTypeRepository = depreciationTypeRepository;
        this.depreciationTypeMapper = depreciationTypeMapper;
    }

    /**
     * Save a depreciationType.
     *
     * @param depreciationTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public DepreciationTypeDTO save(DepreciationTypeDTO depreciationTypeDTO) {
        LOG.debug("Request to save DepreciationType : {}", depreciationTypeDTO);
        DepreciationType depreciationType = depreciationTypeMapper.toEntity(depreciationTypeDTO);
        depreciationType = depreciationTypeRepository.save(depreciationType);
        return depreciationTypeMapper.toDto(depreciationType);
    }

    /**
     * Update a depreciationType.
     *
     * @param depreciationTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public DepreciationTypeDTO update(DepreciationTypeDTO depreciationTypeDTO) {
        LOG.debug("Request to update DepreciationType : {}", depreciationTypeDTO);
        DepreciationType depreciationType = depreciationTypeMapper.toEntity(depreciationTypeDTO);
        depreciationType = depreciationTypeRepository.save(depreciationType);
        return depreciationTypeMapper.toDto(depreciationType);
    }

    /**
     * Partially update a depreciationType.
     *
     * @param depreciationTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DepreciationTypeDTO> partialUpdate(DepreciationTypeDTO depreciationTypeDTO) {
        LOG.debug("Request to partially update DepreciationType : {}", depreciationTypeDTO);

        return depreciationTypeRepository
            .findById(depreciationTypeDTO.getId())
            .map(existingDepreciationType -> {
                depreciationTypeMapper.partialUpdate(existingDepreciationType, depreciationTypeDTO);

                return existingDepreciationType;
            })
            .map(depreciationTypeRepository::save)
            .map(depreciationTypeMapper::toDto);
    }

    /**
     * Get one depreciationType by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DepreciationTypeDTO> findOne(Long id) {
        LOG.debug("Request to get DepreciationType : {}", id);
        return depreciationTypeRepository.findById(id).map(depreciationTypeMapper::toDto);
    }

    /**
     * Delete the depreciationType by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete DepreciationType : {}", id);
        depreciationTypeRepository.deleteById(id);
    }
}
