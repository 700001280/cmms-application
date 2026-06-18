package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInstockType;
import com.ocmms.cmms.service.dto.MaterialInstockTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInstockType} and its DTO {@link MaterialInstockTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInstockTypeMapper extends EntityMapper<MaterialInstockTypeDTO, MaterialInstockType> {}
