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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionmaps_list]

const {CrossNetworkAutomationServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new CrossNetworkAutomationServiceClient();

/**
 * Lists service connection maps in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region ID.
 */
async function listServiceConnectionMaps(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [serviceConnectionMaps] = await client.listServiceConnectionMaps(request);
    if (serviceConnectionMaps.length === 0) {
      console.log('No service connection maps found.');
      return;
    }
    for (const serviceConnectionMap of serviceConnectionMaps) {
      console.log(`Service connection map: ${serviceConnectionMap.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the location exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListServiceConnectionMaps request failed for location ${locationId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionmaps_list]

module.exports = { listServiceConnectionMaps };