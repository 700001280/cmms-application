package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialOutstockInformation;
import com.ocmms.cmms.service.dto.MaterialOutstockInformationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialOutstockInformation} and its DTO {@link MaterialOutstockInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialOutstockInformationMapper extends EntityMapper<MaterialOutstockInformationDTO, MaterialOutstockInformation> {}
