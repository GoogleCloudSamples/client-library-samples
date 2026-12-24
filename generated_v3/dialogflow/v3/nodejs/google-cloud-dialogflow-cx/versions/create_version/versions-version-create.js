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

// [START dialogflow_v3_versions_version_create]
'use strict';

const {VersionsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a version for a specified Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
 * @param {string} agentId - The ID of the Dialogflow CX agent (for example, 'example-agent-id').
 * @param {string} flowId - The ID of the flow (for example, '00000000-0000-0000-0000-000000000000' or 'example-flow-id').
 */
async function createVersion(projectId, locationId, agentId, flowId) {
  const client = new VersionsClient({
    apiEndpoint:
      locationId === 'global'
        ? 'dialogflow.googleapis.com'
        : `${locationId}-dialogflow.googleapis.com`,
    fallback: true,
  });

  try {
    // Construct the parent flow resource name and the version payload.
    const parent = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}`;
    const version = {
      displayName: 'example-version-1',
      description: 'Example version snapshot',
    };

    // CreateVersion initiates a long-running operation to create a flow version.
    const [operation] = await client.createVersion({
      parent,
      version,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Created version: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: Version already exists for project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Parent resource not found for project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to create version for project=${projectId} location=${locationId} agent=${agentId} flow=${flowId}: ${err.message}`
      );
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { createVersion };
// [END dialogflow_v3_versions_version_create]