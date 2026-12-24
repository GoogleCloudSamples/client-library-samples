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

// [START ces_v1beta_agentservice_guardrail_delete]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Deletes a guardrail from a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the app resides.
 * @param {string} appId - The ID of the parent CES App containing the guardrail.
 * @param {string} guardrailId - The ID of the guardrail to delete.
 */
async function deleteGuardrail(projectId, locationId, appId, guardrailId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/guardrails/${guardrailId}`;
    const request = {
      name,
    };

    await client.deleteGuardrail(request);
    console.log(`Deleted guardrail: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: guardrail not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}, guardrailId=${guardrailId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied deleting guardrail (projectId=${projectId}, locationId=${locationId}, appId=${appId}, guardrailId=${guardrailId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete guardrail (projectId=${projectId}, locationId=${locationId}, appId=${appId}, guardrailId=${guardrailId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteGuardrail };
// [END ces_v1beta_agentservice_guardrail_delete]