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

// [START networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_delete]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Deletes a gateway advertised route.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the gateway spoke.
 * @param {string} spokeId - The ID of the gateway spoke.
 * @param {string} gatewayAdvertisedRouteId - The ID of the gateway advertised route to delete.
 */
async function deleteGatewayAdvertisedRoute(projectId, locationId, spokeId, gatewayAdvertisedRouteId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/spokes/${spokeId}/gatewayAdvertisedRoutes/${gatewayAdvertisedRouteId}`;
    const [operation] = await client.deleteGatewayAdvertisedRoute({name});

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();
    console.log(`Successfully deleted gateway advertised route: ${name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: gateway advertised route not found (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}, gatewayAdvertisedRouteId=${gatewayAdvertisedRouteId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting gateway advertised route (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}, gatewayAdvertisedRouteId=${gatewayAdvertisedRouteId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete gateway advertised route (projectId=${projectId}, locationId=${locationId}, spokeId=${spokeId}, gatewayAdvertisedRouteId=${gatewayAdvertisedRouteId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteGatewayAdvertisedRoute };
// [END networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_delete]