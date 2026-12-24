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

// [START tpu_v2_tpu_stop_node]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2;

const client = new TpuClient();

/**
 * Stops a running Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone) where the TPU node resides, such as us-central1-a.
 * @param {string} nodeId - The user-assigned identifier of the TPU node to stop.
 */
async function stopNode(projectId, locationId, nodeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;

    const [operation] = await client.stopNode({name});
    const [response] = await operation.promise();

    console.log(`Stopped TPU node: ${response.name}`);
    console.log(`Node state: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to stop TPU node (projectId=${projectId}, locationId=${locationId}, nodeId=${nodeId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { stopNode };
// [END tpu_v2_tpu_stop_node]