package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.BookClassification;
import com.ocmms.cmms.service.dto.BookClassificationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link BookClassification} and its DTO {@link BookClassificationDTO}.
 */
@Mapper(componentModel = "spring")
public interface BookClassificationMapper extends EntityMapper<BookClassificationDTO, BookClassification> {}
