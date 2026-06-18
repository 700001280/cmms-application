package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.MeasuringPoint;
import com.ocmms.cmms.repository.MeasuringPointRepository;
import com.ocmms.cmms.service.dto.MeasuringPointDTO;
import com.ocmms.cmms.service.mapper.MeasuringPointMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MeasuringPoint}.
 */
@Service
@Transactional
public class MeasuringPointService {

    private static final Logger LOG = LoggerFactory.getLogger(MeasuringPointService.class);

    private final MeasuringPointRepository measuringPointRepository;

    private final MeasuringPointMapper measuringPointMapper;

    public MeasuringPointService(MeasuringPointRepository measuringPointRepository, MeasuringPointMapper measuringPointMapper) {
        this.measuringPointRepository = measuringPointRepository;
        this.measuringPointMapper = measuringPointMapper;
    }

    /**
     * Save a measuringPoint.
     *
     * @param measuringPointDTO the entity to save.
     * @return the persisted entity.
     */
    public MeasuringPointDTO save(MeasuringPointDTO measuringPointDTO) {
        LOG.debug("Request to save MeasuringPoint : {}", measuringPointDTO);
        MeasuringPoint measuringPoint = measuringPointMapper.toEntity(measuringPointDTO);
        measuringPoint = measuringPointRepository.save(measuringPoint);
        return measuringPointMapper.toDto(measuringPoint);
    }

    /**
     * Update a measuringPoint.
     *
     * @param measuringPointDTO the entity to save.
     * @return the persisted entity.
     */
    public MeasuringPointDTO update(MeasuringPointDTO measuringPointDTO) {
        LOG.debug("Request to update MeasuringPoint : {}", measuringPointDTO);
        MeasuringPoint measuringPoint = measuringPointMapper.toEntity(measuringPointDTO);
        measuringPoint = measuringPointRepository.save(measuringPoint);
        return measuringPointMapper.toDto(measuringPoint);
    }

    /**
     * Partially update a measuringPoint.
     *
     * @param measuringPointDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MeasuringPointDTO> partialUpdate(MeasuringPointDTO measuringPointDTO) {
        LOG.debug("Request to partially update MeasuringPoint : {}", measuringPointDTO);

        return measuringPointRepository
            .findById(measuringPointDTO.getId())
            .map(existingMeasuringPoint -> {
                measuringPointMapper.partialUpdate(existingMeasuringPoint, measuringPointDTO);

                return existingMeasuringPoint;
            })
            .map(measuringPointRepository::save)
            .map(measuringPointMapper::toDto);
    }

    /**
     * Get one measuringPoint by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MeasuringPointDTO> findOne(Long id) {
        LOG.debug("Request to get MeasuringPoint : {}", id);
        return measuringPointRepository.findById(id).map(measuringPointMapper::toDto);
    }

    /**
     * Delete the measuringPoint by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete MeasuringPoint : {}", id);
        measuringPointRepository.deleteById(id);
    }
}
