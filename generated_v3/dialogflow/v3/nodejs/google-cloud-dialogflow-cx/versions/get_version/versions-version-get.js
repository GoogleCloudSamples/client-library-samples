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

// [START dialogflow_v3_versions_version_get]
'use strict';

const {VersionsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves a Dialogflow CX flow version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the agent is hosted (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent. Read this ID from an existing agent resource (for example, ListAgents or GetAgent response).
 * @param {string} flowId - The ID of the flow (for example, '00000000-0000-0000-0000-000000000000' for the default start flow, or a server-generated flow ID).
 * @param {string} versionId - The server-generated numerical ID of the version (for example, '1'). Retrieve this ID from an existing version resource or ListVersions response.
 */
async function getVersion(projectId, locationId, agentId, flowId, versionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new VersionsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`;

    const request = {
      name,
    };

    const [version] = await client.getVersion(request);

    console.log(`Version Name: ${version.name}`);
    console.log(`Display Name: ${version.displayName}`);
    console.log(`State: ${version.state}`);
  } catch (err) {
    console.error(
      `error: failed to get version (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, versionId=${versionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {getVersion};
// [END dialogflow_v3_versions_version_get]