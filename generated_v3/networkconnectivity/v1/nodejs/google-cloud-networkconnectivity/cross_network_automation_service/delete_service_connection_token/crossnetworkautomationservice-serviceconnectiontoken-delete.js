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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectiontoken_delete]

const {CrossNetworkAutomationServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new CrossNetworkAutomationServiceClient();

/**
 * Use the deleteServiceConnectionToken method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the service connection token.
 * @param {string} serviceConnectionTokenId - The identifier of the service connection token to delete.
 */
async function deleteServiceConnectionToken(projectId, locationId, serviceConnectionTokenId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/serviceConnectionTokens/${serviceConnectionTokenId}`;
    const [operation] = await client.deleteServiceConnectionToken({name});
    await operation.promise();
    console.log(`Deleted service connection token: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: Failed to delete service connection token ${serviceConnectionTokenId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectiontoken_delete]

module.exports = { deleteServiceConnectionToken };