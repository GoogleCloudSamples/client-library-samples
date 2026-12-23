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

// [START tpu_v2alpha1_tpu_queuedresource_delete]
'use strict';

const {v2alpha1} = require('@google-cloud/tpu');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a QueuedResource using the Cloud TPU API.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (zone or region) of the queued resource.
 * @param {string} queuedResourceId - The user-assigned or existing ID of the queued resource.
 */
async function deleteQueuedResource(projectId, locationId, queuedResourceId) {
  try {
    const client = new v2alpha1.TpuClient();

    const name = client.queuedResourcePath
      ? client.queuedResourcePath(projectId, locationId, queuedResourceId)
      : `projects/${projectId}/locations/${locationId}/queuedResources/${queuedResourceId}`;

    const request = {
      name,
      force: true,
    };

    // DeleteQueuedResource initiates a long-running operation.
    const [operation] = await client.deleteQueuedResource(request);
    console.log(`Operation initiated: ${operation.name}`);

    // Wait for the long-running operation to complete.
    await operation.promise();
    console.log(`Successfully deleted queued resource: ${name}`);
  } catch (err) {
    if (err.code && Object.values(status).includes(err.code)) {
      console.error(`API Error (${err.code}): ${err.details || err.message}`);
      throw err;
    }
    throw err;
  }
}

module.exports = { deleteQueuedResource };
// [END tpu_v2alpha1_tpu_queuedresource_delete]