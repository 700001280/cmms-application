package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DevelopmentType;
import com.ocmms.cmms.service.dto.DevelopmentTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DevelopmentType} and its DTO {@link DevelopmentTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface DevelopmentTypeMapper extends EntityMapper<DevelopmentTypeDTO, DevelopmentType> {}
