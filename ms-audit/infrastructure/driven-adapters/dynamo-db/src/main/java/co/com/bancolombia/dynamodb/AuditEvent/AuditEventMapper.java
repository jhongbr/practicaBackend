package co.com.bancolombia.dynamodb.AuditEvent;

import co.com.bancolombia.model.auditevent.AuditEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;

@Mapper(componentModel = "spring")
public interface AuditEventMapper {


    // @Mapping(target = "createdAt", expression = "java(entity.getCreatedAt() != null ? java.time.Instant.parse(entity.getCreatedAt()) : null)")
    @Mapping(target = "createdAt", qualifiedByName = "stringToInstant")
    AuditEvent toDomain(AuditEventEntity auditEvent);

    //@Mapping(target = "createdAt", expression = "java(domain.getCreatedAt() != null ? domain.getCreatedAt().toString() : null)")
    @Mapping(target = "createdAt", qualifiedByName = "instantToString")
    AuditEventEntity toEntity(AuditEvent auditEvent);

    @Named("instantToString")
    default String instantToString(Instant value) {
        return value != null ? value.toString() : null;
    }

    @Named("stringToInstant")
    default Instant stringToInstant(String value) {
        return value != null ? Instant.parse(value) : null;
    }

}
