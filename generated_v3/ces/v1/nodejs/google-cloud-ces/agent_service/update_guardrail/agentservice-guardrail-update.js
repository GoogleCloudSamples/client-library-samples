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

// [START ces_v1_agentservice_guardrail_update]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: true});

/**
 * Updates the description of an existing CES guardrail.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} appId - The ID of the parent CES App.
 * @param {string} guardrailId - The ID of the Guardrail to update.
 */
async function updateGuardrail(projectId, locationId, appId, guardrailId) {
  try {
    const guardrail = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}/guardrails/${guardrailId}`,
      description: 'Updated policy for user prompt verification and validation',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      guardrail,
      updateMask,
    };

    const [response] = await client.updateGuardrail(request);
    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: failed to update guardrail ${guardrailId} in app ${appId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateGuardrail };
// [END ces_v1_agentservice_guardrail_update]