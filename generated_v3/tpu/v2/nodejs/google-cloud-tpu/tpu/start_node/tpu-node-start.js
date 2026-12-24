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

// [START tpu_v2_tpu_start_node]
'use strict';

const {TpuClient} = require('@google-cloud/tpu').v2;
const {status} = require('@grpc/grpc-js');

const client = new TpuClient();

/**
 * Starts an existing stopped Cloud TPU node.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone or location where the TPU node resides (for example, us-central1-a).
 * @param {string} nodeId - The ID of the TPU node to start.
 */
async function startNode(projectId, locationId, nodeId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/nodes/${nodeId}`;

    const request = {
      name,
    };

    // StartNode is a long-running operation; await completion of the operation.
    const [operation] = await client.startNode(request);
    const [response] = await operation.promise();

    const createTime = response.createTime
      ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`TPU node started: ${response.name}`);
    console.log(`Resource ID: ${response.id}`);
    console.log(`Creation Date: ${createTime}`);
    console.log(`Accelerator Type: ${response.acceleratorType}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: TPU node not found (project_id=${projectId}, location=${locationId}, node_id=${nodeId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: TPU node cannot be started from its current state (project_id=${projectId}, location=${locationId}, node_id=${nodeId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while starting TPU node (project_id=${projectId}, location=${locationId}, node_id=${nodeId}): ${err.message}`);
    } else {
      console.error(`error: Failed to start TPU node (project_id=${projectId}, location=${locationId}, node_id=${nodeId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { startNode };
// [END tpu_v2_tpu_start_node]