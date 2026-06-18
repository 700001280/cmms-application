package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.TrainingType;
import com.ocmms.cmms.service.dto.TrainingTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TrainingType} and its DTO {@link TrainingTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface TrainingTypeMapper extends EntityMapper<TrainingTypeDTO, TrainingType> {}
