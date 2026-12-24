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

// [START dialogflow_v3beta1_playbooks_import_playbook]

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Imports a playbook into a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is hosted (for example, 'global' or 'us-central1').
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 */
async function importPlaybook(projectId, locationId, agentId) {
  try {
    const apiEndpoint =
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`;

    const client = new PlaybooksClient({apiEndpoint});

    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}`;
    const playbook = {
      name: `${parent}/playbooks/00000000-0000-0000-0000-000000000000`,
      displayName: 'example-playbook',
      goal: 'Example goal',
      instruction: {
        steps: [
          {
            text: 'Example step',
          },
        ],
      },
    };
    const playbookContent = Buffer.from(JSON.stringify(playbook), 'utf8');
    const importStrategy = {
      mainPlaybookImportStrategy: 'IMPORT_STRATEGY_CREATE_NEW',
    };

    const request = {
      parent,
      playbookContent,
      importStrategy,
    };

    // ImportPlaybook initiates a long-running operation
    const [operation] = await client.importPlaybook(request);
    const [response] = await operation.promise();

    console.log(`Imported playbook: ${response.playbook}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent agent exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check if the playbook already exists or update the import strategy: ${err.message}`
      );
    } else {
      console.error(
        `Error: ImportPlaybook request failed for agent ${agentId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_playbooks_import_playbook]

module.exports = {importPlaybook};