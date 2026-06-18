package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LabelTemplateInformation;
import com.ocmms.cmms.service.dto.LabelTemplateInformationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LabelTemplateInformation} and its DTO {@link LabelTemplateInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface LabelTemplateInformationMapper extends EntityMapper<LabelTemplateInformationDTO, LabelTemplateInformation> {}
