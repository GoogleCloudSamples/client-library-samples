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

// [START container_v1_clustermanager_operation_cancel]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container');

const client = new ClusterManagerClient();

/**
 * Cancels an ongoing cluster operation in Google Kubernetes Engine.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud zone or region of the operation (for example, 'us-central1-a' or 'us-central1').
 * @param {string} operationId - The server-assigned operation ID to cancel.
 */
async function cancelOperation(projectId, locationId, operationId) {
  const name = `projects/${projectId}/locations/${locationId}/operations/${operationId}`;

  try {
    const request = {
      name,
    };

    await client.cancelOperation(request);
    console.log(`Canceled operation: ${name}`);
  } catch (err) {
    console.error(`error: failed to cancel operation ${name}: ${err.message}`);
    throw err;
  }
}

module.exports = { cancelOperation };
// [END container_v1_clustermanager_operation_cancel]