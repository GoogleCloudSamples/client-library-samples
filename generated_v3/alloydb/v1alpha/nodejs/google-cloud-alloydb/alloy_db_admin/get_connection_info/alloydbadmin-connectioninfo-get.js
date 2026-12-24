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

// [START alloydb_v1alpha_alloydbadmin_connectioninfo_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Retrieves connection information for an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen identifier of the existing AlloyDB cluster (for example, 'example-cluster').
 * @param {string} instanceId - The caller-chosen identifier of the existing AlloyDB instance (for example, 'example-instance').
 */
async function getConnectionInfo(projectId, locationId, clusterId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;
    const request = {
      parent,
    };

    const [response] = await client.getConnectionInfo(request);

    console.log(`IP Address: ${response.ipAddress}`);
    console.log(`Instance UID: ${response.instanceUid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to get connection info (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, instanceId=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getConnectionInfo };
// [END alloydb_v1alpha_alloydbadmin_connectioninfo_get]