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

// [START networkconnectivity_v1beta_policybasedroutingservice_policybasedroute_get]

const {PolicyBasedRoutingServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new PolicyBasedRoutingServiceClient();

/**
 * Retrieves a policy-based route from Google Cloud.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} policyBasedRouteId - The client-assigned identifier of the policy-based route.
 */
async function getPolicyBasedRoute(projectId, policyBasedRouteId) {
  try {
    const name = `projects/${projectId}/locations/global/policyBasedRoutes/${policyBasedRouteId}`;
    const [policyBasedRoute] = await client.getPolicyBasedRoute({name});

    console.log(`Retrieved policy-based route: ${policyBasedRoute.name}`);
    console.log(`Network: ${policyBasedRoute.network}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetPolicyBasedRoute request failed for policy-based route ${policyBasedRouteId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkconnectivity_v1beta_policybasedroutingservice_policybasedroute_get]

module.exports = { getPolicyBasedRoute };