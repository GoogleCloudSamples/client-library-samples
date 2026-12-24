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

// [START networkconnectivity_v1_hubservice_spokes_list]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Use the listSpokes method to retrieve Network Connectivity Center spokes.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location (for example, 'us-central1', 'global', or '-' to list across all locations).
 */
async function listSpokes(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [spokes] = await client.listSpokes(request);
    for (const spoke of spokes) {
      console.log(`Spoke name: ${spoke.name}`);
      console.log(`Hub: ${spoke.hub}`);
      console.log(`State: ${spoke.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to list spokes for projectId=${projectId} locationId=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listSpokes };
// [END networkconnectivity_v1_hubservice_spokes_list]