# User Story Template

**Title**: {Derive from story description, e.g., "Create Common Area Inspection"}
**Area Path**: {Ask for this if you don't have it}
**Iteration Path**: {Ask for this if you don't have it}
**Launch Project ID**: {Ask for this if you don't have it}
**T-shirt Size**: XXS, XS, S, M, L, XL, XXL, XXXL
**Story Points**: (1 day = 6.5 points, 2 days = 13 points, 3 days = 20 points, 4 days = 40 points, 5+ days = 100 points)

## Azure DevOps Field Mappings
When creating work items in ADO, set the following standard field values:

**Custom.IntegrationsImpactDD**: "No"
**Custom.ProductReviewer**: "Bob Ishikawa"
**Custom.ProductSignoffDate**: {Current date}
**Custom.EngineeringReviewer**: "Steven Baggett"
**Custom.EngineeringSignoffDate**: {Current date}
**Custom.ArchitectureReviewer**: "James Romanoski"
**Custom.ArchitectureSignoffDate**: {Current date}
**Custom.OtherReviewer**: "Biranchi Tripathy"
**Custom.OtherSignoffDate**: {Current date}

**Field Mapping Reference**:
- **Title** → System.Title
- **Area Path** → System.AreaPath
- **Iteration Path** → System.IterationPath
- **Launch Project ID** → Custom.LaunchProjectID
- **T-shirt Size** → Custom.EIS_TShirt_Size
- **Story Points** → Microsoft.VSTS.Scheduling.StoryPoints
- **Priority** → Microsoft.VSTS.Common.Priority (1=Critical, 2=High, 3=Medium)
- **Description** → System.Description (HTML format)
- **Acceptance Criteria** → Microsoft.VSTS.Common.AcceptanceCriteria (HTML format)
- **Non-functional Requirements** → Custom.NonFunctionalRequirements (HTML format)
- **Tags** → System.Tags (semicolon-separated)
- **Mockups** → Custom.MockUps (HTML format - see guidance below)

### Creating Mockups for Custom.MockUps Field
Use HTML-based wireframes that render directly in Azure DevOps (do NOT use external diagram services like mermaid.ink):

**Structure Template**:
```html
<h2>Navigation Structure</h2>
<div style='background:#f5f5f5;padding:15px;margin:10px 0;border-left:4px solid #0078d4;'>
  <ul><li>Menu items, screen hierarchy</li></ul>
</div>

<h2>User Flow</h2>
<div style='background:#f5f5f5;padding:15px;margin:10px 0;border-left:4px solid #0078d4;'>
  <ol><li>Step-by-step user journey with nested bullets for decision points</li></ol>
</div>

<h2>Screen Layout - {ScreenName}</h2>
<div style='background:#f5f5f5;padding:15px;margin:10px 0;border-left:4px solid #0078d4;'>
  <pre style='background:#fff;padding:10px;'>
ASCII wireframe using box-drawing characters
  </pre>
</div>

<h2>Key Properties</h2>
<div style='background:#fff3cd;padding:15px;margin:10px 0;border-left:4px solid #ffc107;'>
  <ul><li>Feature flags, permissions, technical details</li></ul>
</div>
```

**Best Practices**:
- Use `<h2>` for section headings
- Use styled `<div>` with background colors and left borders for visual separation
- Use `<pre>` tags with ASCII art for screen layouts
- Use ordered lists `<ol>` for sequential flows, unordered `<ul>` for collections
- Include emojis for visual interest (📋 🔍 📍 ✅ ❌)
- Keep it simple - clarity over complexity

## Description
Describe the user story in more detail, including any relevant context, background, or rationale for the change. This section can also include a more detailed breakdown of the functionality being requested.  The description should be clear and concise, providing enough information for the development team to understand the requirements and implement the solution effectively.  Use this section to elaborate on the user story, including any specific features, behaviors, or interactions that are expected. This is also a good place to include any relevant technical details, such as API endpoints, data models, or design patterns that should be followed.  Follow the pattern below to ensure that all necessary information is included in the user story:
### As a ...
Describe the persona that is requesting the change (e.g., Due Diligence technician, property manager, etc.)
### I want **[capability]** 
Describe the functionality that the user needs (e.g., to create a new inspection, to add photos to an item, etc.) in order to achieve the outcome described in the next section.
### So that **[outcome]**.
Describe the value or benefit that the user will get from this functionality (e.g., I can document issues visually, I can assess shared spaces, etc.).

## Acceptance Criteria
- [ ] Criterion 1
- [ ] Criterion 2
- [ ] Criterion 3

## Non-functional Requirements
- UX / UI expectations
- Edge cases
- Dependencies

### Links
- Related technical story(ies):
- Related docs (domain, API, designs):

## Mockups & Designs
- Link to Figma designs or mockups