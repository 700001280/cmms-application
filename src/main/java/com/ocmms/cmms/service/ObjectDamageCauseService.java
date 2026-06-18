package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.ObjectDamageCause;
import com.ocmms.cmms.repository.ObjectDamageCauseRepository;
import com.ocmms.cmms.service.dto.ObjectDamageCauseDTO;
import com.ocmms.cmms.service.mapper.ObjectDamageCauseMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ObjectDamageCause}.
 */
@Service
@Transactional
public class ObjectDamageCauseService {

    private static final Logger LOG = LoggerFactory.getLogger(ObjectDamageCauseService.class);

    private final ObjectDamageCauseRepository objectDamageCauseRepository;

    private final ObjectDamageCauseMapper objectDamageCauseMapper;

    public ObjectDamageCauseService(
        ObjectDamageCauseRepository objectDamageCauseRepository,
        ObjectDamageCauseMapper objectDamageCauseMapper
    ) {
        this.objectDamageCauseRepository = objectDamageCauseRepository;
        this.objectDamageCauseMapper = objectDamageCauseMapper;
    }

    /**
     * Save a objectDamageCause.
     *
     * @param objectDamageCauseDTO the entity to save.
     * @return the persisted entity.
     */
    public ObjectDamageCauseDTO save(ObjectDamageCauseDTO objectDamageCauseDTO) {
        LOG.debug("Request to save ObjectDamageCause : {}", objectDamageCauseDTO);
        ObjectDamageCause objectDamageCause = objectDamageCauseMapper.toEntity(objectDamageCauseDTO);
        objectDamageCause = objectDamageCauseRepository.save(objectDamageCause);
        return objectDamageCauseMapper.toDto(objectDamageCause);
    }

    /**
     * Update a objectDamageCause.
     *
     * @param objectDamageCauseDTO the entity to save.
     * @return the persisted entity.
     */
    public ObjectDamageCauseDTO update(ObjectDamageCauseDTO objectDamageCauseDTO) {
        LOG.debug("Request to update ObjectDamageCause : {}", objectDamageCauseDTO);
        ObjectDamageCause objectDamageCause = objectDamageCauseMapper.toEntity(objectDamageCauseDTO);
        objectDamageCause = objectDamageCauseRepository.save(objectDamageCause);
        return objectDamageCauseMapper.toDto(objectDamageCause);
    }

    /**
     * Partially update a objectDamageCause.
     *
     * @param objectDamageCauseDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ObjectDamageCauseDTO> partialUpdate(ObjectDamageCauseDTO objectDamageCauseDTO) {
        LOG.debug("Request to partially update ObjectDamageCause : {}", objectDamageCauseDTO);

        return objectDamageCauseRepository
            .findById(objectDamageCauseDTO.getId())
            .map(existingObjectDamageCause -> {
                objectDamageCauseMapper.partialUpdate(existingObjectDamageCause, objectDamageCauseDTO);

                return existingObjectDamageCause;
            })
            .map(objectDamageCauseRepository::save)
            .map(objectDamageCauseMapper::toDto);
    }

    /**
     * Get one objectDamageCause by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ObjectDamageCauseDTO> findOne(Long id) {
        LOG.debug("Request to get ObjectDamageCause : {}", id);
        return objectDamageCauseRepository.findById(id).map(objectDamageCauseMapper::toDto);
    }

    /**
     * Delete the objectDamageCause by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ObjectDamageCause : {}", id);
        objectDamageCauseRepository.deleteById(id);
    }
}
