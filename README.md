# 🔥 Plasma Drill - High-Velocity Parallel Database Updater

**Precision-engineered Spring Boot artillery for devastating parallel database updates on AWS battlegrounds**

Plasma Drill is a high-performance Spring Boot application designed to execute massive parallel database update operations with surgical precision. Built for AWS environments, it can handle millions of concurrent updates across multiple database tables using plasma-powered parallel processing.

## 🚀 Features

- **Multi-Table Parallel Updates**: Execute updates across 3 interconnected database entities simultaneously
- **Configurable Thread Pools**: Launch multiple plasma cores (threads) for maximum devastation
- **Batch Processing**: Optimized batch operations for handling millions of records
- **AWS-Ready**: Configured for PostgreSQL on AWS RDS with HikariCP connection pooling
- **Profile-Based Configuration**: Separate configurations for test (H2) and production (AWS) environments
- **Real-Time Monitoring**: Built-in health checks and metrics endpoints

## 🏗️ Architecture

### Database Entities

The application manages three core entities with the following relationships:

1. **DrillTarget** (10 fields) - Primary entity with PK and FK to PlasmaCore
2. **PlasmaCore** (5 fields) - Energy source entity with PK
3. **QuantumMatrix** (10 fields) - Independent quantum state entity with PK only

**Relationship**: DrillTarget ↔ PlasmaCore (Many-to-One)

### Service Layer

- **PlasmaIgnitionController**: Handles single record creation operations
- **PlasmaStormController**: Manages parallel update operations across multiple tables
- **PlasmaStormService**: Orchestrates parallel thread execution
- **PlasmaStormWorkerService**: Executes transactional database operations

## ⚙️ Configuration

### Environment Profiles

#### Test Profile (H2 Database)
```yaml
# application-test.yml
spring:
  profiles:
    active: test
  datasource:
    url: jdbc:h2:mem:plasmadrill;MODE=PostgreSQL
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
```

#### AWS Profile (PostgreSQL)
```yaml
# application-aws.yml  
spring:
  profiles:
    active: aws
  datasource:
    url: jdbc:postgresql://your-rds-endpoint:5432/plasmadrill
    hikari:
      maximum-pool-size: 100
      minimum-idle: 20
      connection-timeout: 30000
```

### Plasma Configuration
```yaml
# Batch processing settings
plasma:
  batch-size: 1000  # Records per batch operation
```

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL (for AWS profile) or H2 (for test profile)

### Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd plasma-drill
```

2. **Build the application**
```bash
mvn clean compile
```

3. **Run with Test Profile** (H2 Database)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=test
```

4. **Run with AWS Profile** (PostgreSQL)
```bash
export DB_HOST=your-rds-endpoint.amazonaws.com
export DB_USERNAME=your-username  
export DB_PASSWORD=your-password
mvn spring-boot:run -Dspring-boot.run.profiles=aws
```

### H2 Console Access (Test Profile)
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:plasmadrill`
- Username: `sa`
- Password: (leave blank)

## 🎯 API Endpoints

### Plasma Ignition Controller
**Base Path**: `/api/v1/plasma`

#### Create Records (Ignite)
Creates bulk records in all three database tables.

**Endpoint**: `POST /ignite`

**Parameters**:
- `recordCount` (int): Number of records to create

**Example**:
```bash
curl -X POST "http://localhost:8080/api/v1/plasma/ignite?recordCount=10000"
```

**Response**:
```json
{
  "message": "🎯 Plasma drill successfully ignited! 10000 targets acquired and locked."
}
```

### Plasma Storm Controller
**Base Path**: `/api/v1/storm`

The Storm Controller provides three devastating update operations:

#### 1. Universal Apocalypse 🌍
Updates all three tables simultaneously with maximum devastation.

**Endpoint**: `POST /apocalypse`

**Parameters**:
- `plasmaCores` (int): Number of parallel threads (1-50 recommended)
- `devastationLevel` (int): Total number of update operations

**Example**:
```bash
curl -X POST "http://localhost:8080/api/v1/storm/apocalypse?plasmaCores=5&devastationLevel=1000"
```

**Use Case**: When you need to update DrillTarget, PlasmaCore, and QuantumMatrix tables simultaneously.

#### 2. Synchronized Destruction ⚡
Updates only the related tables (DrillTarget + PlasmaCore) in perfect synchronization.

**Endpoint**: `POST /synchronized-destruction`

**Parameters**:
- `plasmaCores` (int): Number of parallel threads
- `devastationLevel` (int): Total number of update operations

**Example**:
```bash
curl -X POST "http://localhost:8080/api/v1/storm/synchronized-destruction?plasmaCores=3&devastationLevel=500"
```

**Use Case**: When you need to maintain referential integrity between DrillTarget and PlasmaCore.

#### 3. Precision Strike 🎯
Focuses all firepower on a single table (DrillTarget) for surgical precision.

**Endpoint**: `POST /precision-strike`

**Parameters**:
- `plasmaCores` (int): Number of parallel threads
- `devastationLevel` (int): Total number of update operations

**Example**:
```bash
curl -X POST "http://localhost:8080/api/v1/storm/precision-strike?plasmaCores=2&devastationLevel=200"
```

**Use Case**: When you need maximum performance on a single table without foreign key constraints.

## 🧪 Testing Examples

### Small Scale Testing
```bash
# Create initial data
curl -X POST "http://localhost:8080/api/v1/plasma/ignite?recordCount=100"

# Test precision strike
curl -X POST "http://localhost:8080/api/v1/storm/precision-strike?plasmaCores=2&devastationLevel=10"

# Test synchronized destruction  
curl -X POST "http://localhost:8080/api/v1/storm/synchronized-destruction?plasmaCores=2&devastationLevel=20"

# Test universal apocalypse
curl -X POST "http://localhost:8080/api/v1/storm/apocalypse?plasmaCores=3&devastationLevel=30"
```

### Large Scale Operations
```bash
# Create 1 million records
curl -X POST "http://localhost:8080/api/v1/plasma/ignite?recordCount=1000000"

# Execute massive parallel updates
curl -X POST "http://localhost:8080/api/v1/storm/apocalypse?plasmaCores=20&devastationLevel=100000"
```

### Performance Testing
```bash
# High-intensity precision strike
curl -X POST "http://localhost:8080/api/v1/storm/precision-strike?plasmaCores=10&devastationLevel=50000"

# Multi-core synchronized destruction
curl -X POST "http://localhost:8080/api/v1/storm/synchronized-destruction?plasmaCores=15&devastationLevel=75000"
```

## 📊 Monitoring

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

### HikariCP Connection Pool Status
```bash
curl http://localhost:8080/actuator/hikaricp
```

### Application Metrics
```bash
curl http://localhost:8080/actuator/metrics
```

## ⚡ Performance Considerations

### Thread Configuration
- **Test Environment**: 2-5 plasma cores recommended
- **AWS Environment**: 10-50 plasma cores for optimal performance
- **Memory**: Monitor heap usage during large operations

### Database Optimization
- **Connection Pool**: Auto-configured based on environment
- **Batch Size**: Configurable via `plasma.batch-size` property
- **Transaction Management**: Optimized for parallel operations

### Scaling Guidelines

| Operation Size | Recommended Cores | Expected Time |
|----------------|-------------------|---------------|
| 1K - 10K       | 2-3 cores        | < 30 seconds  |
| 10K - 100K     | 5-10 cores       | 1-5 minutes   |
| 100K - 1M      | 10-20 cores      | 5-30 minutes  |
| 1M+            | 20-50 cores      | 30+ minutes   |

## 🛡️ Error Handling

The application includes comprehensive error handling:

- **Transaction Rollback**: Failed operations are automatically rolled back
- **Connection Pool Management**: Automatic connection recovery
- **Async Operation Monitoring**: Real-time status tracking
- **Resource Cleanup**: Automatic thread pool shutdown

## 🔧 Troubleshooting

### Common Issues

**1. EntityManager Transaction Error**
```
Solution: Ensure PlasmaStormWorkerService is properly injected
```

**2. Connection Pool Exhaustion**
```
Solution: Increase hikari.maximum-pool-size in configuration
```

**3. H2 Console Access Issues**
```
Solution: Verify test profile is active and use correct JDBC URL
```

## 📝 Development

### Adding New Operations

1. Create new method in `PlasmaStormWorkerService`
2. Add orchestration method in `PlasmaStormService`
3. Expose endpoint in `PlasmaStormController`
4. Follow the plasma-themed naming convention

### Custom Configurations

Modify `application-{profile}.yml` files to adjust:
- Connection pool settings
- Batch sizes
- Logging levels
- Performance parameters

## 🤝 Contributing

1. Fork the repository
2. Create your plasma branch (`git checkout -b feature/plasma-enhancement`)
3. Commit your devastation (`git commit -am 'Add devastating new feature'`)
4. Push to the branch (`git push origin feature/plasma-enhancement`)
5. Create a Pull Request with maximum firepower

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

**⚠️ Warning**: This application is designed for high-performance database operations. Use with caution in production environments and always test with small datasets first.

**🔥 Plasma Drill - When you need to obliterate database bottlenecks with surgical precision!**