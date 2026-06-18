package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FunctionalLocation} and its DTO {@link FunctionalLocationDTO}.
 */
@Mapper(componentModel = "spring")
public interface FunctionalLocationMapper extends EntityMapper<FunctionalLocationDTO, FunctionalLocation> {}
