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

// [START tpu_v2_tpu_queuedresource_create]
'use strict';

const {v2} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

const client = new v2.TpuClient();

/**
 * Creates a queued Cloud TPU resource.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Cloud TPU zone or location (for example, 'us-central1-a').
 * @param {string} queuedResourceId - Caller-chosen identifier for the queued resource.
 */
async function createQueuedResource(projectId, locationId, queuedResourceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const node = {
      runtimeVersion: 'v2-alpha-tpuv5-lite',
      acceleratorType: 'v5litepod-1',
    };

    const nodeSpec = [
      {
        parent,
        nodeId: queuedResourceId,
        node,
      },
    ];

    const queuedResource = {
      tpu: {
        nodeSpec,
      },
    };

    const request = {
      parent,
      queuedResourceId,
      queuedResource,
    };

    const [operation] = await client.createQueuedResource(request);
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    console.log(`Creation Date: ${response.createTime?.seconds || 'N/A'}`);
    console.log(`State: ${response.state?.state || response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Queued resource already exists (projectId=${projectId}, locationId=${locationId}, queuedResourceId=${queuedResourceId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, queuedResourceId=${queuedResourceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, queuedResourceId=${queuedResourceId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, queuedResourceId=${queuedResourceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createQueuedResource };
// [END tpu_v2_tpu_queuedresource_create]