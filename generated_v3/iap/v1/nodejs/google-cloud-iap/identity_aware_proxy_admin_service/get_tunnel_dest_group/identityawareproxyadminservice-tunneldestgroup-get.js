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

// [START iap_v1_identityawareproxyadminservice_tunneldestgroup_get]

const {IdentityAwareProxyAdminServiceClient} = require('@google-cloud/iap');
const {status} = require('@grpc/grpc-js');

const client = new IdentityAwareProxyAdminServiceClient();

/**
 * Use the getTunnelDestGroup method
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} destGroupId - The identifier of the tunnel destination group.
 */
async function getTunnelDestGroup(locationId, projectId, destGroupId) {
  try {
    const name = `projects/${projectId}/iap_tunnel/locations/${locationId}/destGroups/${destGroupId}`;
    const [response] = await client.getTunnelDestGroup({name});

    console.log(`Retrieved tunnel destination group: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetTunnelDestGroup request failed for destination group ${destGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END iap_v1_identityawareproxyadminservice_tunneldestgroup_get]

module.exports = { getTunnelDestGroup };