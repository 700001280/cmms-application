package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DepreciationType;
import com.ocmms.cmms.service.dto.DepreciationTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DepreciationType} and its DTO {@link DepreciationTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface DepreciationTypeMapper extends EntityMapper<DepreciationTypeDTO, DepreciationType> {}
