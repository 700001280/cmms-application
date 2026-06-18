package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialOutstockType;
import com.ocmms.cmms.service.dto.MaterialOutstockTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialOutstockType} and its DTO {@link MaterialOutstockTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialOutstockTypeMapper extends EntityMapper<MaterialOutstockTypeDTO, MaterialOutstockType> {}
