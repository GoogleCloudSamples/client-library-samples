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

// [START dialogflow_v3beta1_versions_load_version]
'use strict';

const {VersionsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Load a Dialogflow CX flow version into the draft flow.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Dialogflow CX resources.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent.
 * @param {string} flowId - The server-generated ID of the Flow within the Dialogflow CX Agent.
 * @param {string} versionId - The server-generated ID of the Version to load into the draft flow.
 */
async function loadVersion(projectId, locationId, agentId, flowId, versionId) {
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

    // LoadVersion starts a long-running operation
    const [operation] = await client.loadVersion(request);
    await operation.promise();

    console.log(`Loaded version: ${name}`);
  } catch (err) {
    console.error(
      `error: loadVersion failed (project=${projectId}, location=${locationId}, agent=${agentId}, flow=${flowId}, version=${versionId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { loadVersion };
// [END dialogflow_v3beta1_versions_load_version]