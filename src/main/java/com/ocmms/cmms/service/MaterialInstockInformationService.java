package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MaterialInstockInformation;
import com.ocmms.cmms.repository.MaterialInstockInformationRepository;
import com.ocmms.cmms.service.dto.MaterialInstockInformationDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialInstockInformation}.
 */
@Service
@Transactional
public class MaterialInstockInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInstockInformationService.class);

    private final MaterialInstockInformationRepository materialInstockInformationRepository;

    private final MaterialInstockInformationMapper materialInstockInformationMapper;

    public MaterialInstockInformationService(
        MaterialInstockInformationRepository materialInstockInformationRepository,
        MaterialInstockInformationMapper materialInstockInformationMapper
    ) {
        this.materialInstockInformationRepository = materialInstockInformationRepository;
        this.materialInstockInformationMapper = materialInstockInformationMapper;
    }

    /**
     * Save a materialInstockInformation.
     *
     * @param materialInstockInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialInstockInformationDTO save(MaterialInstockInformationDTO materialInstockInformationDTO) {
        LOG.debug("Request to save MaterialInstockInformation : {}", materialInstockInformationDTO);
        MaterialInstockInformation materialInstockInformation = materialInstockInformationMapper.toEntity(materialInstockInformationDTO);
        materialInstockInformation = materialInstockInformationRepository.save(materialInstockInformation);
        return materialInstockInformationMapper.toDto(materialInstockInformation);
    }

    /**
     * Update a materialInstockInformation.
     *
     * @param materialInstockInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public MaterialInstockInformationDTO update(MaterialInstockInformationDTO materialInstockInformationDTO) {
        LOG.debug("Request to update MaterialInstockInformation : {}", materialInstockInformationDTO);
        MaterialInstockInformation materialInstockInformation = materialInstockInformationMapper.toEntity(materialInstockInformationDTO);
        materialInstockInformation = materialInstockInformationRepository.save(materialInstockInformation);
        return materialInstockInformationMapper.toDto(materialInstockInformation);
    }

    /**
     * Partially update a materialInstockInformation.
     *
     * @param materialInstockInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MaterialInstockInformationDTO> partialUpdate(MaterialInstockInformationDTO materialInstockInformationDTO) {
        LOG.debug("Request to partially update MaterialInstockInformation : {}", materialInstockInformationDTO);

        return materialInstockInformationRepository
            .findById(materialInstockInformationDTO.getId())
            .map(existingMaterialInstockInformation -> {
                materialInstockInformationMapper.partialUpdate(existingMaterialInstockInformation, materialInstockInformationDTO);

                return existingMaterialInstockInformation;
            })
            .map(materialInstockInformationRepository::save)
            .map(materialInstockInformationMapper::toDto);
    }

    /**
     * Get one materialInstockInformation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MaterialInstockInformationDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialInstockInformation : {}", id);
        return materialInstockInformationRepository.findById(id).map(materialInstockInformationMapper::toDto);
    }

    /**
     * Delete the materialInstockInformation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialInstockInformation : {}", id);
        materialInstockInformationRepository.deleteById(id);
    }
}
