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

// [START networkconnectivity_v1alpha1_hubservice_spoke_create]
'use strict';

const {v1alpha1} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha1.HubServiceClient();

/**
 * Creates a spoke in the specified location and attaches it to a hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location or region for the spoke (for example, 'us-central1' or 'global').
 * @param {string} spokeId - The unique identifier of the spoke to create.
 * @param {string} hubId - The identifier of the existing Hub to attach this spoke to.
 * @param {string} [vpnTunnelId='example-vpn-tunnel'] - The identifier of the VPN tunnel to link to the spoke.
 */
async function createSpoke(
  projectId,
  locationId,
  spokeId,
  hubId,
  vpnTunnelId = 'example-vpn-tunnel'
) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const spoke = {
      hub: `projects/${projectId}/locations/global/hubs/${hubId}`,
      linkedVpnTunnels: [
        `projects/${projectId}/regions/${locationId}/vpnTunnels/${vpnTunnelId}`,
      ],
    };

    const request = {
      parent,
      spokeId,
      spoke,
    };

    // Initiates the creation of the spoke and waits for the long-running operation to complete
    const [operation] = await client.createSpoke(request);
    const [response] = await operation.promise();

    console.log(`Created spoke: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: spoke ${spokeId} in ${projectId}/${locationId} already exists:`, err.message);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for spoke ${spokeId} in ${projectId}/${locationId}:`, err.message);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for spoke ${spokeId} in ${projectId}/${locationId}:`, err.message);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for spoke ${spokeId} in ${projectId}/${locationId}:`, err.message);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) for spoke ${spokeId} in ${projectId}/${locationId}:`, err.message);
    } else {
      console.error(`error: unexpected failure for spoke ${spokeId} in ${projectId}/${locationId}:`, err);
    }
    throw err;
  }
}

module.exports = { createSpoke };
// [END networkconnectivity_v1alpha1_hubservice_spoke_create]