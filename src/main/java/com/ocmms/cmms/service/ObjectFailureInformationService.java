package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.ObjectFailureInformation;
import com.ocmms.cmms.repository.ObjectFailureInformationRepository;
import com.ocmms.cmms.service.dto.ObjectFailureInformationDTO;
import com.ocmms.cmms.service.mapper.ObjectFailureInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ObjectFailureInformation}.
 */
@Service
@Transactional
public class ObjectFailureInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(ObjectFailureInformationService.class);

    private final ObjectFailureInformationRepository objectFailureInformationRepository;

    private final ObjectFailureInformationMapper objectFailureInformationMapper;

    public ObjectFailureInformationService(
        ObjectFailureInformationRepository objectFailureInformationRepository,
        ObjectFailureInformationMapper objectFailureInformationMapper
    ) {
        this.objectFailureInformationRepository = objectFailureInformationRepository;
        this.objectFailureInformationMapper = objectFailureInformationMapper;
    }

    /**
     * Save a objectFailureInformation.
     *
     * @param objectFailureInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public ObjectFailureInformationDTO save(ObjectFailureInformationDTO objectFailureInformationDTO) {
        LOG.debug("Request to save ObjectFailureInformation : {}", objectFailureInformationDTO);
        ObjectFailureInformation objectFailureInformation = objectFailureInformationMapper.toEntity(objectFailureInformationDTO);
        objectFailureInformation = objectFailureInformationRepository.save(objectFailureInformation);
        return objectFailureInformationMapper.toDto(objectFailureInformation);
    }

    /**
     * Update a objectFailureInformation.
     *
     * @param objectFailureInformationDTO the entity to save.
     * @return the persisted entity.
     */
    public ObjectFailureInformationDTO update(ObjectFailureInformationDTO objectFailureInformationDTO) {
        LOG.debug("Request to update ObjectFailureInformation : {}", objectFailureInformationDTO);
        ObjectFailureInformation objectFailureInformation = objectFailureInformationMapper.toEntity(objectFailureInformationDTO);
        objectFailureInformation = objectFailureInformationRepository.save(objectFailureInformation);
        return objectFailureInformationMapper.toDto(objectFailureInformation);
    }

    /**
     * Partially update a objectFailureInformation.
     *
     * @param objectFailureInformationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ObjectFailureInformationDTO> partialUpdate(ObjectFailureInformationDTO objectFailureInformationDTO) {
        LOG.debug("Request to partially update ObjectFailureInformation : {}", objectFailureInformationDTO);

        return objectFailureInformationRepository
            .findById(objectFailureInformationDTO.getId())
            .map(existingObjectFailureInformation -> {
                objectFailureInformationMapper.partialUpdate(existingObjectFailureInformation, objectFailureInformationDTO);

                return existingObjectFailureInformation;
            })
            .map(objectFailureInformationRepository::save)
            .map(objectFailureInformationMapper::toDto);
    }

    /**
     * Get one objectFailureInformation by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ObjectFailureInformationDTO> findOne(Long id) {
        LOG.debug("Request to get ObjectFailureInformation : {}", id);
        return objectFailureInformationRepository.findById(id).map(objectFailureInformationMapper::toDto);
    }

    /**
     * Delete the objectFailureInformation by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ObjectFailureInformation : {}", id);
        objectFailureInformationRepository.deleteById(id);
    }
}
