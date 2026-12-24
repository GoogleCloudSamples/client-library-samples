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

// [START dialogflow_v3beta1_versions_version_delete]

const {VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a version of a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the Dialogflow CX agent is located.
 * @param {string} agentId - The server-generated ID of the Dialogflow CX Agent. Read this identifier from an existing Agent.
 * @param {string} flowId - The server-generated ID of the Flow within the Dialogflow CX Agent. Read this identifier from an existing Flow.
 * @param {string} versionId - The server-generated numeric ID of the Version to delete. Read this identifier from an existing Version. Do not use version aliases or draft version '0'.
 */
async function deleteVersion(projectId, locationId, agentId, flowId, versionId) {
  try {
    const clientOptions = {};
    if (locationId && locationId !== 'global') {
      clientOptions.apiEndpoint = `${locationId}-dialogflow.googleapis.com`;
    }
    const client = new VersionsClient(clientOptions);

    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/versions/${versionId}`;
    const request = {
      name,
    };

    await client.deleteVersion(request);
    console.log(`Deleted version: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteVersion request failed for version ${versionId} in flow ${flowId}, agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3beta1_versions_version_delete]

module.exports = { deleteVersion };