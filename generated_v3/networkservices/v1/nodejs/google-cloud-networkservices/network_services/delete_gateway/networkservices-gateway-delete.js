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

// [START networkservices_v1_networkservices_gateway_delete]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the deleteGateway method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the gateway is located.
 * @param {string} gatewayId - The ID of the gateway to delete.
 */
async function deleteGateway(projectId, locationId, gatewayId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/gateways/${gatewayId}`;
    const [operation] = await client.deleteGateway({name});
    await operation.promise();

    console.log(`Deleted gateway: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteGateway request failed for gateway ${gatewayId} in location ${locationId} and project ${projectId}: ${err.message}`
    );
  }
}

// [END networkservices_v1_networkservices_gateway_delete]

module.exports = { deleteGateway };