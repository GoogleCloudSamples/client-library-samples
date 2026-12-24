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

// [START netapp_v1_netapp_replication_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Deletes a NetApp volume replication relationship.
 *
 * @param {string} projectId - The Google Cloud project ID of the replication to delete (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the replication resides (for example, 'us-central1').
 * @param {string} volumeId - The identifier of the NetApp volume hosting the replication (for example, 'example-volume-id').
 * @param {string} replicationId - The identifier of the replication relationship to delete (for example, 'example-replication-id').
 */
async function deleteReplication(projectId, locationId, volumeId, replicationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/replications/${replicationId}`;

    const [operation] = await client.deleteReplication({name});
    await operation.promise();

    console.log(`Replication deleted: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Replication not found (project=${projectId}, location=${locationId}, volume=${volumeId}, replication=${replicationId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Replication state invalid for deletion (project=${projectId}, location=${locationId}, volume=${volumeId}, replication=${replicationId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete replication (project=${projectId}, location=${locationId}, volume=${volumeId}, replication=${replicationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteReplication };
// [END netapp_v1_netapp_replication_delete]