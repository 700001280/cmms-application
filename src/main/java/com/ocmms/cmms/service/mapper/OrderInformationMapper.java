package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrderInformation;
import com.ocmms.cmms.service.dto.OrderInformationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OrderInformation} and its DTO {@link OrderInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrderInformationMapper extends EntityMapper<OrderInformationDTO, OrderInformation> {}
