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

// [START dialogflow_v3_versions_version_delete]

const {VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes the specified version of a flow.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX resources are located (for example, 'us-central1').
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the Dialogflow CX flow.
 * @param {string} versionId - The server-generated ID of the version to delete.
 */
async function deleteVersion(projectId, locationId, agentId, flowId, versionId) {
  try {
    const client = new VersionsClient({
      apiEndpoint: `${locationId}-dialogflow.googleapis.com`,
    });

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

// [END dialogflow_v3_versions_version_delete]

module.exports = { deleteVersion };