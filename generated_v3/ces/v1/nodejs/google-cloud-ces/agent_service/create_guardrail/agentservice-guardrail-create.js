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

// [START ces_v1_agentservice_guardrail_create]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient({fallback: true});

/**
 * Creates a guardrail in a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the CES app is deployed.
 * @param {string} appId - The ID of the CES app in which to create the guardrail.
 * @param {string} guardrailId - The caller-specified ID to use for the guardrail. If omitted, the server assigns an ID.
 */
async function createGuardrail(projectId, locationId, appId, guardrailId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const guardrail = {
      displayName: 'Sample Guardrail',
      contentFilter: {
        matchType: 'WORD_BOUNDARY_STRING_MATCH',
        bannedContents: ['confidential'],
      },
    };

    const request = {
      parent,
      guardrailId,
      guardrail,
    };

    const [response] = await client.createGuardrail(request);
    console.log(`Resource ID: ${response.name}`);
    if (response.displayName !== undefined) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds !== undefined) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    if (response.enabled !== undefined) {
      console.log(`Enabled: ${response.enabled}`);
    }
    if (response.etag) {
      console.log(`Etag: ${response.etag}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: guardrail already exists (project_id=${projectId}, location=${locationId}, app_id=${appId}, guardrail_id=${guardrailId}): ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: parent app not found (project_id=${projectId}, location=${locationId}, app_id=${appId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid guardrail argument (project_id=${projectId}, location=${locationId}, app_id=${appId}, guardrail_id=${guardrailId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to create guardrail (project_id=${projectId}, location=${locationId}, app_id=${appId}, guardrail_id=${guardrailId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createGuardrail };
// [END ces_v1_agentservice_guardrail_create]