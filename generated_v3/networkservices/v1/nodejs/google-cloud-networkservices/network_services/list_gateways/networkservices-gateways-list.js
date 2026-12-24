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

// [START networkservices_v1_networkservices_gateways_list]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Lists Network Services gateways in a specific Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 */
async function listGateways(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [gateways] = await client.listGateways({
      parent,
    });

    console.log(`Retrieved gateways for ${parent}:`);
    for (const gateway of gateways) {
      console.log(`- Name: ${gateway.name}`);
      console.log(`  Type: ${gateway.type}`);
      console.log(`  Ports: ${gateway.ports ? gateway.ports.join(', ') : 'none'}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Specified location or project not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while accessing gateways: ${err.message}`);
    } else {
      console.error(`API operation failed with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listGateways };
// [END networkservices_v1_networkservices_gateways_list]