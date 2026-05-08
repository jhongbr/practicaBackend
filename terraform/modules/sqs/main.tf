resource "aws_sqs_queue" "product_created_queue" {
    name = "product-created-queue"
    visibility_timeout_seconds = 30
    message_retention_seconds = 86400
}

output "queue_url" {
  value = aws_sqs_queue.product_created_queue.url
}