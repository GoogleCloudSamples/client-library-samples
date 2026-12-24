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

// [START ces_v1beta_agentservice_example_update]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Updates the description of an existing CES example.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us').
 * @param {string} appId - The ID of the CES App containing the example.
 * @param {string} exampleId - The ID of the Example to update.
 */
async function updateExample(projectId, locationId, appId, exampleId) {
  try {
    const example = {
      name: `projects/${projectId}/locations/${locationId}/apps/${appId}/examples/${exampleId}`,
      description: 'Updated description for the example conversation.',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      example,
      updateMask,
    };

    const [response] = await client.updateExample(request);
    console.log(`Updated example: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Example resource not found (project=${projectId}, location=${locationId}, app=${appId}, example=${exampleId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid request argument (project=${projectId}, location=${locationId}, app=${appId}, example=${exampleId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update example (project=${projectId}, location=${locationId}, app=${appId}, example=${exampleId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateExample };
// [END ces_v1beta_agentservice_example_update]