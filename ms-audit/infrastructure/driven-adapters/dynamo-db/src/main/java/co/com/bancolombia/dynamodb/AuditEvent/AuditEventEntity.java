package co.com.bancolombia.dynamodb.AuditEvent;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

import java.util.UUID;

/* Enhanced DynamoDB annotations are incompatible with Lombok #1932
         https://github.com/aws/aws-sdk-java-v2/issues/1932*/
@DynamoDbBean
public class AuditEventEntity {

    private UUID eventId;
    private Long productId;
    private Long branchId;
    private Long franchiseId;
    private String productName;
    private String branchName;
    private Integer stock;
    private String createdAt;


    public AuditEventEntity() {
    }

    public AuditEventEntity(UUID eventId, Long productId, Long branchId,Long franchiseId, String productName, String branchName, Integer stock, String createdAt) {
        this.eventId = eventId;
        this.productId = productId;
        this.branchId = branchId;
        this.franchiseId = franchiseId;
        this.productName = productName;
        this.branchName = branchName;
        this.stock = stock;
        this.createdAt = createdAt;

    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("eventId")
    public UUID getEventId() {
        return eventId;
    }

    public void setEventId(UUID eventId) {
        this.eventId = eventId;
    }

    @DynamoDbAttribute("product_id")
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    @DynamoDbSecondaryPartitionKey(indexNames = "branchId-index")
    @DynamoDbAttribute("branchId")
    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    @DynamoDbSecondaryPartitionKey(indexNames = "franchiseId-index")
    @DynamoDbAttribute("franchiseId")
    public Long getFranchiseId() {
        return franchiseId;
    }

    public void setFranchiseId(Long franchiseId) {
        this.franchiseId = franchiseId;
    }

    @DynamoDbAttribute("product_name")
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    @DynamoDbAttribute("branch_name")
    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    @DynamoDbAttribute("stock")
    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    @DynamoDbAttribute("created_at")
    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

}
