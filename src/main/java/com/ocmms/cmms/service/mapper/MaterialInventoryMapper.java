package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInventory} and its DTO {@link MaterialInventoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInventoryMapper extends EntityMapper<MaterialInventoryDTO, MaterialInventory> {}
