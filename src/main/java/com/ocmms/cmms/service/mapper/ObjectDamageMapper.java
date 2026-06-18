package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ObjectDamage;
import com.ocmms.cmms.service.dto.ObjectDamageDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ObjectDamage} and its DTO {@link ObjectDamageDTO}.
 */
@Mapper(componentModel = "spring")
public interface ObjectDamageMapper extends EntityMapper<ObjectDamageDTO, ObjectDamage> {}
