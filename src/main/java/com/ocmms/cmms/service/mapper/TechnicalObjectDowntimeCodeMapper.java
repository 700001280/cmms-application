package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.TechnicalObjectDowntimeCode;
import com.ocmms.cmms.service.dto.TechnicalObjectDowntimeCodeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TechnicalObjectDowntimeCode} and its DTO {@link TechnicalObjectDowntimeCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface TechnicalObjectDowntimeCodeMapper extends EntityMapper<TechnicalObjectDowntimeCodeDTO, TechnicalObjectDowntimeCode> {}
