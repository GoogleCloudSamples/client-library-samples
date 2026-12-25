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

// [START dataplex_v1_metadataservice_partitions_list]
'use strict';

const {MetadataServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new MetadataServiceClient();

/**
 * Lists partitions for a Dataplex metadata entity.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake is located.
 * @param {string} lakeId - The ID of the Dataplex lake containing the entity.
 * @param {string} zoneId - The ID of the Dataplex zone containing the entity.
 * @param {string} entityId - The ID of the Dataplex entity whose partitions are being listed.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listPartitions(locationId, lakeId, zoneId, entityId, projectId) {
  const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/entities/${entityId}`;

  try {
    const [partitions] = await client.listPartitions({
      parent,
    });

    if (partitions.length === 0) {
      console.log(`No partitions found for entity ${entityId}.`);
    } else {
      for (const partition of partitions) {
        console.log(`Partition: ${partition.name}`);
        console.log(`Location: ${partition.location}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Entity not found (${parent}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for entity (${parent}): ${err.message}`);
    } else {
      console.error(`error: Failed to list partitions for entity (${parent}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listPartitions };
// [END dataplex_v1_metadataservice_partitions_list]