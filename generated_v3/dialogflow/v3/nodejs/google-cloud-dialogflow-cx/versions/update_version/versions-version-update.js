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

// [START dialogflow_v3_versions_version_update]
'use strict';

const {VersionsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Updates an existing Dialogflow CX flow version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dialogflow CX location ID (for example, "global").
 * @param {string} agentId - The server-generated ID of the Dialogflow CX agent.
 * @param {string} flowId - The server-generated ID of the flow containing the version. For the default start flow, use "00000000-0000-0000-0000-000000000000".
 * @param {string} versionId - The server-generated ID of the version to update. This is an auto-incrementing integer identifier generated upon version creation.
 */
async function updateVersion(projectId, locationId, agentId, flowId, versionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new VersionsClient(clientOptions);

  try {
    const version = {
      name: `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`,
      description: 'Updated flow version description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      version,
      updateMask,
    };

    const [response] = await client.updateVersion(request);

    console.log(`Updated flow version: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    console.error(
      `error: failed to update version (project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, version=${versionId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateVersion };
// [END dialogflow_v3_versions_version_update]