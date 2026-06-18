package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.CalculationMethod;
import com.ocmms.cmms.repository.CalculationMethodRepository;
import com.ocmms.cmms.service.dto.CalculationMethodDTO;
import com.ocmms.cmms.service.mapper.CalculationMethodMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.CalculationMethod}.
 */
@Service
@Transactional
public class CalculationMethodService {

    private static final Logger LOG = LoggerFactory.getLogger(CalculationMethodService.class);

    private final CalculationMethodRepository calculationMethodRepository;

    private final CalculationMethodMapper calculationMethodMapper;

    public CalculationMethodService(
        CalculationMethodRepository calculationMethodRepository,
        CalculationMethodMapper calculationMethodMapper
    ) {
        this.calculationMethodRepository = calculationMethodRepository;
        this.calculationMethodMapper = calculationMethodMapper;
    }

    /**
     * Save a calculationMethod.
     *
     * @param calculationMethodDTO the entity to save.
     * @return the persisted entity.
     */
    public CalculationMethodDTO save(CalculationMethodDTO calculationMethodDTO) {
        LOG.debug("Request to save CalculationMethod : {}", calculationMethodDTO);
        CalculationMethod calculationMethod = calculationMethodMapper.toEntity(calculationMethodDTO);
        calculationMethod = calculationMethodRepository.save(calculationMethod);
        return calculationMethodMapper.toDto(calculationMethod);
    }

    /**
     * Update a calculationMethod.
     *
     * @param calculationMethodDTO the entity to save.
     * @return the persisted entity.
     */
    public CalculationMethodDTO update(CalculationMethodDTO calculationMethodDTO) {
        LOG.debug("Request to update CalculationMethod : {}", calculationMethodDTO);
        CalculationMethod calculationMethod = calculationMethodMapper.toEntity(calculationMethodDTO);
        calculationMethod = calculationMethodRepository.save(calculationMethod);
        return calculationMethodMapper.toDto(calculationMethod);
    }

    /**
     * Partially update a calculationMethod.
     *
     * @param calculationMethodDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<CalculationMethodDTO> partialUpdate(CalculationMethodDTO calculationMethodDTO) {
        LOG.debug("Request to partially update CalculationMethod : {}", calculationMethodDTO);

        return calculationMethodRepository
            .findById(calculationMethodDTO.getId())
            .map(existingCalculationMethod -> {
                calculationMethodMapper.partialUpdate(existingCalculationMethod, calculationMethodDTO);

                return existingCalculationMethod;
            })
            .map(calculationMethodRepository::save)
            .map(calculationMethodMapper::toDto);
    }

    /**
     * Get one calculationMethod by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<CalculationMethodDTO> findOne(Long id) {
        LOG.debug("Request to get CalculationMethod : {}", id);
        return calculationMethodRepository.findById(id).map(calculationMethodMapper::toDto);
    }

    /**
     * Delete the calculationMethod by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete CalculationMethod : {}", id);
        calculationMethodRepository.deleteById(id);
    }
}
