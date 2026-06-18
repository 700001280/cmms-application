package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.TechnicalObjectRegulatoryType;
import com.ocmms.cmms.service.dto.TechnicalObjectRegulatoryTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TechnicalObjectRegulatoryType} and its DTO {@link TechnicalObjectRegulatoryTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface TechnicalObjectRegulatoryTypeMapper
    extends EntityMapper<TechnicalObjectRegulatoryTypeDTO, TechnicalObjectRegulatoryType> {}
