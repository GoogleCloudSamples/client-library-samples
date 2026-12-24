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

// [START dialogflow_v3beta1_versions_version_get]

const {VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

const client = new VersionsClient();

/**
 * Use the getVersion method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated unique identifier of the flow.
 * @param {string} versionId - The server-generated identifier of the version. This is a sequential integer generated upon version creation.
 */
async function getVersion(projectId, locationId, agentId, flowId, versionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`;

    const request = {
      name,
    };

    const [version] = await client.getVersion(request);
    console.log(`Retrieved version: ${version.name}`);
    console.log(`Display Name: ${version.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetVersion request failed for version ${versionId} in flow ${flowId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_versions_version_get]

module.exports = { getVersion };