package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EhssCriticalType} and its DTO {@link EhssCriticalTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface EhssCriticalTypeMapper extends EntityMapper<EhssCriticalTypeDTO, EhssCriticalType> {}
