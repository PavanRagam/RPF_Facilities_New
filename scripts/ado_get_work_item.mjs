import fs from 'node:fs/promises';
import os from 'node:os';
import path from 'node:path';

function parseArgs(argv) {
  const args = { server: 'rp-azure-devops-onprem', orgOrCollection: 'Realpage', project: 'SpendAndAccounting', id: null };
  for (let i = 2; i < argv.length; i += 1) {
    const a = argv[i];
    const next = argv[i + 1];
    if (a === '--server' && next) args.server = next;
    else if ((a === '--collection' || a === '--org') && next) args.orgOrCollection = next;
    else if (a === '--project' && next) args.project = next;
    else if (a === '--id' && next) args.id = next;
  }
  if (!args.id) throw new Error('Missing required --id <workItemId>');
  return args;
}

function safePick(obj, keys) {
  for (const k of keys) {
    if (obj && Object.prototype.hasOwnProperty.call(obj, k)) return obj[k];
  }
  return undefined;
}

async function loadMcpConfig() {
  const mcpPath = path.join(os.homedir(), 'Library', 'Application Support', 'Code', 'User', 'mcp.json');
  const raw = await fs.readFile(mcpPath, 'utf8');
  return { mcpPath, json: JSON.parse(raw) };
}

function buildWorkItemUrl({ baseUrl, orgOrCollection, project, id }) {
  // For on-prem TFS, this is typically: https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_apis/wit/workitems/{id}
  const trimmed = baseUrl.replace(/\/$/, '');
  const encodedOrg = encodeURIComponent(orgOrCollection);
  const encodedProject = encodeURIComponent(project);
  // Use a conservative API version compatible with most TFS/Azure DevOps Server installs.
  return `${trimmed}/${encodedOrg}/${encodedProject}/_apis/wit/workitems/${encodeURIComponent(id)}?$expand=all&api-version=6.0`;
}

function basicAuthHeader(pat) {
  // Username is blank per Azure DevOps PAT basic auth convention.
  const token = Buffer.from(`:${pat}`, 'utf8').toString('base64');
  return `Basic ${token}`;
}

async function fetchJson(url, headers) {
  const res = await fetch(url, { headers });
  const text = await res.text();
  let json;
  try {
    json = JSON.parse(text);
  } catch {
    const snippet = text.slice(0, 500);
    throw new Error(`Non-JSON response (HTTP ${res.status}). First 500 chars: ${snippet}`);
  }

  if (!res.ok) {
    const message = safePick(json, ['message', 'Message']) || `HTTP ${res.status}`;
    throw new Error(`Request failed: ${message}`);
  }
  return json;
}

function summarizeWorkItem(workItem) {
  const f = workItem.fields || {};
  const rels = Array.isArray(workItem.relations) ? workItem.relations : [];

  const summary = {
    id: workItem.id,
    rev: workItem.rev,
    url: workItem.url,
    type: f['System.WorkItemType'],
    title: f['System.Title'],
    state: f['System.State'],
    reason: f['System.Reason'],
    areaPath: f['System.AreaPath'],
    iterationPath: f['System.IterationPath'],
    assignedTo: f['System.AssignedTo']?.displayName ?? f['System.AssignedTo'],
    createdBy: f['System.CreatedBy']?.displayName ?? f['System.CreatedBy'],
    createdDate: f['System.CreatedDate'],
    changedBy: f['System.ChangedBy']?.displayName ?? f['System.ChangedBy'],
    changedDate: f['System.ChangedDate'],
    tags: f['System.Tags'],
    priority: f['Microsoft.VSTS.Common.Priority'],
    severity: f['Microsoft.VSTS.Common.Severity'],
    valueArea: f['Microsoft.VSTS.Common.ValueArea'],
    businessValue: f['Microsoft.VSTS.Common.BusinessValue'],
    description: f['System.Description'],
    acceptanceCriteria: f['Microsoft.VSTS.Common.AcceptanceCriteria'],

    // SpendAndAccounting feature narrative fields (commonly used in Features)
    productVision: f['Custom.DescProductVision'],
    background: f['Custom.DescBackground'],
    objectives: f['Custom.DescObjectives'],
    keyResults: f['Custom.DescKeyResults'],
    assumptions: f['Custom.DescAssumptions'],

    // Delivery governance / release management flags
    featureFlagRequired: f['Custom.FeatureFlagRequired'],
    noReleaseRequired: f['Custom.NoReleaseRequired'],
    piCommitment: f['Custom.PICommitment'],
    productUpdate: f['Custom.ProductUpdate'],
    uatSignoffBy: f['Custom.RequirementssignoffbyUAT'],
    fieldKeys: Object.keys(f).sort(),
    relations: rels.map((r) => ({
      rel: r.rel,
      url: r.url,
      name: r.attributes?.name,
      comment: r.attributes?.comment,
    })),
    relationCounts: rels.reduce((acc, r) => {
      const rel = r.rel || 'unknown';
      acc[rel] = (acc[rel] || 0) + 1;
      return acc;
    }, {}),
  };

  return summary;
}

async function main() {
  const args = parseArgs(process.argv);
  const { mcpPath, json } = await loadMcpConfig();
  const server = json?.servers?.[args.server];
  if (!server) {
    throw new Error(`Server '${args.server}' not found in ${mcpPath}`);
  }

  const baseUrl = server?.env?.AZDO_BASE_URL;
  const pat = server?.env?.AZDO_PAT;

  if (!baseUrl) throw new Error(`Missing env.AZDO_BASE_URL for server '${args.server}' in ${mcpPath}`);
  if (!pat) throw new Error(`Missing env.AZDO_PAT for server '${args.server}' in ${mcpPath}`);

  const url = buildWorkItemUrl({ baseUrl, orgOrCollection: args.orgOrCollection, project: args.project, id: args.id });
  const headers = {
    Accept: 'application/json',
    Authorization: basicAuthHeader(pat),
  };

  const workItem = await fetchJson(url, headers);
  const summary = summarizeWorkItem(workItem);

  // Print a safe JSON summary only (no credentials).
  process.stdout.write(JSON.stringify({ ok: true, fetchedFrom: url, summary }, null, 2));
}

main().catch((err) => {
  process.stderr.write(String(err?.stack || err?.message || err) + '\n');
  process.exit(1);
});
