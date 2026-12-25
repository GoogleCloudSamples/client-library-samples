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

// [START ces_v1_agentservice_guardrails_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

/**
 * Lists all guardrails in a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us').
 * @param {string} appId - The ID of the parent app whose guardrails are listed.
 */
async function listGuardrails(projectId, locationId, appId) {
  const client = new AgentServiceClient({
    apiEndpoint: `ces.${locationId}.rep.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [guardrails] = await client.listGuardrails(request);

    if (guardrails.length === 0) {
      console.log('No guardrails found.');
      return;
    }

    for (const guardrail of guardrails) {
      console.log(`Guardrail name: ${guardrail.name}`);
      console.log(`Guardrail display name: ${guardrail.displayName}`);
      if (guardrail.createTime && guardrail.createTime.seconds) {
        const created = new Date(
          Number(guardrail.createTime.seconds) * 1000
        ).toISOString();
        console.log(`Guardrail create time: ${created}`);
      }
      console.log(`Guardrail enabled: ${Boolean(guardrail.enabled)}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list guardrails for project=${projectId} location=${locationId} app=${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {listGuardrails};
// [END ces_v1_agentservice_guardrails_list]