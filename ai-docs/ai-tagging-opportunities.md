# AI Tagging Opportunities Analysis

## Executive Summary

This document identifies opportunities to implement **tags** (metadata labels) across the Facilities AI services to enhance:
- **Observability** — Better filtering in LangSmith, Elasticsearch, and logs
- **Analytics** — Aggregate metrics by tag dimensions (emergency vs. routine, channel type, action taken)
- **Feature development** — A/B testing, gradual rollouts, and experiment tracking
- **Debugging** — Quickly isolate issues by tag filters (e.g., all "emergency" requests that failed)
- **Business intelligence** — Report on AI usage patterns, conversion rates, self-service adoption

---

## Current State: Existing Metadata Patterns

### 1. **Event Producer (facilities-event-producer)**
**Location**: `facilities-ai-common/facilities-event-producer`

**Current usage**:
- `extra` field in `TaskActivityEvent` — arbitrary key-value pairs for additional context
- `metadata` auto-generated (event_id, event_timestamp)
- Task references include `ReferenceType` enum (property, lease, work_order, service_request, etc.)

**Example**:
```python
extra={
    "summary": "llm analyzed request",
    "model_used": "gpt-4o",
    "priority": "high"
}
```

✅ **Assessment**: Flexible tagging via `extra` already exists but is **underutilized**. No standardized tag schema.

---

### 2. **LangSmith Evaluations (facilities-langsmith-evals)**
**Location**: `facilities-ai-common/facilities-langsmith-evals`

**Current usage**:
- Dataset examples include `metadata` field (dict)
- Run exports preserve `metadata` from source runs
- Filters support nested fields: `output`, `input`, `metadata`

**Example**:
```python
metadata={
    "source_run_id": "abc123",
    "run_name": "service_request_creation",
    "m": 1
}
```

✅ **Assessment**: Metadata exists but lacks **consistent tag vocabulary** across experiments.

---

### 3. **Service Request MCP Server**
**Location**: `facilities-service-request-mcp-server`

**Current fields (not tags)**:
- `emergency: bool` — binary flag for priority
- `chat_summary: str` — unstructured text
- `category`, `priority_number`, `priority_name` — returned post-creation

❌ **Assessment**: **No tagging** at request ingestion. Missing context like:
- Channel (chat, SMS, voice, email)
- Intent classification (plumbing, electrical, HVAC)
- Resident segment (new, repeat, VIP)
- Property type (student housing, luxury, affordable)

---

### 4. **Resident Thinker AI**
**Location**: `facilities-resident-ai/facilities-resident-thinker-ai`

**Current structured fields**:
- `channel: Literal["chat", "sms", "voice", "email", "other"]` — channel type
- `action_taken: ActionTaken` — enum (moderation_blocked, service_request_created, etc.)
- `self_service_available: bool` — self-service flag
- `emergency: bool | None` — priority indicator

✅ **Assessment**: Good **structured response** fields. Missing:
- Intent tags (e.g., "urgent_water_leak", "noise_complaint")
- Sentiment tags ("frustrated", "calm", "grateful")
- Property context tags ("high_volume_property", "test_property")

---

### 5. **AI Inspection Service**
**Location**: `facilities-ai-inspection`

**Current fields**:
- `inspection_id`, `site_id`, `company_id` — identifiers
- `current_area` — location context
- `user_message` — unstructured input

❌ **Assessment**: **No tagging system**. Missing:
- Inspection type tags (move-in, move-out, routine, safety)
- Area tags (kitchen, bathroom, HVAC, exterior)
- Severity tags (critical, moderate, minor)
- AI confidence tags (high, medium, low)

---

## Opportunities for Tag Implementation

### **Priority 1: Service Request Creation**

#### **Where**: MCP Server + Resident Thinker AI
#### **Why**: Service requests are the primary AI output — tags enable filtering, reporting, and quality analysis.

#### **Proposed Tags**:

| Tag Category | Tag Values | Storage Location | Purpose |
|-------------|-----------|------------------|---------|
| **channel** | `chat`, `sms`, `voice`, `email`, `web_portal` | Request model | Track conversion by channel |
| **intent** | `plumbing`, `electrical`, `hvac`, `appliance`, `pest`, `noise`, `security`, `other` | Agent inference | Categorize before API call |
| **urgency** | `emergency`, `urgent`, `routine`, `deferred` | Agent inference | Separate from priority (agent perception vs. official priority) |
| **self_service_offered** | `yes`, `no` | Response model | Track self-service funnel |
| **self_service_accepted** | `yes`, `no`, `n/a` | Follow-up event | Measure self-service effectiveness |
| **duplicate_check_result** | `unique`, `duplicate_found`, `similar_found` | Tool result | Prevent duplicate tickets |
| **resident_segment** | `new`, `repeat`, `vip`, `delinquent` | Context injection | Personalize responses |
| **property_type** | `student`, `luxury`, `affordable`, `senior`, `conventional` | Property metadata | Segment by property type |
| **experiment_group** | `control`, `variant_a`, `variant_b` | Feature flag | A/B testing support |
| **ai_confidence** | `high`, `medium`, `low` | Agent output | Flag low-confidence requests for review |

#### **Implementation Locations**:

**1. Request Ingestion** (`ThinkerApiRequestModel`):
```python
class ThinkerApiRequestModel(BaseModel):
    resident_identifiers: ResidentIdentifiers
    relevant_context_from_last_user_message: str
    channel: Literal["chat", "sms", "voice", "email", "other"]
    emergency: bool | None = None
    
    # NEW: Tags field
    tags: dict[str, str] = {}  # Flexible key-value tags
```

**2. Agent Output** (`MatchedServiceRequestDetail` in MCP server):
```python
class MatchedServiceRequestDetail(BaseModel):
    service_category_id: str
    service_item_id: str
    service_issue_id: str
    additional_information_required: str | None
    
    # NEW: Inferred tags from AI analysis
    inferred_tags: dict[str, str] = {
        "intent": "plumbing",
        "urgency": "urgent",
        "ai_confidence": "high"
    }
```

**3. Response** (`CreateServiceRequestResponse`):
```python
class CreateServiceRequestResponse(BaseModel):
    service_request_id: str | None
    service_request_created: bool
    agent_response: str | None
    priority_number: str | None = None
    priority_name: str | None = None
    
    # NEW: All tags (request + inferred)
    tags: dict[str, str] = {}
```

**4. Event Production** (Task events):
```python
factory.build_activity(
    task_id=task_id,
    name="Service Request Created",
    code=TaskCode.CREATE_MAINTENANCE_REQUEST,
    status=TaskStatus.COMPLETED,
    summary="AI agent created service request from resident chat",
    extra={
        "service_request_id": sr_id,
        "channel": "chat",
        "intent": "plumbing",
        "urgency": "urgent",
        "self_service_offered": "yes",
        "ai_confidence": "high",
        "experiment_group": "variant_a"
    }
)
```

---

### **Priority 2: Inspection Workflows**

#### **Where**: AI Inspection Service
#### **Why**: Inspections are complex multi-step workflows — tags enable tracking progress, severity, and AI reasoning quality.

#### **Proposed Tags**:

| Tag Category | Tag Values | Storage Location | Purpose |
|-------------|-----------|------------------|---------|
| **inspection_type** | `move_in`, `move_out`, `routine`, `safety`, `annual` | Request model | Filter by inspection type |
| **area** | `kitchen`, `bathroom`, `living_room`, `bedroom`, `hvac`, `exterior` | Context tracking | Track which areas trigger AI assistance |
| **severity** | `critical`, `moderate`, `minor`, `pass` | AI analysis | Flag issues requiring human review |
| **ai_agent_used** | `summary_agent`, `thinker_agent`, `update_agent` | Session metadata | Track which agent was active |
| **conversation_turn** | `1`, `2`, `3+` | Turn counter | Measure conversation length |
| **clarification_needed** | `yes`, `no` | Agent output | Track when AI needs more info |

#### **Implementation**:

**Inspection Request Model**:
```python
class InspectionRequest(BaseModel):
    inspection_checklist: InspectionChecklist
    user_message: Optional[str] = None
    current_area: Optional[str] = None
    company_id: Optional[str] = None
    
    # NEW: Tags
    tags: dict[str, str] = {}
```

**Session Metadata** (stored in Redis cache):
```python
CONVERSATION_CACHE_KEY_FORMAT = "conversation:{inspection_id}:{site_id}:chat_history"

# Store tags alongside conversation
tags_cache_key = f"conversation:{inspection_id}:{site_id}:tags"
cache.set(tags_cache_key, {
    "inspection_type": "move_out",
    "area": "kitchen",
    "agent": "summary_agent",
    "turn_count": "3"
})
```

---

### **Priority 3: Observability & Evaluation**

#### **Where**: LangSmith eval runs, OpenTelemetry traces, Elasticsearch logs
#### **Why**: Tags make it easy to filter, aggregate, and drill down into AI performance.

#### **Proposed Standard Tags** (across all AI services):

| Tag | Purpose |
|-----|---------|
| `environment` | `dev`, `sat`, `prod` |
| `service` | `mcp-server`, `thinker-ai`, `inspection-ai` |
| `model` | `gpt-4o`, `gpt-4.1`, `claude-3-opus` |
| `version` | `v1.2.3` (service version) |
| `user_id` | Hashed resident or staff identifier |
| `property_id` | Site identifier |
| `pmc_id` | Property management company identifier |
| `session_id` | Conversation or workflow session |
| `experiment` | `baseline`, `self_service_v2`, `emergency_triage` |

#### **Implementation**:

**LangSmith Runs**:
```python
# When creating LangSmith dataset examples
client.create_example(
    dataset_id="service-request-eval",
    inputs={"user_message": "My sink is leaking"},
    outputs={"created": True},
    metadata={
        "channel": "chat",
        "intent": "plumbing",
        "urgency": "urgent",
        "environment": "sat",
        "model": "gpt-4o",
        "version": "v2.1.0"
    }
)
```

**OpenTelemetry Traces** (via `facilities_otel`):
```python
@traced(span_kind=OpenInferenceSpanKindValues.CHAIN)
async def try_create_service_request(request: CreateServiceRequest):
    # Add tags as span attributes
    span = trace.get_current_span()
    span.set_attribute("channel", request.tags.get("channel", "unknown"))
    span.set_attribute("intent", request.tags.get("intent", "unknown"))
    span.set_attribute("environment", os.getenv("ENVIRONMENT", "dev"))
    span.set_attribute("model", os.getenv("OPENAI_MODEL_NAME", "gpt-4.1"))
```

**Elasticsearch Logs**:
```python
logger.info(
    "Service request created",
    extra={
        "service_request_id": sr_id,
        "channel": "chat",
        "intent": "plumbing",
        "urgency": "urgent",
        "environment": "sat",
        "model": "gpt-4o"
    }
)
```

---

### **Priority 4: Self-Service Tracking**

#### **Where**: Resident Thinker AI + Event Producer
#### **Why**: Self-service is a key AI value proposition — tags enable funnel analysis (offered → viewed → completed).

#### **Self-Service Funnel Tags**:

| Stage | Tag | Values | Event |
|-------|-----|--------|-------|
| Offer | `self_service_offered` | `yes`, `no` | Agent response |
| View | `self_service_viewed` | `yes`, `no` | User clicked link |
| Start | `self_service_started` | `yes`, `no` | User began steps |
| Complete | `self_service_completed` | `yes`, `no`, `abandoned` | Final outcome |
| Escalate | `self_service_escalated_to_sr` | `yes`, `no` | Created SR after |

#### **Implementation**:

**Agent Response**:
```python
class ThinkerApiResponseModel(BaseModel):
    self_service_available: bool | None
    instructions: str
    action_taken: ActionTaken | None = None
    
    # NEW: Self-service tracking tags
    tags: dict[str, str] = {
        "self_service_offered": "yes",
        "self_service_category": "dishwasher_troubleshooting"
    }
```

**Follow-up Events** (sent by Responder or UI):
```python
# When resident clicks self-service link
task_event_factory.build_activity(
    task_id=task_id,
    code=TaskCode.SERVICE_REQUEST,
    status=TaskStatus.IN_PROGRESS,
    summary="Resident viewed self-service instructions",
    extra={
        "self_service_viewed": "yes",
        "self_service_category": "dishwasher_troubleshooting"
    }
)

# When resident completes self-service
task_event_factory.build_activity(
    task_id=task_id,
    code=TaskCode.SERVICE_REQUEST,
    status=TaskStatus.COMPLETED,
    summary="Resident completed self-service, no SR needed",
    extra={
        "self_service_completed": "yes",
        "self_service_category": "dishwasher_troubleshooting"
    }
)

# When resident escalates to SR after trying self-service
task_event_factory.build_activity(
    task_id=task_id,
    code=TaskCode.CREATE_MAINTENANCE_REQUEST,
    status=TaskStatus.COMPLETED,
    summary="SR created after self-service attempt",
    extra={
        "self_service_escalated_to_sr": "yes",
        "self_service_category": "dishwasher_troubleshooting"
    }
)
```

---

## Implementation Recommendations

### **Phase 1: Foundation (Weeks 1-2)**

1. **Define Tag Schema** — Create `ai-docs/ai-tag-schema.md` with:
   - Standard tag vocabulary (approved keys and values)
   - Naming conventions (snake_case, no spaces, alphanumeric)
   - Validation rules (max length, allowed characters)

2. **Add `tags` Field to Core Models**:
   - `ThinkerApiRequestModel`
   - `CreateServiceRequest`
   - `CreateServiceRequestResponse`
   - `InspectionRequest`
   - `ServiceRequestInfo`

3. **Update Event Producer** — Standardize `extra` field usage:
   - Document required vs. optional tags
   - Add helper methods for common tag sets

---

### **Phase 2: Instrumentation (Weeks 3-4)**

1. **Service Request MCP Server**:
   - Tag ingestion at request time
   - Tag inference by agent (intent, urgency, confidence)
   - Tag propagation to Facilities API (store in SR notes or custom fields if supported)
   - Tag emission to event stream

2. **Resident Thinker AI**:
   - Tag extraction from `channel` field
   - Tag inference from `action_taken`
   - Self-service tags

3. **Inspection AI**:
   - Tag inspection type, area, severity
   - Tag agent used and conversation turns

---

### **Phase 3: Observability (Weeks 5-6)**

1. **LangSmith Integration**:
   - Automatic tag injection into all eval runs
   - Tag-based dataset filtering
   - Tag-based metric aggregation

2. **OpenTelemetry**:
   - Tag propagation as span attributes
   - Correlation ID linking across services

3. **Elasticsearch Dashboards**:
   - Tag-based log filtering
   - Tag aggregation charts (requests by channel, intent, urgency)

---

### **Phase 4: Analytics & Reporting (Weeks 7-8)**

1. **Build Tag-Based Reports**:
   - SR creation rate by channel
   - Self-service offer vs. acceptance rate
   - Emergency vs. routine distribution
   - AI confidence vs. success rate

2. **Experiment Tracking**:
   - A/B test results by `experiment_group` tag
   - Feature flag rollout analysis

3. **Quality Monitoring**:
   - Flag low-confidence predictions for review
   - Track moderation block rate
   - Measure clarification request frequency

---

## Tagging Best Practices

### **1. Tag Naming**
- Use `snake_case` (e.g., `self_service_offered`)
- Lowercase only
- Descriptive but concise
- Avoid abbreviations unless standard (e.g., `sr_id` is acceptable)

### **2. Tag Values**
- Prefer enums over free text when possible
- Use `yes`/`no` for boolean tags (more log-friendly than `true`/`false`)
- Use consistent vocabulary (e.g., always `emergency`, never `urgent` for same concept)

### **3. Tag Lifecycle**
- **Request tags** — Known at ingestion (channel, resident segment, property type)
- **Inferred tags** — Determined by AI agent (intent, urgency, confidence)
- **Result tags** — Known after action (service_request_created, self_service_offered)
- **Follow-up tags** — Tracked over time (self_service_completed, duplicate_detected)

### **4. Tag Propagation**
- Tags should flow: Request → Agent → Response → Events → Logs → Analytics
- Use context variables or thread-local storage to carry tags through async calls
- Store tags in Redis cache for multi-turn conversations

### **5. Privacy**
- Never include PII in tags (names, emails, phone numbers)
- Hash or tokenize user identifiers if needed
- Property/PMC IDs are safe (already anonymized)

---

## Expected Benefits

### **Operational**
- **Faster debugging** — Filter logs by tag to isolate failures (e.g., all `channel=sms` errors)
- **Better on-call** — Alert on high-severity tags (`urgency=emergency` + `ai_confidence=low`)
- **Quality assurance** — Sample and review low-confidence predictions

### **Product**
- **A/B testing** — Compare conversion rates by `experiment_group`
- **Feature analysis** — Measure self-service adoption by property type
- **Channel optimization** — Identify best-performing channels

### **Business**
- **Usage reporting** — SR creation by channel, intent, property type
- **ROI calculation** — Self-service completion rate (avoided SR costs)
- **Segmentation** — Tailor AI behavior by resident segment or property type

---

## Next Steps

1. **Review this analysis** with product, engineering, and AI teams
2. **Prioritize tag categories** — Which deliver most value soonest?
3. **Create implementation plan** — Assign to AI Developer(s)
4. **Define tag schema** — Document in `ai-docs/ai-tag-schema.md`
5. **Build Phase 1** — Add `tags` field to core models
6. **Validate Phase 1** — Ensure tags flow end-to-end
7. **Iterate** — Add more tags as new use cases emerge
