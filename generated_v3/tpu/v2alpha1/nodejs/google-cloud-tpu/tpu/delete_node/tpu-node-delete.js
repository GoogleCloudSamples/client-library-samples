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

// [START tpu_v2alpha1_tpu_node_delete]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2alpha1;

const client = new TpuClient();

/**
 * Deletes a TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone where the TPU node resides.
 * @param {string} nodeId - The ID of the TPU node to delete.
 */
async function deleteNode(projectId, locationId, nodeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;

    const [operation] = await client.deleteNode({name});
    await operation.promise();

    console.log(`Deleted TPU node: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete TPU node ${nodeId} in project ${projectId}, location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteNode };
// [END tpu_v2alpha1_tpu_node_delete]