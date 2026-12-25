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

'use strict';

// [START dialogflow_v3beta1_playbooks_playbook_create]

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a playbook in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is located, such as 'us-central1' or 'global'.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 */
async function createPlaybook(projectId, locationId, agentId) {
  try {
    const clientOptions =
      locationId === 'global'
        ? {}
        : {apiEndpoint: `${locationId}-dialogflow.googleapis.com`};
    const client = new PlaybooksClient(clientOptions);

    // Construct the parent agent resource path
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;

    // Define the playbook configuration
    const playbook = {
      displayName: 'customer-support-playbook',
      goal: 'Guide users through troubleshooting and support',
    };

    const [response] = await client.createPlaybook({
      parent,
      playbook,
    });

    console.log(`Created playbook: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the resource does not already exist or specify a unique display name: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent agent exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreatePlaybook request failed for agent ${agentId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_playbooks_playbook_create]

module.exports = { createPlaybook };