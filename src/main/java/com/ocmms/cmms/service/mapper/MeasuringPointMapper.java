package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MeasuringPoint;
import com.ocmms.cmms.service.dto.MeasuringPointDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MeasuringPoint} and its DTO {@link MeasuringPointDTO}.
 */
@Mapper(componentModel = "spring")
public interface MeasuringPointMapper extends EntityMapper<MeasuringPointDTO, MeasuringPoint> {}
