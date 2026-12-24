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

// [START networkconnectivity_v1_hubservice_spoke_create]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Creates a spoke in Network Connectivity Center.
 *
 * @param {string} spokeId - The caller-chosen unique identifier for the spoke.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID for the spoke (for example, 'global' for VPC spokes).
 * @param {string} hubId - The ID of the Network Connectivity Center hub to attach the spoke to.
 * @param {string} networkId - The ID of the VPC network to associate with the spoke.
 */
async function createSpoke(spokeId, projectId, locationId, hubId, networkId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const spoke = {
      hub: `projects/${projectId}/locations/global/hubs/${hubId}`,
      linkedVpcNetwork: {
        uri: `projects/${projectId}/global/networks/${networkId}`,
      },
    };

    const [operation] = await client.createSpoke({
      parent,
      spokeId,
      spoke,
    });

    const [response] = await operation.promise();
    console.log(`Created spoke: ${response.name}`);
    console.log(`Hub: ${response.hub}`);
    console.log(`State: ${response.state}`);
    console.log(`Unique ID: ${response.uniqueId}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: spoke already exists (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: parent or linked resource not found (project=${projectId}, location=${locationId}, hub=${hubId}, network=${networkId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied while creating spoke (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    } else {
      console.error(`error: Google API error [${err.code}] while creating spoke (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSpoke };
// [END networkconnectivity_v1_hubservice_spoke_create]