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

// [START dialogflow_v3beta1_playbooks_restore_playbook_version]
'use strict';

const {PlaybooksClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Restores a specified playbook version as the current playbook draft.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent (for example, '12345678-abcd-ef01-2345-6789abcdef01').
 * @param {string} playbookId - The server-generated ID of the playbook (for example, '12345678-abcd-ef01-2345-6789abcdef01').
 * @param {string} versionId - The server-generated ID of the playbook version to restore (for example, '12345678-abcd-ef01-2345-6789abcdef01').
 */
async function restorePlaybookVersion(projectId, locationId, agentId, playbookId, versionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new PlaybooksClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/playbooks/${playbookId}/versions/${versionId}`;

    const [response] = await client.restorePlaybookVersion({name});

    if (response && response.playbook) {
      console.log(`Restored playbook: ${response.playbook.name}`);
      if (response.playbook.displayName) {
        console.log(`Display name: ${response.playbook.displayName}`);
      }
    } else {
      console.log(`Restored playbook version: ${name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Playbook version not found (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}, versionId=${versionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}, versionId=${versionId}): ${err.message}`);
    } else {
      console.error(`error: Failed to restore playbook version (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, playbookId=${playbookId}, versionId=${versionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { restorePlaybookVersion };
// [END dialogflow_v3beta1_playbooks_restore_playbook_version]