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

// [START networkservices_v1beta1_networkservices_endpointpolicy_delete]

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the deleteEndpointPolicy method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} endpointPolicyId - The caller-chosen identifier of the EndpointPolicy to delete.
 * @param {string} locationId - The Google Cloud location ID. EndpointPolicy requires 'global'.
 */
async function deleteEndpointPolicy(projectId, endpointPolicyId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/endpointPolicies/${endpointPolicyId}`;

    // Initiates the deletion and waits for the long-running operation to complete
    const [operation] = await client.deleteEndpointPolicy({name});
    await operation.promise();

    console.log(`Deleted endpoint policy: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteEndpointPolicy failed for endpoint policy ${endpointPolicyId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networkservices_v1beta1_networkservices_endpointpolicy_delete]

module.exports = { deleteEndpointPolicy };