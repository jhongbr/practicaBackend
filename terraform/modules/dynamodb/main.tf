resource "aws_dynamodb_table" "audit_events" {
  
    name           = "audit-events"
    billing_mode   = "PAY_PER_REQUEST"
    hash_key       = "eventId"

    attribute {
      name = "eventId"
      type = "S"
    }

    attribute {
      name = "franchiseId"
      type = "N"
    } 

    attribute {
      name = "branchId"
      type = "N"
    }

    attribute {
      name = "created_at"
      type = "S"
    }

    global_secondary_index {
      name            = "franchiseId-index"
      hash_key        = "franchiseId"
      range_key       = "created_at" 
      projection_type = "ALL"
    }

    global_secondary_index {
      name            = "branchId-index"
      hash_key        = "branchId"
      range_key       = "created_at"
      projection_type = "ALL"
    }
    
}

output "table_name" {
  value = aws_dynamodb_table.audit_events.name
}