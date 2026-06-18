package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.TrainingType;
import com.ocmms.cmms.repository.TrainingTypeRepository;
import com.ocmms.cmms.service.dto.TrainingTypeDTO;
import com.ocmms.cmms.service.mapper.TrainingTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.TrainingType}.
 */
@Service
@Transactional
public class TrainingTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(TrainingTypeService.class);

    private final TrainingTypeRepository trainingTypeRepository;

    private final TrainingTypeMapper trainingTypeMapper;

    public TrainingTypeService(TrainingTypeRepository trainingTypeRepository, TrainingTypeMapper trainingTypeMapper) {
        this.trainingTypeRepository = trainingTypeRepository;
        this.trainingTypeMapper = trainingTypeMapper;
    }

    /**
     * Save a trainingType.
     *
     * @param trainingTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public TrainingTypeDTO save(TrainingTypeDTO trainingTypeDTO) {
        LOG.debug("Request to save TrainingType : {}", trainingTypeDTO);
        TrainingType trainingType = trainingTypeMapper.toEntity(trainingTypeDTO);
        trainingType = trainingTypeRepository.save(trainingType);
        return trainingTypeMapper.toDto(trainingType);
    }

    /**
     * Update a trainingType.
     *
     * @param trainingTypeDTO the entity to save.
     * @return the persisted entity.
     */
    public TrainingTypeDTO update(TrainingTypeDTO trainingTypeDTO) {
        LOG.debug("Request to update TrainingType : {}", trainingTypeDTO);
        TrainingType trainingType = trainingTypeMapper.toEntity(trainingTypeDTO);
        trainingType = trainingTypeRepository.save(trainingType);
        return trainingTypeMapper.toDto(trainingType);
    }

    /**
     * Partially update a trainingType.
     *
     * @param trainingTypeDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TrainingTypeDTO> partialUpdate(TrainingTypeDTO trainingTypeDTO) {
        LOG.debug("Request to partially update TrainingType : {}", trainingTypeDTO);

        return trainingTypeRepository
            .findById(trainingTypeDTO.getId())
            .map(existingTrainingType -> {
                trainingTypeMapper.partialUpdate(existingTrainingType, trainingTypeDTO);

                return existingTrainingType;
            })
            .map(trainingTypeRepository::save)
            .map(trainingTypeMapper::toDto);
    }

    /**
     * Get one trainingType by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TrainingTypeDTO> findOne(Long id) {
        LOG.debug("Request to get TrainingType : {}", id);
        return trainingTypeRepository.findById(id).map(trainingTypeMapper::toDto);
    }

    /**
     * Delete the trainingType by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TrainingType : {}", id);
        trainingTypeRepository.deleteById(id);
    }
}
