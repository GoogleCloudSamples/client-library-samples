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

// [START networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]
'use strict';

const {PolicyBasedRoutingServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new PolicyBasedRoutingServiceClient();

/**
 * Use the getPolicyBasedRoute method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} policyBasedRouteId - The client-assigned identifier of the policy-based route to retrieve.
 */
async function getPolicyBasedRoute(projectId, policyBasedRouteId) {
  try {
    const name = `projects/${projectId}/locations/global/policyBasedRoutes/${policyBasedRouteId}`;
    const request = {
      name,
    };

    const [response] = await client.getPolicyBasedRoute(request);
    console.log(`Retrieved policy-based route: ${response.name}`);
    console.log(`Network: ${response.network}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: policy-based route not found (projectId=${projectId}, policyBasedRouteId=${policyBasedRouteId}): ${err.message}`);
    } else {
      console.error(`error: failed to retrieve policy-based route (projectId=${projectId}, policyBasedRouteId=${policyBasedRouteId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getPolicyBasedRoute };
// [END networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]