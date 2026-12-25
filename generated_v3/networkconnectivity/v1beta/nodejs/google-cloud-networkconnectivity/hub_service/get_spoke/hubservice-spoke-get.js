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

// [START networkconnectivity_v1beta_hubservice_spoke_get]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Gets details of a Network Connectivity Center spoke.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location or region of the spoke (for example, 'global' or 'us-central1').
 * @param {string} spokeId - The identifier of the Network Connectivity Center spoke.
 */
async function getSpoke(projectId, locationId, spokeId) {
  try {
    const name = client.spokePath(projectId, locationId, spokeId);
    const request = {
      name,
    };

    const [spoke] = await client.getSpoke(request);

    console.log(`Spoke name: ${spoke.name}`);
    console.log(`Hub: ${spoke.hub}`);
    console.log(`State: ${spoke.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: spoke not found (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}): ${err.message}`);
    } else {
      console.error(`error: failed to get spoke (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getSpoke };
// [END networkconnectivity_v1beta_hubservice_spoke_get]