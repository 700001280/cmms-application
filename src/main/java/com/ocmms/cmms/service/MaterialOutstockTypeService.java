package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MaterialOutstockType;
import com.ocmms.cmms.repository.MaterialOutstockTypeRepository;
import com.ocmms.cmms.service.dto.MaterialOutstockTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialOutstockType}.
 */
@Service
@Transactional
public class MaterialOutstockTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialOutstockTypeService.class);

    private final MaterialOutstockTypeRepository materialOutstockTypeRepository;

    private final MaterialOutstockTypeMapper materialOutstockTypeMapper;

    public MaterialOutstockTypeService(
        MaterialOutstockTypeRepository materialOutstockTypeRepository,
        MaterialOutstockTypeMapper materialOutstockTypeMapper
    ) {
        this.materialOutstockTypeRepository = materialOutstockTypeRepository;
        this.materialOutstockTypeMapper = materialOutstockTypeMapper;
    }

    /**
     * Save a materialOutstockType.
     *
     * @param materialOutstockTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialOutstockTypeDTO save(MaterialOutstockTypeDTO materialOutstockTypeDTO) {
        LOG.debug("Request to save MaterialOutstockType : {}", materialOutstockTypeDTO);
        MaterialOutstockType materialOutstockType = materialOutstockTypeMapper.toEntity(materialOutstockTypeDTO);
        materialOutstockType = materialOutstockTypeRepository.save(materialOutstockType);
        return materialOutstockTypeMapper.toDto(materialOutstockType);
    }

    /**
     * Update a materialOutstockType.
     *
     * @param materialOutstockTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialOutstockTypeDTO update(MaterialOutstockTypeDTO materialOutstockTypeDTO) {
        LOG.debug("Request to update MaterialOutstockType : {}", materialOutstockTypeDTO);
        MaterialOutstockType materialOutstockType = materialOutstockTypeMapper.toEntity(materialOutstockTypeDTO);
        materialOutstockType = materialOutstockTypeRepository.save(materialOutstockType);
        return materialOutstockTypeMapper.toDto(materialOutstockType);
    }

    /**
     * Partially update a materialOutstockType.
     *
     * @param materialOutstockTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MaterialOutstockTypeDTO> partialUpdate(MaterialOutstockTypeDTO materialOutstockTypeDTO) {
        LOG.debug("Request to partially update MaterialOutstockType : {}", materialOutstockTypeDTO);

        return materialOutstockTypeRepository
            .findById(materialOutstockTypeDTO.getId())
            .map(existingMaterialOutstockType -> {
                materialOutstockTypeMapper.partialUpdate(existingMaterialOutstockType, materialOutstockTypeDTO);

                return existingMaterialOutstockType;
            })
            .map(materialOutstockTypeRepository::save)
            .map(materialOutstockTypeMapper::toDto);
    }

    /**
     * Get one materialOutstockType by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MaterialOutstockTypeDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialOutstockType : {}", id);
        return materialOutstockTypeRepository.findById(id).map(materialOutstockTypeMapper::toDto);
    }

    /**
     * Delete the materialOutstockType by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialOutstockType : {}", id);
        materialOutstockTypeRepository.deleteById(id);
    }
}
