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

// [START tpu_v2alpha1_tpu_node_get]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2alpha1;
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Retrieve details for a Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone) where the TPU node is located.
 * @param {string} nodeId - The ID of the TPU node to retrieve.
 */
async function getNode(projectId, locationId, nodeId) {
  try {
    // Construct the fully-qualified TPU node resource name.
    const name = client.nodePath(projectId, locationId, nodeId);

    const [node] = await client.getNode({name});

    console.log(`Retrieved TPU node: ${node.name}`);
    console.log(`Accelerator type: ${node.acceleratorType}`);
    console.log(`State: ${node.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node ${nodeId} not found in ${projectId}/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for TPU node ${nodeId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to get TPU node ${nodeId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getNode };
// [END tpu_v2alpha1_tpu_node_get]