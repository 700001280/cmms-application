package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ObjectFailurePartCode;
import com.ocmms.cmms.service.dto.ObjectFailurePartCodeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ObjectFailurePartCode} and its DTO {@link ObjectFailurePartCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface ObjectFailurePartCodeMapper extends EntityMapper<ObjectFailurePartCodeDTO, ObjectFailurePartCode> {}
