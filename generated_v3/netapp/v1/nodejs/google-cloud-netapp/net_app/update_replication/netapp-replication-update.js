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

// [START netapp_v1_netapp_replication_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Updates the description of an existing NetApp volume replication.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region of the volume.
 * @param {string} volumeId - Resource ID of the existing NetApp volume.
 * @param {string} replicationId - Resource ID of the existing replication to update.
 */
async function updateReplication(projectId, locationId, volumeId, replicationId) {
  try {
    const replication = {
      name: `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/replications/${replicationId}`,
      description: 'Updated replication relationship description',
    };
    const updateMask = {
      paths: ['description'],
    };

    // Initiate the long-running operation to update the replication resource
    const [operation] = await client.updateReplication({
      replication,
      updateMask,
    });

    // Wait for the operation to complete
    const [response] = await operation.promise();

    console.log(`Replication ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Description: ${response.description}`);
    console.log(`Replication Schedule: ${response.replicationSchedule}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: replication ${replicationId} on volume ${volumeId} in ${projectId}/${locationId} not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed updating replication ${replicationId} on volume ${volumeId} in ${projectId}/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to update replication ${replicationId} on volume ${volumeId} in ${projectId}/${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateReplication };
// [END netapp_v1_netapp_replication_update]