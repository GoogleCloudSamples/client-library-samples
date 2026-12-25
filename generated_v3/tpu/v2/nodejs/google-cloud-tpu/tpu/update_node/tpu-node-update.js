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

// [START tpu_v2_tpu_node_update]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2;

const client = new TpuClient();

/**
 * Updates the description of an existing Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone or region, such as 'us-central1-a') where the TPU node is located.
 * @param {string} nodeId - The ID of the TPU node to update. This is the identifier chosen when the TPU node was created.
 */
async function updateNode(projectId, locationId, nodeId) {
  try {
    const updateMask = {
      paths: ['description'],
    };
    const node = {
      name: `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`,
      description: 'Updated TPU node description',
    };

    const [operation] = await client.updateNode({
      updateMask,
      node,
    });
    const [response] = await operation.promise();

    console.log(`Updated TPU node: ${response.name}`);
    console.log(`Description: ${response.description}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(`error: failed to update TPU node ${nodeId} in ${projectId}/${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { updateNode };
// [END tpu_v2_tpu_node_update]