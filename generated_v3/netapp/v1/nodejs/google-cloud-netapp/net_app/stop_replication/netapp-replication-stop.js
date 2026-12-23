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

// [START netapp_v1_netapp_stop_replication]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Use the stopReplication method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) where the volume and replication reside.
 * @param {string} volumeId - The ID of the NetApp volume hosting the replication.
 * @param {string} replicationId - The ID of the Replication relationship to stop.
 */
async function stopReplication(projectId, locationId, volumeId, replicationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/replications/${replicationId}`;

    // Initiates the long-running operation to stop replication
    const [operation] = await client.stopReplication({
      name,
    });

    // Awaits completion of the long-running operation
    const [replication] = await operation.promise();

    console.log(`Replication stopped: ${replication.name}`);
    console.log(`Replication state: ${replication.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Replication resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Operation failed precondition: ${err.message}`);
    } else if (err.code) {
      console.error(`Google API error code ${err.code}: ${err.message}`);
    } else {
      console.error(`Error stopping replication: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopReplication };
// [END netapp_v1_netapp_stop_replication]