package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MaterialOutstockInformation;
import com.ocmms.cmms.repository.MaterialOutstockInformationRepository;
import com.ocmms.cmms.service.dto.MaterialOutstockInformationDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialOutstockInformation}.
 */
@Service
@Transactional
public class MaterialOutstockInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialOutstockInformationService.class);

    private final MaterialOutstockInformationRepository materialOutstockInformationRepository;

    private final MaterialOutstockInformationMapper materialOutstockInformationMapper;

    public MaterialOutstockInformationService(
        MaterialOutstockInformationRepository materialOutstockInformationRepository,
        MaterialOutstockInformationMapper materialOutstockInformationMapper
    ) {
        this.materialOutstockInformationRepository = materialOutstockInformationRepository;
        this.materialOutstockInformationMapper = materialOutstockInformationMapper;
    }

    /**
     * Save a materialOutstockInformation.
     *
     * @param materialOutstockInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialOutstockInformationDTO save(MaterialOutstockInformationDTO materialOutstockInformationDTO) {
        LOG.debug("Request to save MaterialOutstockInformation : {}", materialOutstockInformationDTO);
        MaterialOutstockInformation materialOutstockInformation = materialOutstockInformationMapper.toEntity(
            materialOutstockInformationDTO
        );
        materialOutstockInformation = materialOutstockInformationRepository.save(materialOutstockInformation);
        return materialOutstockInformationMapper.toDto(materialOutstockInformation);
    }

    /**
     * Update a materialOutstockInformation.
     *
     * @param materialOutstockInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialOutstockInformationDTO update(MaterialOutstockInformationDTO materialOutstockInformationDTO) {
        LOG.debug("Request to update MaterialOutstockInformation : {}", materialOutstockInformationDTO);
        MaterialOutstockInformation materialOutstockInformation = materialOutstockInformationMapper.toEntity(
            materialOutstockInformationDTO
        );
        materialOutstockInformation = materialOutstockInformationRepository.save(materialOutstockInformation);
        return materialOutstockInformationMapper.toDto(materialOutstockInformation);
    }

    /**
     * Partially update a materialOutstockInformation.
     *
     * @param materialOutstockInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MaterialOutstockInformationDTO> partialUpdate(MaterialOutstockInformationDTO materialOutstockInformationDTO) {
        LOG.debug("Request to partially update MaterialOutstockInformation : {}", materialOutstockInformationDTO);

        return materialOutstockInformationRepository
            .findById(materialOutstockInformationDTO.getId())
            .map(existingMaterialOutstockInformation -> {
                materialOutstockInformationMapper.partialUpdate(existingMaterialOutstockInformation, materialOutstockInformationDTO);

                return existingMaterialOutstockInformation;
            })
            .map(materialOutstockInformationRepository::save)
            .map(materialOutstockInformationMapper::toDto);
    }

    /**
     * Get one materialOutstockInformation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MaterialOutstockInformationDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialOutstockInformation : {}", id);
        return materialOutstockInformationRepository.findById(id).map(materialOutstockInformationMapper::toDto);
    }

    /**
     * Delete the materialOutstockInformation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialOutstockInformation : {}", id);
        materialOutstockInformationRepository.deleteById(id);
    }
}
