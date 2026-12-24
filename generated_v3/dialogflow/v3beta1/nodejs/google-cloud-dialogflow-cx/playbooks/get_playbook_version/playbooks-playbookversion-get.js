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

// [START dialogflow_v3beta1_playbooks_playbookversion_get]

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a specific version of a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} playbookId - The server-generated ID of the playbook.
 * @param {string} versionId - The server-generated ID of the playbook version.
 */
async function getPlaybookVersion(projectId, locationId, agentId, playbookId, versionId) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`;

    const client = new PlaybooksClient({apiEndpoint});

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/versions/${versionId}`;

    const [response] = await client.getPlaybookVersion({name});

    console.log(`Playbook version: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetPlaybookVersion request failed for playbook version ${versionId} in playbook ${playbookId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_playbooks_playbookversion_get]

module.exports = {getPlaybookVersion};