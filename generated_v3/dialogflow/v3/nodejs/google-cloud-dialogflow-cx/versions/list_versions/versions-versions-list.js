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

// [START dialogflow_v3_versions_versions_list]

const {VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Lists versions for a flow in a Dialogflow CX agent.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the agent is located.
 * @param {string} agentId - The unique identifier of the Dialogflow CX agent.
 * @param {string} flowId - The unique identifier of the Dialogflow CX flow.
 */
async function listVersions(projectId, locationId, agentId, flowId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;

    const client = new VersionsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const [versions] = await client.listVersions({parent});
    for (const version of versions) {
      console.log(`Version: ${version.name} (${version.displayName})`);
    }
    console.log(`Listed ${versions.length} version(s).`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListVersions request failed for flow ${flowId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_versions_versions_list]

module.exports = { listVersions };