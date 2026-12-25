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

// [START memorystore_v1beta_memorystore_instance_delete]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new MemorystoreClient();

/**
 * Deletes a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the existing Memorystore instance to delete (for example, 'example-instance'). Caller-chosen during creation.
 */
async function deleteInstance(projectId, locationId, instanceId) {
  try {
    const name = client.instancePath(projectId, locationId, instanceId);

    // Initiates the long-running operation to delete the target Memorystore instance
    const [operation] = await client.deleteInstance({name});
    console.log(`Waiting for operation to complete: ${operation.name}`);

    // Wait for the long-running operation to finish
    await operation.promise();
    console.log(`Deleted instance: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Memorystore instance not found (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Deletion precondition failed (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete Memorystore instance (project=${projectId}, location=${locationId}, instance=${instanceId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteInstance };
// [END memorystore_v1beta_memorystore_instance_delete]