# Examen Kafka

### Levantar servidor kafka

```bash
docker compose up -d
```

### Crear el topic 

```bash
docker exec -it earthquake-kafka /opt/kafka/bin/kafka-topics.sh --create --topic earthquake --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```
