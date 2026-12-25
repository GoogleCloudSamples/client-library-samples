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

// [START file_v1beta1_cloudfilestoremanager_revert_instance]
'use strict';

const {v1beta1} = require('@google-cloud/filestore');

const client = new v1beta1.CloudFilestoreManagerClient();

/**
 * Reverts a Filestore instance to a specified snapshot.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where the Filestore instance is located (for example, 'us-central1-c').
 * @param {string} instanceId - The Filestore instance ID (for example, 'example-instance-id').
 * @param {string} targetSnapshotId - The snapshot resource ID of an existing snapshot of the instance (for example, 'example-snapshot-id').
 */
async function revertInstance(projectId, locationId, instanceId, targetSnapshotId) {
  try {
    const name = client.instancePath(projectId, locationId, instanceId);

    const request = {
      name,
      targetSnapshotId,
    };

    // RevertInstance is a long-running operation; wait for it to complete.
    const [operation] = await client.revertInstance(request);
    const [response] = await operation.promise();

    console.log(`Reverted instance: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to revert Filestore instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, targetSnapshotId=${targetSnapshotId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { revertInstance };
// [END file_v1beta1_cloudfilestoremanager_revert_instance]