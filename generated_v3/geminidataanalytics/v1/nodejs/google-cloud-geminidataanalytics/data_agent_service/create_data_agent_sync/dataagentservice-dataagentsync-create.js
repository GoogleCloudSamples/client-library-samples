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

// [START geminidataanalytics_v1_dataagentservice_dataagentsync_create]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics');
const {status} = require('@grpc/grpc-js');

const client = new DataAgentServiceClient();

/**
 * Creates a data agent synchronously in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global' or a supported region) for the data agent.
 * @param {string} dataAgentId - The unique resource identifier for the data agent. Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens.
 */
async function createDataAgentSync(projectId, locationId, dataAgentId) {
  try {
    const dataAgent = {
      displayName: 'Example Data Agent',
      description: 'Synchronously created agent for data analytics workflows.',
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      dataAgentId,
      dataAgent,
    };

    const [response] = await client.createDataAgentSync(request);
    console.log(`Created data agent: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Data agent '${dataAgentId}' already exists in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for data agent '${dataAgentId}' in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for data agent '${dataAgentId}' in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create data agent '${dataAgentId}' in projects/${projectId}/locations/${locationId} (code ${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDataAgentSync };
// [END geminidataanalytics_v1_dataagentservice_dataagentsync_create]