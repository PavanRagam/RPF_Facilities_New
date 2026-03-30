# [Mobile DD] {Story Title}

**Title**: {Story Title}  
**Parent Feature**: {work item ID} - {work item title}  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: {Critical|High|Medium|Low}  
**T-shirt Size**: {XS|S|M|L|XL}  
**Story Points**: {number}

## Story
As a **{role}**, I want to **{action}** so that **{outcome}**.

## Description
{2-3 paragraph narrative explaining the story's purpose, context, and key behaviors. Include:
- What functionality this story delivers
- How it fits into the broader feature
- Key user workflows it enables
- Important technical context or constraints}

## Acceptance Criteria

### {Section Name}
- [ ] {Testable criterion}
- [ ] {Testable criterion}

### {Section Name}
- [ ] {Testable criterion}
- [ ] {Testable criterion}

{Repeat sections as needed. Group related criteria under descriptive section headings.}

## Translation Keys Required
{Only include this section if the story introduces new UI text}

- [ ] `{namespace}.{key}` — default: "{English text}"
- [ ] `{namespace}.{key}` — default: "{English text}"

{Examples:
- `due_diligence.inspection_title` — default: "Inspection"
- `due_diligence.create_site_button` — default: "Create New Site"
}

## Technical Notes

### Architecture
{High-level architecture decisions, patterns to follow, component hierarchy}

### Component Structure
{File paths and component responsibilities}
```
src/
  screens/
    dueDiligence/
      {ScreenName}Screen.tsx
  hooks/
    dueDiligence/
      use{HookName}.ts
  services/
    dueDiligence/
      {serviceName}Service.ts
```

### Data Flow
{TanStack Query keys, API endpoints, caching strategy, optimistic updates}

### Component Patterns
{Specific patterns from existing codebase to follow, e.g., "Follow InspectionListScreen pattern"}

### Performance Considerations
{Lazy loading, pagination, image optimization, etc.}

## Dependencies

### Blocking
{List stories that MUST be completed before this story can begin}
- Story-{##}: {Title} — {Reason why it's blocking}

### Related
{List stories that share context, APIs, or components}
- Story-{##}: {Title} — {Nature of relationship}

### External
{APIs, services, or infrastructure that must be available}
- {API/Service name} — {Endpoint or capability needed}

## Non-functional Requirements

### Performance
- {Metric}: {Target} (e.g., "Screen load time: < 500ms")
- {Metric}: {Target} (e.g., "API response time: < 1s")

### Accessibility
- Screen reader support: {Requirements}
- Keyboard navigation: {Requirements}
- Color contrast: {Requirements (WCAG AA compliance)}
- Touch target size: {Minimum 44x44pt per iOS/Android guidelines}

### Security
- Authentication: {Requirements}
- Authorization: {Permissions/rights required}
- Data protection: {Sensitive data handling}

### Offline Support
- {Description of offline behavior}
- {Sync strategy when connectivity restored}
- {User feedback for offline state}

### Platform Compatibility
- iOS: {Minimum version}
- Android: {Minimum version}
- Tablet/iPad: {Responsive layout requirements if applicable}

## Test Cases
See: `TestCases/story-{##}-{slug}.md`

{If test cases are embedded, use sections:}

### Test Case 1: {Name}
**Preconditions**: {Setup required}
**Steps**:
1. {Step}
2. {Step}
**Expected Result**: {Outcome}

### Test Case 2: {Name}
**Preconditions**: {Setup required}
**Steps**:
1. {Step}
2. {Step}
**Expected Result**: {Outcome}

## Mockups & Designs

### Screen Layout
{ASCII wireframe or description}

```
┌─────────────────────────────────┐
│  ← Back         {Title}         │
├─────────────────────────────────┤
│                                 │
│  {Content area}                 │
│                                 │
│                                 │
└─────────────────────────────────┘
```

### Design Resources
- Figma: {Link}
- Reference screens: {Existing screens to reference}
- Design system: {Components/patterns to use}

## Links
- **Official Spec**: {Link to source requirements doc}
- **API Documentation**: {Swagger/OpenAPI links}
- **Related Epic/Feature**: {Azure DevOps work item link}
- **Design System**: {Link to design guidelines}
