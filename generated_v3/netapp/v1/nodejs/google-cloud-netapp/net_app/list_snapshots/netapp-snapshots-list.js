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

// [START netapp_v1_netapp_snapshots_list]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Lists snapshots for a NetApp volume.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} volumeId - The ID of the NetApp volume. Caller-chosen identifier assigned upon volume creation.
 */
async function listSnapshots(projectId, locationId, volumeId) {
  const parent = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;

  try {
    const request = {
      parent,
    };

    const [snapshots] = await client.listSnapshots(request);

    if (!snapshots || snapshots.length === 0) {
      console.log(`No snapshots found for volume: ${parent}`);
      return;
    }

    console.log(`Snapshots for volume ${parent}:`);
    for (const snapshot of snapshots) {
      console.log(`- Name: ${snapshot.name}`);
      console.log(`  Description: ${snapshot.description}`);
      console.log(`  State: ${snapshot.state}`);
    }
  } catch (err) {
    console.error(
      `error: listSnapshots failed for project=${projectId}, location=${locationId}, volume=${volumeId} (code=${err.code ?? 'unknown'}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { listSnapshots };
// [END netapp_v1_netapp_snapshots_list]