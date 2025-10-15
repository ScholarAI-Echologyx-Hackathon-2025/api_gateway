# API Gateway

Spring Cloud Gateway for the ScholarAI microservices ecosystem. Provides intelligent routing, load balancing, and API aggregation with reactive WebFlux architecture.

## Features

- **Dynamic Routing**: Automatic service discovery via Eureka integration
- **Load Balancing**: Client-side load balancing across service instances
- **CORS Support**: Comprehensive cross-origin configuration
- **API Documentation**: Swagger aggregation from all microservices
- **Monitoring**: Actuator endpoints with health checks and metrics

## Prerequisites

- Java 21+
- Maven 3.8+ (or use included wrapper)
- Service Registry running on port 8761
- Docker (optional)

## Quick Start

### Local Development

```bash
# Build the project
./mvnw clean install

# Copy environment template
cp env.example .env

# Start the gateway (ensure service-registry is running first)
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

Access points:
- Gateway routes: `http://localhost:8989/actuator/gateway/routes`
- API documentation: `http://localhost:8989/swagger-ui.html`
- Health check: `http://localhost:8989/actuator/health`

### Using Scripts

```bash
# Local development
./scripts/local.sh build
./scripts/local.sh run

# Docker deployment
./scripts/docker.sh build
./scripts/docker.sh run
```

### Docker Compose

```bash
docker-compose up -d
docker-compose logs -f
docker-compose down
```

## Configuration

The gateway uses profile-based configuration:
- `application.yml` - Base configuration with profile selection
- `application-local.yml` - Local development settings
- `application-docker.yml` - Docker environment with route definitions
- `application-prod.yml` - Production configuration with extended CORS

### Key Settings

```yaml
# Gateway runs on port 8989
server.port: 8989

# Eureka integration for service discovery
eureka.client.service-url.defaultZone: http://service-registry:8761/eureka/

# HTTP client timeouts
spring.cloud.gateway.httpclient:
  response-timeout: 60000
  connect-timeout: 30000
```

### Configured Routes

| Route | Service | Path Pattern |
|-------|---------|--------------|
| User Service | USER-SERVICE | `/api/users/**` |
| Project Service | PROJECT-SERVICE | `/api/papers/**`, `/api/v1/extraction/**` |
| Notification Service | NOTIFICATION-SERVICE | `/api/notifications/**` |

## API Endpoints

### Gateway Management
- `GET /actuator/gateway/routes` - List all routes
- `POST /actuator/gateway/refresh` - Refresh route configurations
- `GET /actuator/gateway/globalfilters` - List global filters

### Health & Monitoring
- `GET /actuator/health` - Gateway health status
- `GET /actuator/metrics` - Application metrics
- `GET /actuator/prometheus` - Prometheus metrics

## Testing

```bash
# Run tests
./mvnw test

# Build with tests
./mvnw clean package

# Test route discovery
curl http://localhost:8989/actuator/gateway/routes

# Test service proxying
curl http://localhost:8989/user-service/actuator/health
```

## Troubleshooting

### Service Not Found (503)
Check that the target service is registered in Eureka:
```bash
curl http://localhost:8761/eureka/apps
```

### CORS Issues
Verify allowed origins in `application-{profile}.yml`. Local development allows `localhost:3000` by default.

### Connection Timeouts
Increase timeout values if needed:
```yaml
spring.cloud.gateway.httpclient:
  response-timeout: 120000
  connect-timeout: 60000
```

## Production Deployment

For production environments:
1. Use `prod` profile with appropriate CORS origins
2. Enable SSL/TLS configuration
3. Tune connection pool settings for expected load
4. Enable Prometheus metrics export

## License

MIT License
