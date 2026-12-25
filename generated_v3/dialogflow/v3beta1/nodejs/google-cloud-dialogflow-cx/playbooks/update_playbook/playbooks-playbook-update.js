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

// [START dialogflow_v3beta1_playbooks_playbook_update]
'use strict';

const {v3beta1} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates the display name of an existing Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow CX location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} playbookId - The server-generated ID of the playbook to update.
 */
async function updatePlaybook(projectId, locationId, agentId, playbookId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new v3beta1.PlaybooksClient(clientOptions);

  try {
    const playbook = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}`,
      displayName: 'Updated Playbook Display Name',
    };

    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updatePlaybook({
      playbook,
      updateMask,
    });

    console.log(`Updated playbook name: ${response.name}`);
    console.log(`Updated display name: ${response.displayName}`);
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.INVALID_ARGUMENT ||
      err.code === status.PERMISSION_DENIED
    ) {
      console.error(
        `error: updatePlaybook failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updatePlaybook };
// [END dialogflow_v3beta1_playbooks_playbook_update]