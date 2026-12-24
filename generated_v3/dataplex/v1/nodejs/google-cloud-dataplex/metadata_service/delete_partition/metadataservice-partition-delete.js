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

// [START dataplex_v1_metadataservice_partition_delete]
'use strict';

const {MetadataServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new MetadataServiceClient({fallback: 'rest'});

/**
 * Deletes a metadata partition from a Dataplex entity.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake is located.
 * @param {string} lakeId - The ID of the Dataplex lake.
 * @param {string} zoneId - The ID of the Dataplex zone.
 * @param {string} entityId - The ID of the entity containing the partition.
 * @param {string} partitionId - The identifier or value path of the partition to delete (for example, a double URL-encoded partition value path).
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deletePartition(locationId, lakeId, zoneId, entityId, partitionId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/entities/${entityId}/partitions/${partitionId}`;

    const request = {
      name,
    };

    await client.deletePartition(request);
    console.log(`Partition deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: Partition not found for project=${projectId} location=${locationId} lake=${lakeId} zone=${zoneId} entity=${entityId} partition=${partitionId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED || err.code === 403) {
      console.error(`error: Permission denied deleting partition for project=${projectId} location=${locationId} lake=${lakeId} zone=${zoneId} entity=${entityId} partition=${partitionId}: ${err.message}`);
    } else {
      console.error(`error: Failed to delete partition for project=${projectId} location=${locationId} lake=${lakeId} zone=${zoneId} entity=${entityId} partition=${partitionId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deletePartition };
// [END dataplex_v1_metadataservice_partition_delete]