package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.TechnicalObjectType;
import com.ocmms.cmms.service.dto.TechnicalObjectTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TechnicalObjectType} and its DTO {@link TechnicalObjectTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface TechnicalObjectTypeMapper extends EntityMapper<TechnicalObjectTypeDTO, TechnicalObjectType> {}
