package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FixedAsset} and its DTO {@link FixedAssetDTO}.
 */
@Mapper(componentModel = "spring")
public interface FixedAssetMapper extends EntityMapper<FixedAssetDTO, FixedAsset> {}
