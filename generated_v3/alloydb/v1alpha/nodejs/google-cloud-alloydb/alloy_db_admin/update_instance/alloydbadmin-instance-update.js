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

// [START alloydb_v1alpha_alloydbadmin_instance_update]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Updates an AlloyDB instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster and instance reside (for example, 'us-central1').
 * @param {string} clusterId - The identifier of the existing AlloyDB cluster.
 * @param {string} instanceId - The identifier of the existing AlloyDB instance to update.
 */
async function updateInstance(projectId, locationId, clusterId, instanceId) {
  try {
    const instance = {
      name: `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/instances/${instanceId}`,
      displayName: 'Updated Instance',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      instance,
      updateMask,
    };

    const [operation] = await client.updateInstance(request);
    const [response] = await operation.promise();

    console.log(`Updated instance: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.FAILED_PRECONDITION ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: Failed to update AlloyDB instance (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { updateInstance };
// [END alloydb_v1alpha_alloydbadmin_instance_update]