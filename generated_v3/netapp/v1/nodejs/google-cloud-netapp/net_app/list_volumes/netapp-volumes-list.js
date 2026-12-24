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

// [START netapp_v1_netapp_volumes_list]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Lists NetApp volumes in a specified Google Cloud project and location.
 *
 * @param {string} projectId - Google Cloud project ID where the NetApp volumes reside.
 * @param {string} locationId - Google Cloud region to list volumes from, or '-' for all locations.
 */
async function listVolumes(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [volumes] = await client.listVolumes(request);

    for (const volume of volumes) {
      console.log(`Volume: ${volume.name}`);
      console.log(`  Capacity (GiB): ${volume.capacityGib}`);
      console.log(`  Share name: ${volume.shareName}`);
      console.log(`  State: ${volume.state}`);
      console.log(`  Storage pool: ${volume.storagePool}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource location not found (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else {
      console.error(`error: failed to list NetApp volumes (projectId=${projectId}, locationId=${locationId}, code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listVolumes };
// [END netapp_v1_netapp_volumes_list]