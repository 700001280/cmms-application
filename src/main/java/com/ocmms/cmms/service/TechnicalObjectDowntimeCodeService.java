package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.TechnicalObjectDowntimeCode;
import com.ocmms.cmms.repository.TechnicalObjectDowntimeCodeRepository;
import com.ocmms.cmms.service.dto.TechnicalObjectDowntimeCodeDTO;
import com.ocmms.cmms.service.mapper.TechnicalObjectDowntimeCodeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.TechnicalObjectDowntimeCode}.
 */
@Service
@Transactional
public class TechnicalObjectDowntimeCodeService {

    private static final Logger LOG = LoggerFactory.getLogger(TechnicalObjectDowntimeCodeService.class);

    private final TechnicalObjectDowntimeCodeRepository technicalObjectDowntimeCodeRepository;

    private final TechnicalObjectDowntimeCodeMapper technicalObjectDowntimeCodeMapper;

    public TechnicalObjectDowntimeCodeService(
        TechnicalObjectDowntimeCodeRepository technicalObjectDowntimeCodeRepository,
        TechnicalObjectDowntimeCodeMapper technicalObjectDowntimeCodeMapper
    ) {
        this.technicalObjectDowntimeCodeRepository = technicalObjectDowntimeCodeRepository;
        this.technicalObjectDowntimeCodeMapper = technicalObjectDowntimeCodeMapper;
    }

    /**
     * Save a technicalObjectDowntimeCode.
     *
     * @param technicalObjectDowntimeCodeDTO the entity to save.
     * @return the persisted entity.
     */
    public TechnicalObjectDowntimeCodeDTO save(TechnicalObjectDowntimeCodeDTO technicalObjectDowntimeCodeDTO) {
        LOG.debug("Request to save TechnicalObjectDowntimeCode : {}", technicalObjectDowntimeCodeDTO);
        TechnicalObjectDowntimeCode technicalObjectDowntimeCode = technicalObjectDowntimeCodeMapper.toEntity(
            technicalObjectDowntimeCodeDTO
        );
        technicalObjectDowntimeCode = technicalObjectDowntimeCodeRepository.save(technicalObjectDowntimeCode);
        return technicalObjectDowntimeCodeMapper.toDto(technicalObjectDowntimeCode);
    }

    /**
     * Update a technicalObjectDowntimeCode.
     *
     * @param technicalObjectDowntimeCodeDTO the entity to save.
     * @return the persisted entity.
     */
    public TechnicalObjectDowntimeCodeDTO update(TechnicalObjectDowntimeCodeDTO technicalObjectDowntimeCodeDTO) {
        LOG.debug("Request to update TechnicalObjectDowntimeCode : {}", technicalObjectDowntimeCodeDTO);
        TechnicalObjectDowntimeCode technicalObjectDowntimeCode = technicalObjectDowntimeCodeMapper.toEntity(
            technicalObjectDowntimeCodeDTO
        );
        technicalObjectDowntimeCode = technicalObjectDowntimeCodeRepository.save(technicalObjectDowntimeCode);
        return technicalObjectDowntimeCodeMapper.toDto(technicalObjectDowntimeCode);
    }

    /**
     * Partially update a technicalObjectDowntimeCode.
     *
     * @param technicalObjectDowntimeCodeDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<TechnicalObjectDowntimeCodeDTO> partialUpdate(TechnicalObjectDowntimeCodeDTO technicalObjectDowntimeCodeDTO) {
        LOG.debug("Request to partially update TechnicalObjectDowntimeCode : {}", technicalObjectDowntimeCodeDTO);

        return technicalObjectDowntimeCodeRepository
            .findById(technicalObjectDowntimeCodeDTO.getId())
            .map(existingTechnicalObjectDowntimeCode -> {
                technicalObjectDowntimeCodeMapper.partialUpdate(existingTechnicalObjectDowntimeCode, technicalObjectDowntimeCodeDTO);

                return existingTechnicalObjectDowntimeCode;
            })
            .map(technicalObjectDowntimeCodeRepository::save)
            .map(technicalObjectDowntimeCodeMapper::toDto);
    }

    /**
     * Get one technicalObjectDowntimeCode by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<TechnicalObjectDowntimeCodeDTO> findOne(Long id) {
        LOG.debug("Request to get TechnicalObjectDowntimeCode : {}", id);
        return technicalObjectDowntimeCodeRepository.findById(id).map(technicalObjectDowntimeCodeMapper::toDto);
    }

    /**
     * Delete the technicalObjectDowntimeCode by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete TechnicalObjectDowntimeCode : {}", id);
        technicalObjectDowntimeCodeRepository.deleteById(id);
    }
}
