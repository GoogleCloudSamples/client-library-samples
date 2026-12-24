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

// [START tpu_v2_tpu_node_delete]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2;
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Deletes a Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone or region where the TPU node is located.
 * @param {string} nodeId - The identifier of the TPU node to delete.
 */
async function deleteNode(projectId, locationId, nodeId) {
  const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;
  try {
    // Initiates the long-running operation to delete the TPU node
    const [operation] = await client.deleteNode({name});
    console.log(`Waiting for operation ${operation.name} to complete...`);

    // Waits for the delete operation to finish
    await operation.promise();
    console.log(`Deleted TPU node: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node ${nodeId} not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed when deleting TPU node ${nodeId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied when deleting TPU node ${nodeId} in project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to delete TPU node ${nodeId} in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteNode };
// [END tpu_v2_tpu_node_delete]