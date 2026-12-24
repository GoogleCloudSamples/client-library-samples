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

// [START ces_v1_agentservice_guardrail_get]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');

const client = new AgentServiceClient({fallback: 'rest'});

/**
 * Retrieves a guardrail from a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the CES app resides.
 * @param {string} appId - The ID of the parent CES app.
 * @param {string} guardrailId - The ID of the guardrail to retrieve.
 */
async function getGuardrail(projectId, locationId, appId, guardrailId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/guardrails/${guardrailId}`;

    const request = {
      name,
    };

    const [guardrail] = await client.getGuardrail(request);
    console.log(`Retrieved guardrail: ${guardrail.name}`);
    console.log(`Guardrail display name: ${guardrail.displayName}`);
  } catch (err) {
    console.error(
      `error: failed to retrieve guardrail ${guardrailId} in project ${projectId}, location ${locationId}, app ${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getGuardrail };
// [END ces_v1_agentservice_guardrail_get]