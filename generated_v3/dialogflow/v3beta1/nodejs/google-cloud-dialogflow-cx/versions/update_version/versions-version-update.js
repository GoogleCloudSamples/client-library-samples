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

// [START dialogflow_v3beta1_versions_version_update]
'use strict';

const {VersionsClient} = require('@google-cloud/dialogflow-cx').v3beta1;
const {status} = require('@grpc/grpc-js');

/**
 * Updates the description of an existing Dialogflow CX flow version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The region ID where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated ID of the flow (for example, '00000000-0000-0000-0000-000000000000' for the default start flow).
 * @param {string} versionId - The server-generated self-increasing number ID of the version to update.
 */
async function updateVersion(projectId, locationId, agentId, flowId, versionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new VersionsClient(clientOptions);

  try {
    const updateMask = {
      paths: ['description'],
    };

    const version = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`,
      description: 'Updated version description',
    };

    const request = {
      version,
      updateMask,
    };

    const [response] = await client.updateVersion(request);

    console.log(`Version name: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Create time: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    const context = `projectId=${projectId} locationId=${locationId} agentId=${agentId} flowId=${flowId} versionId=${versionId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Version not found (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else {
      console.error(`error: UpdateVersion failed (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateVersion };
// [END dialogflow_v3beta1_versions_version_update]