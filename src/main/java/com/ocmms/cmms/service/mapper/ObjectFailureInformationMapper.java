package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ObjectFailureInformation;
import com.ocmms.cmms.service.dto.ObjectFailureInformationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ObjectFailureInformation} and its DTO {@link ObjectFailureInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ObjectFailureInformationMapper extends EntityMapper<ObjectFailureInformationDTO, ObjectFailureInformation> {}
