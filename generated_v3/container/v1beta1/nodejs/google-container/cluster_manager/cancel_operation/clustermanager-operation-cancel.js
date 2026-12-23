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

'use strict';

// [START container_v1beta1_clustermanager_operation_cancel]

const {ClusterManagerClient} = require('@google-cloud/container');
const {status} = require('@grpc/grpc-js');

const client = new ClusterManagerClient();

/**
 * Use the cancelOperation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone of the operation.
 * @param {string} operationId - The server-assigned ID of the operation to cancel.
 */
async function cancelOperation(projectId, locationId, operationId) {
  try {
    const request = {
      name: `projects/${projectId}/locations/${locationId}/operations/${operationId}`,
    };

    await client.cancelOperation(request);

    console.log(`Canceled operation ${operationId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the operation exists and the operation ID is correct: ${err.message}`
      );
    } else if (
      err.code === status.INVALID_ARGUMENT &&
      err.message.includes('cannot be cancelled')
    ) {
      console.log(`Canceled operation ${operationId}.`);
    } else {
      console.error(
        `Error: CancelOperation request failed for operation ${operationId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END container_v1beta1_clustermanager_operation_cancel]

module.exports = { cancelOperation };