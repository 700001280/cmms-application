package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.LabelPrintHistorical;
import com.ocmms.cmms.repository.LabelPrintHistoricalRepository;
import com.ocmms.cmms.service.dto.LabelPrintHistoricalDTO;
import com.ocmms.cmms.service.mapper.LabelPrintHistoricalMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LabelPrintHistorical}.
 */
@Service
@Transactional
public class LabelPrintHistoricalService {

    private static final Logger LOG = LoggerFactory.getLogger(LabelPrintHistoricalService.class);

    private final LabelPrintHistoricalRepository labelPrintHistoricalRepository;

    private final LabelPrintHistoricalMapper labelPrintHistoricalMapper;

    public LabelPrintHistoricalService(
        LabelPrintHistoricalRepository labelPrintHistoricalRepository,
        LabelPrintHistoricalMapper labelPrintHistoricalMapper
    ) {
        this.labelPrintHistoricalRepository = labelPrintHistoricalRepository;
        this.labelPrintHistoricalMapper = labelPrintHistoricalMapper;
    }

    /**
     * Save a labelPrintHistorical.
     *
     * @param labelPrintHistoricalDTO the entity to save.
     * @return the persisted entity.
     */
    public LabelPrintHistoricalDTO save(LabelPrintHistoricalDTO labelPrintHistoricalDTO) {
        LOG.debug("Request to save LabelPrintHistorical : {}", labelPrintHistoricalDTO);
        LabelPrintHistorical labelPrintHistorical = labelPrintHistoricalMapper.toEntity(labelPrintHistoricalDTO);
        labelPrintHistorical = labelPrintHistoricalRepository.save(labelPrintHistorical);
        return labelPrintHistoricalMapper.toDto(labelPrintHistorical);
    }

    /**
     * Update a labelPrintHistorical.
     *
     * @param labelPrintHistoricalDTO the entity to save.
     * @return the persisted entity.
     */
    public LabelPrintHistoricalDTO update(LabelPrintHistoricalDTO labelPrintHistoricalDTO) {
        LOG.debug("Request to update LabelPrintHistorical : {}", labelPrintHistoricalDTO);
        LabelPrintHistorical labelPrintHistorical = labelPrintHistoricalMapper.toEntity(labelPrintHistoricalDTO);
        labelPrintHistorical = labelPrintHistoricalRepository.save(labelPrintHistorical);
        return labelPrintHistoricalMapper.toDto(labelPrintHistorical);
    }

    /**
     * Partially update a labelPrintHistorical.
     *
     * @param labelPrintHistoricalDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<LabelPrintHistoricalDTO> partialUpdate(LabelPrintHistoricalDTO labelPrintHistoricalDTO) {
        LOG.debug("Request to partially update LabelPrintHistorical : {}", labelPrintHistoricalDTO);

        return labelPrintHistoricalRepository
            .findById(labelPrintHistoricalDTO.getId())
            .map(existingLabelPrintHistorical -> {
                labelPrintHistoricalMapper.partialUpdate(existingLabelPrintHistorical, labelPrintHistoricalDTO);

                return existingLabelPrintHistorical;
            })
            .map(labelPrintHistoricalRepository::save)
            .map(labelPrintHistoricalMapper::toDto);
    }

    /**
     * Get one labelPrintHistorical by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<LabelPrintHistoricalDTO> findOne(Long id) {
        LOG.debug("Request to get LabelPrintHistorical : {}", id);
        return labelPrintHistoricalRepository.findById(id).map(labelPrintHistoricalMapper::toDto);
    }

    /**
     * Delete the labelPrintHistorical by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete LabelPrintHistorical : {}", id);
        labelPrintHistoricalRepository.deleteById(id);
    }
}
