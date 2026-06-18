package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.KeyPerformanceType;
import com.ocmms.cmms.service.dto.KeyPerformanceTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link KeyPerformanceType} and its DTO {@link KeyPerformanceTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface KeyPerformanceTypeMapper extends EntityMapper<KeyPerformanceTypeDTO, KeyPerformanceType> {}
