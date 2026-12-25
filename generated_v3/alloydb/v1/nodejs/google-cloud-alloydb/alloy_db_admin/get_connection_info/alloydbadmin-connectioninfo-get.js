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

// [START alloydb_v1_alloydbadmin_connectioninfo_get]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the getConnectionInfo method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance are located (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen identifier of the AlloyDB cluster (for example, 'example-cluster').
 * @param {string} instanceId - The caller-chosen identifier of the AlloyDB instance (for example, 'example-instance').
 */
async function getConnectionInfo(projectId, locationId, clusterId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`;
    const request = {
      parent,
    };

    const [response] = await client.getConnectionInfo(request);

    console.log(`Connection IP address: ${response.ipAddress}`);
    console.log(`Instance UID: ${response.instanceUid}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: AlloyDB instance not found for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId}: ${err.message}`
      );
    } else {
      console.error(
        `error: getConnectionInfo failed for project=${projectId} location=${locationId} cluster=${clusterId} instance=${instanceId} code=${err.code}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getConnectionInfo };
// [END alloydb_v1_alloydbadmin_connectioninfo_get]