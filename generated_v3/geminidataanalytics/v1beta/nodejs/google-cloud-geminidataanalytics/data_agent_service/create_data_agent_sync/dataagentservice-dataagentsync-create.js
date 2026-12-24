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

// [START geminidataanalytics_v1beta_dataagentservice_dataagentsync_create]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics');
const {status} = require('@grpc/grpc-js');

const client = new DataAgentServiceClient();

/**
 * Creates a data agent synchronously using DataAgentService.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the data agent (for example, 'global' or 'us-central1').
 * @param {string} dataAgentId - The client-assigned ID for the data agent.
 */
async function createDataAgentSync(projectId, locationId, dataAgentId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const dataAgent = {
      displayName: 'Example Data Agent',
      description: 'A data agent configured for analytical queries.',
    };

    const request = {
      parent,
      dataAgentId,
      dataAgent,
    };

    const [response] = await client.createDataAgentSync(request);
    console.log(`Created data agent: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: data agent already exists for projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}: ${err.message}`);
    } else {
      console.error(`error: failed to create data agent for projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createDataAgentSync };
// [END geminidataanalytics_v1beta_dataagentservice_dataagentsync_create]