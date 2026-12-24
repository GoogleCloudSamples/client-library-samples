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

// [START networkservices_v1_networkservices_gateway_update]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the updateGateway method
 *
 * @param {string} projectId - The Google Cloud project ID where the Gateway resides.
 * @param {string} locationId - The location of the Gateway, such as 'global' or a supported Google Cloud region (e.g., 'us-central1').
 * @param {string} gatewayId - The caller-specified identifier of the existing Gateway to update.
 */
async function updateGateway(projectId, locationId, gatewayId) {
  try {
    const gateway = {
      name: `projects/${projectId}/locations/${locationId}/gateways/${gatewayId}`,
      ports: [80],
      description: 'Updated Gateway description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const request = {
      gateway,
      updateMask,
    };

    // Initiate long-running operation to update the gateway and await completion
    const [operation] = await client.updateGateway(request);
    const [response] = await operation.promise();

    console.log(`Updated Gateway: ${response.name}`);
    console.log(`Description: ${response.description}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Gateway resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Update precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to update gateway: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateGateway };
// [END networkservices_v1_networkservices_gateway_update]