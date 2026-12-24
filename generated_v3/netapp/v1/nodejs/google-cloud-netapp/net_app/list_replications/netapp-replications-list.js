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

// [START netapp_v1_netapp_replications_list]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Lists NetApp volume replications.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the NetApp volume is located (for example, 'us-central1').
 * @param {string} volumeId - The identifier of the NetApp volume (for example, 'example-volume-id').
 */
async function listReplications(projectId, locationId, volumeId) {
  const parent = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;

  try {
    const [replications] = await client.listReplications({
      parent,
    });

    console.log(`Replications for ${parent}:`);
    for (const replication of replications) {
      console.log(`- Name: ${replication.name}`);
      console.log(`  State: ${replication.state}`);
      console.log(`  Replication Schedule: ${replication.replicationSchedule}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for parent=${parent}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied accessing parent=${parent}: ${err.message}`);
    } else {
      console.error(`error: failed to list replications for parent=${parent}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listReplications };
// [END netapp_v1_netapp_replications_list]