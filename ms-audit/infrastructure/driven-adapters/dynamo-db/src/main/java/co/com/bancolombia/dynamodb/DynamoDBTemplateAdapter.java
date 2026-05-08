package co.com.bancolombia.dynamodb;

import co.com.bancolombia.dynamodb.AuditEvent.AuditEventEntity;
import co.com.bancolombia.dynamodb.AuditEvent.AuditEventMapper;
import co.com.bancolombia.dynamodb.helper.TemplateAdapterOperations;
import co.com.bancolombia.model.auditevent.AuditEvent;
import co.com.bancolombia.model.auditevent.gateways.AuditEventRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Expression;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryEnhancedRequest;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.time.Instant;
import java.util.Map;


@Repository
public class DynamoDBTemplateAdapter extends TemplateAdapterOperations<AuditEvent, String, AuditEventEntity> implements AuditEventRepository{


    public DynamoDBTemplateAdapter(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper, AuditEventMapper auditEventMapper) {
        super(connectionFactory, mapper, auditEventMapper::toDomain, "audit-events");
    }

    public Mono<Void> saveAuditEvent(AuditEvent entity) {
        return super.save(entity).then();
    }

    public Flux<AuditEvent> findAuditEventFilter(String franchiseId, String branchId) {

        if (franchiseId != null) {
            QueryEnhancedRequest queryFranchiseId = buildQuery(franchiseId);
            return queryByIndex(queryFranchiseId, "franchiseId-index").flatMapMany(Flux::fromIterable);
        }
        if(branchId != null){
            QueryEnhancedRequest queryBranchId = buildQuery(branchId);
            return queryByIndex(queryBranchId, "branchId-index").flatMapMany(Flux::fromIterable);
        }

        return Flux.error(new IllegalArgumentException("At least one filter is required: franchiseId or branchId"));
    }

    private QueryEnhancedRequest buildQuery(String id) {
        QueryEnhancedRequest.Builder builder = QueryEnhancedRequest.builder()
                .queryConditional(QueryConditional.keyEqualTo(
                        Key.builder().partitionValue(Long.parseLong(id)).build()
                ));
        return builder.build();
    }
}
