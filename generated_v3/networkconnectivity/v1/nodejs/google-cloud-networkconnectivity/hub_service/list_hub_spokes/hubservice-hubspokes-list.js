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

// [START networkconnectivity_v1_hubservice_hubspokes_list]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Lists spokes associated with a Network Connectivity Center hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} hubId - The ID of the Network Connectivity Center hub.
 */
async function listHubSpokes(projectId, hubId) {
  try {
    const name = `projects/${projectId}/locations/global/hubs/${hubId}`;
    const request = {
      name,
    };

    const [spokes] = await client.listHubSpokes(request);

    for (const spoke of spokes) {
      console.log(`Spoke: ${spoke.name}`);
      console.log(`State: ${spoke.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project ${projectId}, hub ${hubId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project ${projectId}, hub ${hubId}: ${err.message}`);
    } else {
      console.error(`error: listHubSpokes failed for project ${projectId}, hub ${hubId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listHubSpokes };
// [END networkconnectivity_v1_hubservice_hubspokes_list]