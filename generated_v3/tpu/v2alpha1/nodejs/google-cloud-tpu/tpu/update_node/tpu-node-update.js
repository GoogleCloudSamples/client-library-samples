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

// [START tpu_v2alpha1_tpu_node_update]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2alpha1;
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Updates an existing Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone/location for the TPU node (for example, 'us-central1-a').
 * @param {string} nodeId - The identifier of the TPU node to update.
 */
async function updateNode(projectId, locationId, nodeId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const node = {
      name: `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`,
      description: 'Updated node description',
    };

    const [operation] = await client.updateNode({
      updateMask,
      node,
    });

    // Wait for the long-running operation to complete.
    const [response] = await operation.promise();

    console.log(`Updated TPU node: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node ${nodeId} not found in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed updating TPU node ${nodeId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument updating TPU node ${nodeId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to update TPU node ${nodeId} in projects/${projectId}/locations/${locationId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { updateNode };
// [END tpu_v2alpha1_tpu_node_update]