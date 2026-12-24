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

// [START ces_v1beta_agentservice_guardrails_list]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Lists guardrails for a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location of the app.
 * @param {string} appId - The ID of the CES app to list guardrails from.
 */
async function listGuardrails(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [guardrails] = await client.listGuardrails(request);
    for (const guardrail of guardrails) {
      console.log(`Guardrail: ${guardrail.name}`);
      console.log(`Display Name: ${guardrail.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (project=${projectId}, location=${locationId}, app=${appId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (project=${projectId}, location=${locationId}, app=${appId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (project=${projectId}, location=${locationId}, app=${appId}): ${err.message}`);
    } else {
      console.error(`error: listGuardrails failed with code ${err.code} (project=${projectId}, location=${locationId}, app=${appId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listGuardrails };
// [END ces_v1beta_agentservice_guardrails_list]