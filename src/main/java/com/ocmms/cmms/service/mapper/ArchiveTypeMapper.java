package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ArchiveType;
import com.ocmms.cmms.service.dto.ArchiveTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ArchiveType} and its DTO {@link ArchiveTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface ArchiveTypeMapper extends EntityMapper<ArchiveTypeDTO, ArchiveType> {}
