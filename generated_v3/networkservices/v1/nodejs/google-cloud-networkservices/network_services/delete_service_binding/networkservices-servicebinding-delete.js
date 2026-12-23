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

// [START networkservices_v1_networkservices_servicebinding_delete]
'use strict';

const {NetworkServicesClient} = require('@google-cloud/networkservices');
const {status} = require('@grpc/grpc-js');

const client = new NetworkServicesClient();

/**
 * Use the deleteServiceBinding method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the ServiceBinding is hosted (for example, 'global' or 'us-central1').
 * @param {string} serviceBindingId - The caller-specified identifier of the ServiceBinding resource to delete.
 */
async function deleteServiceBinding(projectId, locationId, serviceBindingId) {
  try {
    const name = client.serviceBindingPath(
      projectId,
      locationId,
      serviceBindingId
    );

    // Start the long-running delete operation
    const [operation] = await client.deleteServiceBinding({name});

    // Wait for the operation to complete
    await operation.promise();

    console.log(`Successfully deleted service binding: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: ServiceBinding not found (projectId=${projectId}, locationId=${locationId}, serviceBindingId=${serviceBindingId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Cannot delete ServiceBinding due to state precondition (projectId=${projectId}, locationId=${locationId}, serviceBindingId=${serviceBindingId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error ${err.code} deleting ServiceBinding (projectId=${projectId}, locationId=${locationId}, serviceBindingId=${serviceBindingId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error deleting ServiceBinding (projectId=${projectId}, locationId=${locationId}, serviceBindingId=${serviceBindingId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteServiceBinding };
// [END networkservices_v1_networkservices_servicebinding_delete]