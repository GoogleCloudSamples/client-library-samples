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

// [START dialogflow_v3_playbooks_playbook_update]
'use strict';

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Updates an existing Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow CX location ID (for example, 'global' or 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} playbookId - The ID of the playbook to update.
 */
async function updatePlaybook(projectId, locationId, agentId, playbookId) {
  const clientOptions = {};
  if (locationId && locationId !== 'global') {
    clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
  }
  const client = new PlaybooksClient(clientOptions);

  try {
    const playbook = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}`,
      displayName: 'example-updated-playbook',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      playbook,
      updateMask,
    };

    const [response] = await client.updatePlaybook(request);

    console.log(`Updated playbook: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: playbook not found for project=${projectId} location=${locationId} agent=${agentId} playbook=${playbookId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} agent=${agentId} playbook=${playbookId}: ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (code ${err.code}) for project=${projectId} location=${locationId} agent=${agentId} playbook=${playbookId}: ${err.message}`);
    } else {
      console.error(`error: unexpected error for project=${projectId} location=${locationId} agent=${agentId} playbook=${playbookId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updatePlaybook };
// [END dialogflow_v3_playbooks_playbook_update]