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

// [START networkconnectivity_v1_policybasedroutingservice_policybasedroutes_list]
'use strict';

const {PolicyBasedRoutingServiceClient} = require('@google-cloud/network-connectivity');
const {status} = require('@grpc/grpc-js');

const client = new PolicyBasedRoutingServiceClient();

/**
 * Lists policy-based routes configured in a specific project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listPolicyBasedRoutes(projectId) {
  try {
    const parent = `projects/${projectId}/locations/global`;

    const request = {
      parent,
    };

    const [routes] = await client.listPolicyBasedRoutes(request);

    for (const route of routes) {
      console.log(`Route name: ${route.name}`);
      console.log(`Network: ${route.network}`);
      console.log(`Priority: ${route.priority}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource location not found in project ${projectId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied while accessing routes in project ${projectId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument provided for project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: API execution failed for project ${projectId} with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listPolicyBasedRoutes };
// [END networkconnectivity_v1_policybasedroutingservice_policybasedroutes_list]