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

// [START dialogflow_v3beta1_playbooks_playbookversion_create]
'use strict';

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Creates a version snapshot of a Dialogflow CX playbook.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} playbookId - The server-generated ID of the playbook to create a version for.
 */
async function createPlaybookVersion(projectId, locationId, agentId, playbookId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new PlaybooksClient(clientOptions);

  try {
    const parent = client.playbookPath(projectId, locationId, agentId, playbookId);
    const playbookVersion = {
      description: 'Snapshot version 1.0',
    };

    const request = {
      parent,
      playbookVersion,
    };

    const [response] = await client.createPlaybookVersion(request);
    console.log(`Created playbook version: ${response.name}`);
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    if (response.updateTime && response.updateTime.seconds) {
      console.log(
        `Update Time: ${new Date(Number(response.updateTime.seconds) * 1000).toISOString()}`
      );
    }
  } catch (err) {
    console.error(
      `error: createPlaybookVersion failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {createPlaybookVersion};
// [END dialogflow_v3beta1_playbooks_playbookversion_create]