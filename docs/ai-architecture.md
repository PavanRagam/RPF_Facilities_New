# AI Architecture

This document shows how the Facilities AI services and MCP server sit on top of the existing Facilities platform.

---

## System Context

```mermaid
graph TD
    subgraph Clients
        RESIDENT["Resident UI / Portal / App"]
        AGENT["AI Assistants (e.g., GPT-5.1, Copilot, Claude)"]
    end

    subgraph AIEdge[Facilities AI Layer]
        RESPONDER["Resident AI Responder<br/>(outside these repos)"]
        THINKER["facilities-resident-thinker-ai"]
        PROXY["facilities-ai-service-proxy<br/>(YARP)"]
        MCP["facilities-service-request-mcp-server<br/>(MCP server)"]
        FAIAPI["facilities-ai-api<br/>(HTTP API)"]
        INSPAI["facilities-ai-inspection"]
    end

    subgraph CoreAPIs[Core Facilities APIs]
        SRAPI["facilities-servicerequest-api"]
        ASSETAPI["facilities-asset-api"]
        INSPAPI["facilities-inspection-api"]
        INVAPI["facilities-inventory-api"]
        APPROVALAPI["facilities-approval-api"]
        DASHAPI["facilities-dashboard-api"]
        COMMONAPI["facilities-common-api"]
        MWOAPI["mobilefacilities-workorder-api"]
        MINSPAPI["mobilefacilities-inspection-api"]
    end

    subgraph Data[Data Stores]
        ONESITE["OneSite SQL Server"]
        SNAPDB["SnapshotDatabase"]
    end

    RESIDENT -->|chat / requests| RESPONDER
    RESPONDER --> THINKER
    RESPONDER --> PROXY
    PROXY -->|route HTTP| FAIAPI
    PROXY -->|route HTTP| INSPAI

    AGENT -->|MCP protocol| MCP

    MCP -->|OAuth2 scopes<br/>facilitiescommonapi<br/>facilitiesinspectionsapi<br/>facilitiesservicerequestsapi| SRAPI
    MCP --> COMMONAPI
    MCP --> INSPAPI

    FAIAPI --> SRAPI
    FAIAPI --> COMMONAPI

    INSPAI --> INSPAPI

    SRAPI & ASSETAPI & INSPAPI & INVAPI & APPROVALAPI & DASHAPI & COMMONAPI & MWOAPI & MINSPAPI --> ONESITE
    MWOAPI --> SNAPDB
    MINSPAPI --> SNAPDB
```

---

## Resident Chat → Service Request Flow

This flow shows how a resident conversation becomes a standard Service Request using the Resident AI stack.

```mermaid
sequenceDiagram
    participant R as Resident
    participant UI as Resident UI / Portal
    participant RESP as Resident AI Responder
    participant TH as facilities-resident-thinker-ai
    participant PR as facilities-ai-service-proxy
    participant AAPI as facilities-ai-api
    participant SRAPI as facilities-servicerequest-api
    participant DB as OneSite SQL

    R->>UI: Free-form text ("My dishwasher is leaking")
    UI->>RESP: Chat message
    RESP->>TH: Reason about intent, entities
    TH-->>RESP: Structured intent (Create SR, category, severity)
    RESP->>PR: Call AI service (HTTP)
    PR->>AAPI: Forward request
    AAPI->>SRAPI: POST /v1/ServiceRequests (OAuth2 bearer token)
    SRAPI->>DB: Execute stored proc to create SR
    DB-->>SRAPI: New SR id
    SRAPI-->>AAPI: Response { service_request_id, statusCode }
    AAPI-->>PR: HTTP response
    PR-->>RESP: HTTP response
    RESP-->>UI: AI-formatted confirmation + SR number
    UI-->>R: "We created service request #1234 for your dishwasher leak."
```

---

## MCP Tools → Facilities APIs Flow

This flow shows how an AI assistant (in an IDE or chat environment) calls the MCP server to create or read Service Requests.

```mermaid
sequenceDiagram
    participant AG as AI Assistant
    participant MCP as facilities-service-request-mcp-server
    participant SRAPI as facilities-servicerequest-api
    participant CMAPI as facilities-common-api
    participant INSPAPI as facilities-inspection-api
    participant DB as OneSite SQL

    AG->>MCP: call create-service-request tool<br/>{ pmc_id, site_id, resident ids, chat_summary }
    MCP->>SRAPI: POST /v1/ServiceRequests (OAuth2 bearer token)
    SRAPI->>DB: Execute stored proc to create SR
    DB-->>SRAPI: New SR id
    SRAPI-->>MCP: Envelope { model, statusCode, errorList }
    MCP-->>AG: { service_request_id, service_request_created, agent_response }

    AG->>MCP: call get-active-service-requests tool<br/>{ pmc_id, site_id, resident ids }
    MCP->>SRAPI: GET active SRs for resident
    SRAPI->>DB: Query active SRs
    DB-->>SRAPI: Result set
    SRAPI-->>MCP: Envelope { model: [ ... ] }
    MCP-->>AG: Simplified list of active service requests
```

---

## Purpose of the AI Layer

- **AI as a thin layer**: AI services do not introduce a new source of truth. They orchestrate calls to existing Facilities APIs.
- **Same auth model**: AI services use the same OAuth 2.0 bearer tokens and scopes as the Angular and mobile clients.
- **Reusability**: Shared tooling in `facilities-ai-common` (e.g., event producer, LangSmith evals) supports experimentation and evaluation without altering the underlying domain.

Use this document when designing new AI features or explaining to others how AI components interact with the existing Facilities stack.