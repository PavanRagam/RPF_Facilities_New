# API Inventory

> Track APIs that AI assistants and humans will reference.

## Conventions
- Document base URLs per environment.
- Include auth model and common headers.

## Services

### Service Request API
- Base URL (dev): https://dev-facilities-srapi.realpage.com
- Swagger UI (dev): https://dev-facilities-srapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-srapi.realpage.com
- Swagger UI (sat): https://sat-facilities-srapi.realpage.com/index.html
- Notes: Service Request operations for residents and staff.

### Common API
- Base URL (dev): https://dev-facilities-commonapi.realpage.com
- Swagger UI (dev): https://dev-facilities-commonapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-commonapi.realpage.com
- Swagger UI (sat): https://sat-facilities-commonapi.realpage.com/index.html
- Notes: Shared facilities-related services and reference data.

### Asset API
- Base URL (dev): https://dev-facilities-assetapi.realpage.com
- Swagger UI (dev): https://dev-facilities-assetapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-assetapi.realpage.com
- Swagger UI (sat): https://sat-facilities-assetapi.realpage.com/index.html
- Notes: Asset and equipment records.

### Inventory API
- Base URL (dev): https://dev-facilities-inventoryapi.realpage.com
- Swagger UI (dev): https://dev-facilities-inventoryapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-inventoryapi.realpage.com
- Swagger UI (sat): https://sat-facilities-inventoryapi.realpage.com/index.html
- Notes: Inventory items, stock levels, and movements.

### Inspection API
- Base URL (dev): https://dev-facilities-ispapi.realpage.com
- Swagger UI (dev): https://dev-facilities-ispapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-ispapi.realpage.com
- Swagger UI (sat): https://sat-facilities-ispapi.realpage.com/index.html
- Notes: Inspections definitions, schedules, and results.

### Approval API
- Base URL (dev): https://dev-facilities-approvalapi.realpage.com
- Swagger UI (dev): https://dev-facilities-approvalapi.realpage.com/index.html
- Base URL (sat): https://sat-facilities-approvalapi.realpage.com
- Swagger UI (sat): https://sat-facilities-approvalapi.realpage.com/index.html
- Notes: Approvals and workflow for facilities operations.

### Dashboard API
- Base URL (sat): https://sat-facilities-dashboardapi.realpage.com
- Swagger UI (sat): https://sat-facilities-dashboardapi.realpage.com/index.html
- Notes: Dashboards and aggregated metrics.

### Mobile Facilities Inspection API
- Base URL (dev): https://dev-mobilefacilities-inspectionapi.realpage.com
- Swagger UI (dev): https://dev-mobilefacilities-inspectionapi.realpage.com/index.html
- Base URL (sat): https://sat-mobilefacilities-inspectionapi.realpage.com
- Swagger UI (sat): https://sat-mobilefacilities-inspectionapi.realpage.com/index.html
- Notes: Mobile-specific inspection operations.

### Mobile Facilities Workorder API
- Base URL (dev): https://dev-mobilefacilities-workorderapi.realpage.com
- Swagger UI (dev): https://dev-mobilefacilities-workorderapi.realpage.com/index.html
- Base URL (sat): https://sat-mobilefacilities-workorderapi.realpage.com
- Swagger UI (sat): https://sat-mobilefacilities-workorderapi.realpage.com/index.html
- Notes: Mobile-specific work order operations.

> TODO: Add missing `dev` URLs (e.g., Dashboard if applicable) and `prod` base URLs when available.

**Sources (DEV URLs)**
- Derived from `appsettings.json` values in the FacilitiesAPI repo (branch: `shared-dev`).
- Primary config locations:
  - `repos/FacilitiesAPI/facilities-common-api/Facilities.Common.Api/appsettings.json`
  - `repos/FacilitiesAPI/facilities-servicerequest-api/Facilities.ServiceRequest.Api/appsettings.json`
  - `repos/FacilitiesAPI/facilities-asset-api/Facilities.Asset.Api/appsettings.json`
  - `repos/FacilitiesAPI/facilities-inventory-api/Facilities.Inventory.Api/appsettings.json`
  - `repos/FacilitiesAPI/facilities-inspection-api/Facilities.Inspection.Api/appsettings.json`
  - `repos/FacilitiesAPI/facilities-approval-api/Facilities.Approval.Api/appsettings.json`
  - `repos/FacilitiesAPI/mobilefacilities-workorder-api/MobileFacilities.Workorder.Api/appsettings.json`
  - `repos/FacilitiesAPI/mobilefacilities-inspection-api/MobileFacilities.Inspection.Api/appsettings.json`

---

## AI / Agent-Facing APIs

### Facilities AI API (Service Request Hydration)
- **Name:** Service Request Hydration API
- **Version:** 1.0.0
- **Base URL (sat):** http://facilities-ai-sat.realpage.com/facilities-service-request-api
- **Swagger UI (sat):** https://facilities-ai-sat.realpage.com/facilities-service-request-api/docs
- **OpenAPI Spec:** https://facilities-ai-sat.realpage.com/facilities-service-request-api/openapi.json
- **Auth:** OAuth 2.0 bearer token (same RealPage Unified Login as core Facilities APIs)
- **Status:** ✅ Tested and accessible (Feb 27, 2026)

**Endpoints:**
- `GET /health/ready` - Health check endpoint
- `GET /hydrate/demo` - Demo/test endpoint for hydration workflow
- `POST /hydrate` - **Main endpoint:** Hydrate service request data using AI agent with conversational session management
- `GET /auth/token-info` - Get information about the current OAuth token
- `POST /openai/realtime/session` - Create OpenAI realtime session
- `POST /event` - Service request event handling

**Key Endpoint: POST /hydrate**
- **Purpose:** AI-powered conversational service request creation and data enrichment
- **Request Model:** `SRHydrationRequest`
  ```json
  {
    "sr_data": {
      "siteId": "4341846",
      "serviceCategoryName": "Appliance",
      "serviceItemName": "Refrigerator",
      "serviceComments": "User's issue description",
      // ... additional 30+ optional fields
    },
    "hydration_complete": false,
    "confirm_sr_creation": false,
    "user_message": "Natural language message from user",
    "session_id": null  // Optional - for conversation continuity
  }
  ```
- **Response Model:** `SRHydrationResponse`
  ```json
  {
    "sr_data": {
      // Enriched/validated service request data
    },
    "agent_response": "AI assistant's response to user",
    "hydration_complete": true,
    "confirm_sr_creation": false,
    "session_id": "uuid-for-conversation-tracking"
  }
  ```
- **Notes:** 
  - Conversation history is managed by OpenAI Conversations API via `session_id`
  - On first turn, omit `session_id`; returned `session_id` must be passed on subsequent turns
  - Agent uses multi-turn conversation to gather missing information
  - Full schema documented in Swagger UI

---

### Facilities Service Request MCP Server
- **Base URL (sat):** http://facilities-ai-sat.realpage.com/facilities-service-request-mcp
- **MCP Endpoint (sat):** http://facilities-ai-sat.realpage.com/facilities-service-request-mcp/mcp/
- **Protocol:** Model Context Protocol (MCP) over HTTP
- **Auth:** OAuth 2.0 bearer token with required scopes:
  - `facilitiescommonapi`
  - `facilitiesinspectionsapi`
  - `facilitiesservicerequestsapi`
- **Status:** ✅ Tested and accessible (Feb 27, 2026)
- **Local Development:** `uv run facilities-renter-mcp` (runs on http://localhost:8000/facilities-service-request-mcp/mcp/)
- **MCP Inspector:** `npx @modelcontextprotocol/inspector@latest` (for testing MCP tools locally)

**Deployment:**
- **SAT Environment:** spend-accounting-facilities-nonprod (AWS Account: 997334016768)
  - Kubernetes Namespace: `mcp-sat`
  - EKS Cluster: spend-accounting-facilities-nonprod
- **PROD Environment:** spend-accounting-facilities-prod (AWS Account: 030230816818)
  - Kubernetes Namespace: `mcp-prod`

**MCP Tools Available:**

1. **`create-service-request`**
   - **Purpose:** Create a service request from natural language input
   - **Request:**
     ```json
     {
       "pmc_id": 111,
       "site_id": 222,
       "resident_member_id": 333,
       "resident_household_id": 444,
       "chat_summary": "My dishwasher is leaking"
     }
     ```
   - **Response (SR Created):**
     ```json
     {
       "service_request_id": 123,
       "service_request_created": true,
       "agent_response": null
     }
     ```
   - **Response (More Info Needed):**
     ```json
     {
       "service_request_id": null,
       "service_request_created": false,
       "agent_response": "Please provide the location where the water is leaking?"
     }
     ```

2. **`get-active-service-requests`**
   - **Purpose:** Fetch active service requests for a resident
   - **Request:**
     ```json
     {
       "pmc_id": 111,
       "site_id": 222,
       "resident_member_id": 333,
       "resident_household_id": 444
     }
     ```
   - **Response:**
     ```json
     [
       {
         "service_request_id": 43428,
         "created_date": "05/27/2025",
         "category": "Switch",
         "description": "Light switch does not work",
         "status": "In progress",
         "technician_notes": "The bedroom light switch is not functioning...",
         "requestor_name": "Matt Dubois"
       }
     ]
     ```

**Notes:** 
- MCP server exposes AI agent capabilities as MCP tools for integration with AI assistants (Claude Desktop, Copilot, etc.)
- Uses conversational AI to intelligently extract structured service request data from natural language
- Supports multi-turn conversations when additional clarification is needed
- Integrated with Facilities Common API, Inspections API, and Service Requests API
