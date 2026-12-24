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

// [START networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_get]
'use strict';

const {v1beta} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.HubServiceClient();

/**
 * Retrieves details of a Network Connectivity Center gateway advertised route.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud location where the gateway spoke resides.
 * @param {string} spokeId The identifier of the gateway spoke.
 * @param {string} gatewayAdvertisedRouteId The identifier of the gateway advertised route.
 */
async function getGatewayAdvertisedRoute(projectId, locationId, spokeId, gatewayAdvertisedRouteId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/spokes/${spokeId}/gatewayAdvertisedRoutes/${gatewayAdvertisedRouteId}`;

    const [route] = await client.getGatewayAdvertisedRoute({name});

    const createTime =
      route.createTime && route.createTime.seconds !== undefined
        ? new Date(Number(route.createTime.seconds) * 1000).toISOString()
        : 'N/A';
    console.log(`Resource ID: ${route.name}`);
    console.log(`Creation Date: ${createTime}`);
    console.log(`IP Range: ${route.ipRange}`);
    console.log(`State: ${route.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: gateway advertised route not found (project=${projectId}, location=${locationId}, spoke=${spokeId}, route=${gatewayAdvertisedRouteId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied retrieving gateway advertised route (project=${projectId}, location=${locationId}, spoke=${spokeId}, route=${gatewayAdvertisedRouteId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve gateway advertised route (project=${projectId}, location=${locationId}, spoke=${spokeId}, route=${gatewayAdvertisedRouteId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getGatewayAdvertisedRoute};
// [END networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_get]