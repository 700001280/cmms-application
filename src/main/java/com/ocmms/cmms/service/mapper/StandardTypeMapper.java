package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.StandardType;
import com.ocmms.cmms.service.dto.StandardTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link StandardType} and its DTO {@link StandardTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface StandardTypeMapper extends EntityMapper<StandardTypeDTO, StandardType> {}
