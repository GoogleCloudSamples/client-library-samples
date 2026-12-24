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

// [START tpu_v2_tpu_queuedresource_delete]
'use strict';

const {v2} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

const client = new v2.TpuClient();

/**
 * Deletes a Cloud TPU queued resource.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Cloud TPU location (zone or region), for example 'us-central1-a'.
 * @param {string} queuedResourceId - The identifier of the queued resource.
 */
async function deleteQueuedResource(projectId, locationId, queuedResourceId) {
  const name = `projects/${projectId}/locations/${locationId}/queuedResources/${queuedResourceId}`;
  try {
    // Initiates the long-running operation to delete the queued resource
    const [operation] = await client.deleteQueuedResource({name});
    console.log(`Waiting for deletion of queued resource: ${name}`);

    // Wait for the long-running operation to complete
    await operation.promise();
    console.log(`Queued resource deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Queued resource not found (${name}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Resource cannot be deleted in current state (${name}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) for ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteQueuedResource };
// [END tpu_v2_tpu_queuedresource_delete]