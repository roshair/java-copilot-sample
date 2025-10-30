# Spring Boot Copilot Demo - Project Diagram

## Architecture Overview

```mermaid
graph TB
    subgraph "External Layer"
        Client[HTTP Client/Browser]
        Docker[Docker Container]
    end
    
    subgraph "Spring Boot Application"
        subgraph "Web Layer"
            Controller[DemoController]
        end
        
        subgraph "Application Core"
            App[CopilotDemoApplication<br/>@SpringBootApplication]
        end
        
        subgraph "Configuration"
            Props[application.properties]
            JSON[colors.json]
        end
    end
    
    subgraph "Build & Dependencies"
        Maven[Maven<br/>pom.xml]
        SpringWeb[spring-boot-starter-web]
        SpringTest[spring-boot-starter-test]
        OpenAPI[springdoc-openapi-starter-webmvc-ui]
    end
    
    Client -->|HTTP Requests| Controller
    Controller -->|REST Endpoints| Client
    App -->|Bootstraps| Controller
    Maven -->|Manages| SpringWeb
    Maven -->|Manages| SpringTest
    Maven -->|Manages| OpenAPI
    Docker -->|Containerizes| App
    Props -->|Configures| App
    JSON -->|Resource| App

    classDef controller fill:#e1f5fe
    classDef app fill:#f3e5f5
    classDef config fill:#fff3e0
    classDef build fill:#e8f5e8
    
    class Controller controller
    class App app
    class Props,JSON config
    class Maven,SpringWeb,SpringTest,OpenAPI build
```

## Project Structure

```mermaid
graph LR
    subgraph "copilot-demo/"
        subgraph "src/"
            subgraph "main/"
                subgraph "java/com/microsoft/hackathon/copilotdemo/"
                    MainApp[CopilotDemoApplication.java]
                    subgraph "controller/"
                        DemoCtrl[DemoController.java]
                    end
                end
                subgraph "resources/"
                    AppProps[application.properties]
                    ColorsJson[colors.json]
                end
            end
            subgraph "test/"
                subgraph "java/com/microsoft/hackathon/copilotdemo/"
                    TestApp[CopilotDemoApplicationTests.java]
                end
            end
        end
        PomXml[pom.xml]
        DockerFile[Dockerfile]
        MvnWrapper[mvnw/mvnw.cmd]
        GitIgnore[.gitignore]
        subgraph "target/"
            Classes[Compiled Classes]
        end
    end

    classDef javaFile fill:#b3e5fc
    classDef configFile fill:#fff9c4
    classDef buildFile fill:#c8e6c9
    
    class MainApp,DemoCtrl,TestApp javaFile
    class AppProps,ColorsJson,PomXml,DockerFile,GitIgnore configFile
    class MvnWrapper,Classes buildFile
```

## API Endpoints Flow

```mermaid
sequenceDiagram
    participant Client
    participant DemoController
    
    Note over Client,DemoController: Available REST Endpoints
    
    Client->>DemoController: GET /hello?key=value
    DemoController-->>Client: "hello value" or "key not passed"
    
    Client->>DemoController: GET /diffdates?date1=01-01-2023&date2=31-12-2023
    DemoController-->>Client: "365" (days difference)
    
    Client->>DemoController: GET /validatespanishphone?phoneNumber=+34612345678
    DemoController-->>Client: true/false (validation result)
```

## Technology Stack

```mermaid
graph TB
    subgraph "Runtime Environment"
        Java17[Java 17]
    end
    
    subgraph "Framework"
        SpringBoot[Spring Boot 3.1.1]
        SpringWeb[Spring Web MVC]
    end
    
    subgraph "Build Tools"
        Maven[Apache Maven]
        MavenWrapper[Maven Wrapper]
    end
    
    subgraph "Documentation"
        OpenAPI[OpenAPI 3/Swagger UI]
    end
    
    subgraph "Testing"
        JUnit[JUnit 5]
        SpringBootTest[Spring Boot Test]
    end
    
    subgraph "Containerization"
        Docker[Docker]
    end
    
    Java17 --> SpringBoot
    SpringBoot --> SpringWeb
    SpringBoot --> OpenAPI
    SpringBoot --> JUnit
    SpringBoot --> SpringBootTest
    Maven --> MavenWrapper
    Maven --> SpringBoot
    Docker --> Java17

    classDef framework fill:#e3f2fd
    classDef tools fill:#f1f8e9
    classDef testing fill:#fce4ec
    
    class SpringBoot,SpringWeb framework
    class Maven,MavenWrapper,Docker tools
    class JUnit,SpringBootTest testing
```

## Component Dependencies

```mermaid
graph LR
    subgraph "Maven Dependencies"
        SpringBootStarterWeb[spring-boot-starter-web<br/>Provides: Web MVC, Tomcat, Jackson]
        SpringBootStarterTest[spring-boot-starter-test<br/>Provides: JUnit, Mockito, TestContainers]
        SpringDocOpenAPI[springdoc-openapi-starter-webmvc-ui<br/>Provides: Swagger UI, OpenAPI 3]
    end
    
    subgraph "Application Components"
        DemoController --> SpringBootStarterWeb
        CopilotDemoApplication --> SpringBootStarterWeb
        CopilotDemoApplicationTests --> SpringBootStarterTest
        SwaggerUI[Swagger UI] --> SpringDocOpenAPI
    end
    
    classDef dependency fill:#ffecb3
    classDef component fill:#c8e6c9
    
    class SpringBootStarterWeb,SpringBootStarterTest,SpringDocOpenAPI dependency
    class DemoController,CopilotDemoApplication,CopilotDemoApplicationTests,SwaggerUI component
```

## Deployment Architecture

```mermaid
graph TB
    subgraph "Development"
        IDE[VS Code/IntelliJ]
        LocalMaven[Local Maven]
    end
    
    subgraph "Build Process"
        Compile[Maven Compile]
        Test[Maven Test]
        Package[Maven Package]
    end
    
    subgraph "Artifacts"
        JAR[copilot-demo-0.0.1-SNAPSHOT.jar]
        DockerImage[Docker Image]
    end
    
    subgraph "Runtime"
        EmbeddedTomcat[Embedded Tomcat Server]
        Port8080[Port 8080]
    end
    
    IDE --> LocalMaven
    LocalMaven --> Compile
    Compile --> Test
    Test --> Package
    Package --> JAR
    JAR --> EmbeddedTomcat
    DockerImage --> EmbeddedTomcat
    EmbeddedTomcat --> Port8080

    classDef dev fill:#e8eaf6
    classDef build fill:#f3e5f5
    classDef artifact fill:#e0f2f1
    classDef runtime fill:#fff3e0
    
    class IDE,LocalMaven dev
    class Compile,Test,Package build
    class JAR,DockerImage artifact
    class EmbeddedTomcat,Port8080 runtime
```

## Key Features

- **RESTful API**: Three endpoints with different functionalities
- **Input Validation**: Phone number format validation with regex
- **Date Processing**: Date difference calculation with error handling
- **Containerization**: Docker support for easy deployment
- **API Documentation**: Integrated Swagger UI for API exploration
- **Testing**: Unit test structure in place
- **Maven Build**: Standard Maven project structure with wrapper

## Endpoints Summary

| Endpoint | Method | Parameters | Description |
|----------|--------|------------|-------------|
| `/hello` | GET | `key` (optional) | Returns greeting message |
| `/diffdates` | GET | `date1`, `date2` (required) | Calculates days between dates |
| `/validatespanishphone` | GET | `phoneNumber` (required) | Validates Spanish phone format |

Access Swagger UI at: `http://localhost:8080/swagger-ui.html` (when running)
