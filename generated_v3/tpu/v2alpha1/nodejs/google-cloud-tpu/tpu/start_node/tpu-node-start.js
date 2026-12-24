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

// [START tpu_v2alpha1_tpu_start_node]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2alpha1;
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Starts a stopped TPU node and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone) where the TPU node is located.
 * @param {string} nodeId - The identifier of the TPU node to start.
 */
async function startNode(projectId, locationId, nodeId) {
  try {
    const name = client.nodePath(projectId, locationId, nodeId);
    const [operation] = await client.startNode({name});
    const [response] = await operation.promise();

    console.log(`Started TPU node: ${response.name}`);
    console.log(`Node state: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: TPU node not found (project=${projectId}, location=${locationId}, node=${nodeId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: TPU node is not in a valid state to start (project=${projectId}, location=${locationId}, node=${nodeId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to start TPU node (project=${projectId}, location=${locationId}, node=${nodeId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { startNode };
// [END tpu_v2alpha1_tpu_start_node]