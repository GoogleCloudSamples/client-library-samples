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

// [START networkconnectivity_v1beta_hubservice_gatewayadvertisedroutes_list]
'use strict';

const {HubServiceClient} = require('@google-cloud/network-connectivity').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new HubServiceClient();

/**
 * Lists gateway advertised routes for a Network Connectivity Center spoke.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the spoke (for example, 'us-central1').
 * @param {string} spokeId - The identifier of the Network Connectivity Center spoke.
 */
async function listGatewayAdvertisedRoutes(projectId, locationId, spokeId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/spokes/${spokeId}`;
    const request = {
      parent,
    };

    const [routes] = await client.listGatewayAdvertisedRoutes(request);
    for (const route of routes) {
      console.log(`Route Name: ${route.name}`);
      if (route.createTime && route.createTime.seconds) {
        console.log(`Creation Date: ${new Date(Number(route.createTime.seconds) * 1000).toISOString()}`);
      }
      if (route.ipRange) {
        console.log(`IP Range: ${route.ipRange}`);
      }
      if (route.priority !== undefined && route.priority !== null) {
        console.log(`Priority: ${route.priority}`);
      }
      if (route.state) {
        console.log(`State: ${route.state}`);
      }
    }
    console.log(`Total gateway advertised routes: ${routes.length}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Spoke not found (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list gateway advertised routes (project=${projectId}, location=${locationId}, spoke=${spokeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listGatewayAdvertisedRoutes };
// [END networkconnectivity_v1beta_hubservice_gatewayadvertisedroutes_list]