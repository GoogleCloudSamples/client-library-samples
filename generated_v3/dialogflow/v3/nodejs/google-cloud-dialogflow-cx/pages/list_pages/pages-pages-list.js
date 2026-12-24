/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START dialogflow_v3_pages_pages_list]
'use strict';

const {PagesClient} = require('@google-cloud/dialogflow-cx');

/**
 * Lists pages in a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent (for example, 'example-agent-id').
 * @param {string} flowId - The unique identifier of the flow (for example, '00000000-0000-0000-0000-000000000000' for default start flow or a flow UUID).
 */
async function listPages(projectId, locationId, agentId, flowId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new PagesClient(clientOptions);

  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const request = {
      parent,
    };

    const [pages] = await client.listPages(request);

    for (const page of pages) {
      console.log(`Page: ${page.displayName} (${page.name})`);
    }
  } catch (err) {
    console.error(
      `error: listPages failed for project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listPages };
// [END dialogflow_v3_pages_pages_list]