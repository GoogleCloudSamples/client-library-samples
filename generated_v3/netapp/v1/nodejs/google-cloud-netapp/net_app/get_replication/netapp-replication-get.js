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

// [START netapp_v1_netapp_replication_get]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Retrieve details for a NetApp volume replication.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} volumeId - ID of the Volume (for example, 'example-volume-id')
 * @param {string} replicationId - ID of the Replication (for example, 'example-replication-id')
 */
async function getReplication(projectId, locationId, volumeId, replicationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/replications/${replicationId}`;

    const [replication] = await client.getReplication({
      name,
    });

    console.log(`Replication name: ${replication.name}`);
    console.log(`Replication state: ${replication.state}`);
    console.log(`Replication schedule: ${replication.replicationSchedule}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Replication ${replicationId} not found in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing replication ${replicationId} in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve replication ${replicationId} in project ${projectId}, location ${locationId}, volume ${volumeId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getReplication };
// [END netapp_v1_netapp_replication_get]