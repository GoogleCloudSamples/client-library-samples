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

// [START dialogflow_v3beta1_playbooks_export_playbook]
'use strict';

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Exports a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the agent and playbook are located (for example, 'us-central1').
 * @param {string} agentId - Server-generated ID of the Agent (for example, 'example-agent-id').
 * @param {string} playbookId - Server-generated ID of the Playbook to export (for example, 'example-playbook-id').
 */
async function exportPlaybook(projectId, locationId, agentId, playbookId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new PlaybooksClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}`;

    const request = {
      name,
    };

    // ExportPlaybook initiates a long-running operation
    const [operation] = await client.exportPlaybook(request);
    const [response] = await operation.promise();

    console.log(`Exported playbook: ${name}`);
    if (response.playbookUri) {
      console.log(`Playbook Cloud Storage URI: ${response.playbookUri}`);
    }
    if (response.playbookContent) {
      console.log('Playbook content exported successfully.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Playbook not found (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument provided (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to export playbook (project=${projectId}, location=${locationId}, agent=${agentId}, playbook=${playbookId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { exportPlaybook };
// [END dialogflow_v3beta1_playbooks_export_playbook]