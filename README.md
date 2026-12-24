API de Upload (Produtor): Recebe o arquivo PDF, salva no armazenamento, grava um registro no banco com status PENDENTE e envia apenas o ID do documento para uma fila no RabbitMQ (ou tópico no Kafka), retornando HTTP 202 Accepted imediatamente ao usuário.

Worker de Processamento (Consumidor): Um segundo serviço fica escutando a fila, pega um arquivo por vez, extrai o texto, gera os embeddings, salva no pgvector e muda o status no banco para CONCLUIDO.

Tratamento de Falhas (DLQ): Configure uma Dead Letter Queue. Se o processamento falhar 3 vezes (ex: PDF corrompido ou API fora do ar), a mensagem vai para a fila de erros e o status muda para ERRO_PROCESSAMENTO.